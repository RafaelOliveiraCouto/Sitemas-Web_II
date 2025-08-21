import { useState } from "react"
import { useNavigate } from "react-router-dom"
import api from "../../services/api"
import "./CreateEvents.css"

interface CreateEventsInterface{
    description: string
    eventsType: string
    date: string
    startSales: string
    endSales: string
    price: number
}

const CreateEvents = () =>{
    const [formData, setFormData] = useState<CreateEventsInterface>({
        description: "",
        eventsType: "OUTROS",
        date: "",
        startSales: "",
        endSales: "",
        price: 0,
    })

    const navigate = useNavigate()

    // Atualiza os campos do formulário
    const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
        const { name, value } = e.target
        setFormData({ ...formData, [name]: value })
    }

    // Envia para API
    const handleSubmit = async (e: React.FormEvent) => {
        e.preventDefault()

        try {
            await api("/sales/events", {
                method: "POST",
                headers: {"Content-Type": "application/json",},
                body: JSON.stringify(formData),
            })

            alert("Evento criado com sucesso!")
            navigate("/YourEvents")
        }catch (error) {
            console.error(error)
            alert("Erro ao criar evento")
        }
    }

    return(
        <div className="create-event-container">
            <h2>Criar Evento</h2>
            <form onSubmit={handleSubmit} className="create-event-form">
                <label>Descrição</label>
                <input
                type="text"
                name="description"
                value={formData.description}
                onChange={handleChange}
                required
                />

                <label>Tipo de Evento</label>
                <select name="eventsType" value={formData.eventsType} onChange={handleChange}>
                    <option value="PALESTRA">Palestra</option>
                    <option value="SHOW">Show</option>
                    <option value="TEATRO">Teatro</option>
                    <option value="OUTROS">Outros</option>
                </select>

                <label>Data do Evento</label>
                <input
                type="datetime-local"
                name="date"
                value={formData.date}
                onChange={handleChange}
                required
                />

                <label>Início das Vendas</label>
                <input
                type="datetime-local"
                name="startSales"
                value={formData.startSales}
                onChange={handleChange}
                required
                />

                <label>Fim das Vendas</label>
                <input
                type="datetime-local"
                name="endSales"
                value={formData.endSales}
                onChange={handleChange}
                required
                />

                <label>Preço</label>
                <input
                type="number"
                step="0.01"
                name="price"
                value={formData.price}
                onChange={handleChange}
                required
                />

                <button type="submit">Criar Evento</button>
            </form>
        </div>
    )
}

export default CreateEvents