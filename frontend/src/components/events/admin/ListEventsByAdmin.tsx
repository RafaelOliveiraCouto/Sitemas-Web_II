import { useEffect, useState } from "react"
import { useNavigate } from 'react-router-dom';
import api from "../../../services/api"
import "../ListEvents.css"

interface ListEventsByAdminInterface{
    id          : string,
    description : string,
    eventsType  : string,
    date        : string,
    price       : number
}

const ListEventsByAdmin = () =>{

    // Hook: useState
    const [ events, setEvents ] = useState<ListEventsByAdminInterface[]>([])

    const navigate = useNavigate()

    // Hook: useEffect
    useEffect(() => {

        api('/sales/events')
            .then((response: ListEventsByAdminInterface[]) => {
                console.log(response)
                setEvents(response)
            })
            .catch(error => console.error(error))

    }, [])

    // Função de Deletar
    const handleDelete = async (id: string) => {
        if (!window.confirm("Confirma a exclusão da venda?")) {
            return;
        }
        try {
            const message = await api("/sales/events/remove", {
                method: "DELETE",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ id })
            });

            console.log(message);

            // Remove o evento da lista localmente sem precisar recarregar
            setEvents(prevEvents => prevEvents.filter(events => events.id !== id))
            alert("Venda excluída com sucesso!")

        } catch (error) {
            console.error(error);
            alert("Erro ao excluir a venda.")
        }
    }

    return(
        <div className="events-container">
            <h2>Lista de Eventos</h2>
            <div className="events-grid">
                {events.map(event => (
                    <div key={event.id} className="event-card">
                        <p><strong>Descrição:</strong> {event.description}</p>
                        <p><strong>Tipo:</strong> {event.eventsType}</p>
                        <p><strong>Data:</strong> {new Date(event.date).toLocaleDateString()}</p>
                        <span className="event-price">R$ {event.price.toFixed(2)}</span>
                        <div className="event-actions">
                            <button className="btn-r1" onClick={() => handleDelete(event.id)}>
                                Deletar
                            </button>

                            <button className="btn-r2" onClick={() => navigate(`/UpdateEvents/${event.id}`)}>
                                Atualizar
                            </button>
                        </div>
                    </div>
                ))}
                <button onClick={() => {navigate("/"), localStorage.removeItem("user")}}
                    style={{
                        backgroundColor: "#e53935", 
                        color: "white",
                        padding: "5px 8px",        
                        fontSize: "0.8rem",
                        border: "none",
                        borderRadius: "4px",
                        cursor: "pointer",
                        width: "auto",              
                        display: "inline-block",    
                        textAlign: "center",
                        marginTop: "10px"
                    }}>
                    Sair
                </button>
            </div>
        </div>
    )
}

export default ListEventsByAdmin