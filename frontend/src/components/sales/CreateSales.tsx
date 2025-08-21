import { useEffect, useState } from "react"
import { useNavigate } from "react-router-dom"
import api from "../../services/api"
import "../events/ListEvents.css"

// Interface do Evento
interface EventsInterface {
    id: string
    description: string
    eventsType: string
    date: string
    price: number
}

// Interface do Usuário (já logado)
interface UserInterface {
    id: string
    name: string
    email: string
}

// DTO para criar venda
interface CreateSaleDTO {
    userId: string
    eventId: string
}

const ListEvents = () => {
    const [events, setEvents] = useState<EventsInterface[]>([])
    const [user, setUser] = useState<UserInterface | null>(null)

    const navigate = useNavigate()

    // Buscar usuário logado (exemplo simples: pegando do localStorage)
    useEffect(() => {
        const userData = localStorage.getItem("user")
        if (userData) {
            setUser(JSON.parse(userData))
        }
    }, [])

    // Buscar lista de eventos
    useEffect(() => {
        api("/sales/events")
            .then((response: EventsInterface[]) => {
                setEvents(response)
            })
            .catch(error => console.error(error))
    }, [])

    // Função de compra
    const handleBuy = async (eventId: string) => {
        if (!user) {
            alert("Você precisa estar logado para comprar.")
            return
        }

        const newSale: CreateSaleDTO = {
            userId: user.id,
            eventId: eventId,
        }

        try {
            const response = await api("/sales", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(newSale)
            })

            console.log("Venda criada:", response)
            alert("Compra realizada com sucesso!")
            navigate("/YourSales")
        } catch (error) {
            console.error(error)
            alert("Erro ao realizar a compra.")
        }
    }

    return (
        <div className="events-container">
            <h2>Lista de Eventos</h2>
            <div className="events-grid">
                {events.map(event => (
                    <div key={event.id} className="event-card">
                        <p><strong>Descrição:</strong> {event.description}</p>
                        <p><strong>Tipo:</strong> {event.eventsType}</p>
                        <p><strong>Data:</strong> {new Date(event.date).toLocaleDateString()}</p>
                        <span className="event-price">R$ {event.price.toFixed(2)}</span>

                        <button 
                            className="buy-button"
                            onClick={() => handleBuy(event.id)}
                        >
                            Comprar
                        </button>
                    </div>
                ))}
            </div>
        </div>
    )
}

export default ListEvents
