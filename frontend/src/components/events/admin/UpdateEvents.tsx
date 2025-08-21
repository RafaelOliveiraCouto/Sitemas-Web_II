import { useState, useEffect } from "react"
import { useNavigate, useParams } from "react-router-dom"
import api from "../../../services/api"
import "./UpdateEvents.css"

interface UpdateEventsInterface{
    id: string
    description: string
    eventsType: string
    date: string
    startSales: string
    endSales: string
    price: number
}

const UpdateEvents = () =>{
    const { id } = useParams<{ id: string }>()
    const [formData, setFormData] = useState<UpdateEventsInterface>({
        id: id || "",
        description: "",
        eventsType: "OUTROS",
        date: "",
        startSales: "",
        endSales: "",
        price: 0,
    })
    const navigate = useNavigate()

    // Buscar evento existente
    useEffect(() => {
        const fetchEvent = async () => {
            try {
                const response = await api(`/sales/events/id/${id}`)
                const data = response

                console.log(response)

                setFormData({
                    id: id || "",
                    description: data.description || "",
                    eventsType: data.eventsType || "OUTROS",
                    date: data.date || "",
                    startSales: data.startSales || "",
                    endSales: data.endSales || "",
                    price: data.price || 0,
                })
            } catch (error) {
                console.error(error)
                alert("Erro ao carregar evento")
            }
        }

        fetchEvent()
    }, [id])

    // Atualiza os campos do formulário
    const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
        const { name, value } = e.target
        setFormData({ ...formData, [name]: value })
    }

    // Envia atualização para API
    const handleSubmit = async (e: React.FormEvent) => {
        e.preventDefault()

        try {
            await api(`/sales/events`, {
                method: "PUT",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify(formData),
            })

            alert("Evento atualizado com sucesso!")
            navigate("/AdminEvents")
        }catch (error) {
            console.error(error)
            alert("Erro ao atualizar evento")
        }
    }

    return(
        <div className="update-event-container">
            <h2>Atualizar Evento</h2>
            <form onSubmit={handleSubmit} className="update-event-form">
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

                <button type="submit">Atualizar Evento</button>
            </form>
        </div>
    )
}

export default UpdateEvents
