import { useState } from "react"
import { useNavigate } from "react-router-dom"
import api from "../../services/api"
import "./Login.css"

interface LoginInterface{
    email   : string
    password: string
}

const Login = () => {
    const [formData, setFormData] = useState<LoginInterface>({
        email: "",
        password: "", 
    })

    const [loading, setLoading] = useState(false)
    const [error, setError] = useState<string | null>(null)

    const navigate = useNavigate()

    // Atualizar os campos
    const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
        setFormData({ ...formData, [e.target.name]: e.target.value })
    }

    // Submeter o formulário
    const handleSubmit = async (e: React.FormEvent) => {
        e.preventDefault()
        setLoading(true)
        setError(null)

        try {
            const response = await api("/users/login", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(formData),
            })

            if (!response || !response.id) {
                setError("Email ou senha incorretos.")
                return
            }

            console.log("Usuário logado:", response)
            localStorage.setItem("user", JSON.stringify(response))
            
            if (response.userType === "CUSTOMER") {
                navigate("/YourSales")
            }else if(response.userType === "ENTERPRISE") {
                navigate("/YourEvents")
            }else {
                navigate("/AdminEvents")
            }

        }catch (err) {
            console.error(err)
            setError("Falha no login. Verifique suas credenciais.")
        }finally {
            setLoading(false)
        }
    }

    return(
        <div className="login-container">
            <h2>Login</h2>
            <form onSubmit={handleSubmit} className="login-form">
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

                <button type="submit" disabled={loading}>
                    {loading ? "Entrando..." : "Entrar"}
                </button>
            </form>
            {error && <p className="error">{error}</p>}
        </div>
    )
}

export default Login