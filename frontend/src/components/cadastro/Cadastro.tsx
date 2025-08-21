import { useState } from "react"
import { useNavigate } from "react-router-dom"
import api from "../../services/api"
import "./Cadastro.css"

interface CadastroInterface{
    name    : string
    email   : string
    password: string
    city    : string
    userType: "CUSTOMER" | "ENTERPRISE" | "ADMINISTRADOR"
}

const Cadastro = () => {
    const [formData, setFormData] = useState<CadastroInterface>({
        name: "",
        email: "",
        password: "",
        city: "",
        userType: "CUSTOMER",
    })
    
    const [loading, setLoading] = useState(false)
    const [error, setError] = useState<string | null>(null)
    const [success, setSuccess] = useState<string | null>(null)

    const navigate = useNavigate()

    // Atualiza campos
    const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
        setFormData({ ...formData, [e.target.name]: e.target.value })
    }

    // Submeter formulário
    const handleSubmit = async (e: React.FormEvent) => {
        e.preventDefault()
        setLoading(true)
        setError(null)
        setSuccess(null)

        try {
            const response = await api("/users", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(formData),
            })

            if (!response || !response.id) {
                setError("Erro ao criar usuário. Verifique os dados.")
                return
            }

            setSuccess(`Usuário ${response.name} criado com sucesso!`)
            navigate("/Login")
        }catch (err) {
            console.error(err)
            setError("Falha ao cadastrar usuário. Tente novamente.")
        }finally {
            setLoading(false)
        }
    }

    return(
        <div className="cadastro-container">
            <h2>Cadastro</h2>
            <form onSubmit={handleSubmit} className="cadastro-form">
                <div className="form-group">
                    <label>Nome:</label>
                    <input
                    type="text"
                    name="name"
                    value={formData.name}
                    onChange={handleChange}
                    required
                    placeholder="Digite seu nome"
                    />
                </div>

                <div className="form-group">
                    <label>Email:</label>
                    <input
                    type="email"
                    name="email"
                    value={formData.email}
                    onChange={handleChange}
                    required
                    placeholder="Digite seu email"
                    />
                </div>

                <div className="form-group">
                    <label>Senha:</label>
                    <input
                    type="password"
                    name="password"
                    value={formData.password}
                    onChange={handleChange}
                    required
                    placeholder="Digite sua senha"
                    />
                </div>

                <div className="form-group">
                    <label>Cidade:</label>
                    <input
                    type="text"
                    name="city"
                    value={formData.city}
                    onChange={handleChange}
                    required
                    placeholder="Digite sua cidade"
                    />
                </div>

                <div className="form-group">
                    <label>Tipo de Usuário:</label>
                    <select name="userType" value={formData.userType} onChange={handleChange}>
                        <option value="CUSTOMER">Cliente</option>
                        <option value="ENTERPRISE">Empresa</option>
                        <option value="ADMINISTRADOR">Administrador</option>
                    </select>
                </div>

                <button type="submit" disabled={loading}>
                    {loading ? "Cadastrando..." : "Cadastrar"}
                </button>
            </form>
            {error && <p className="error">{error}</p>}
            {success && <p className="success">{success}</p>}
        </div>
    )
}

export default Cadastro