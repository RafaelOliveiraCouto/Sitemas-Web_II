import { useEffect, useState } from "react"
import { useNavigate } from 'react-router-dom';
import api from "../../services/api"
import "./ListEvents.css"

interface ListEventsByEnterpriseInterface{
    id          : string,
    description : string,
    eventsType  : string,
    date        : string,
    price       : number
}

const ListEventsByEnterprise = () =>{

    // Hook: useState
    const [ events, setEvents ] = useState<ListEventsByEnterpriseInterface[]>([])
    
    const navigate = useNavigate();

    // Hook: useEffect
    useEffect(() => {

        api('/sales/events')
            .then((response: ListEventsByEnterpriseInterface[]) => {
                console.log(response)
                setEvents(response)
            })
            .catch(error => console.error(error))

    }, [])

    return(
        <div className="events-container">
            <h2>Lista de Eventos</h2>
            <div className="events-grid">
                {
                    events.map(event => (
                        <div key={event.id} className="event-card">
                            <p><strong>Descrição:</strong> {event.description}</p>
                            <p><strong>Tipo:</strong> {event.eventsType}</p>
                            <p><strong>Data:</strong> {new Date(event.date).toLocaleDateString()}</p>
                            <span className="event-price">R$ {event.price.toFixed(2)}</span>
                        </div>
                    ))
                }

                <button onClick={() => navigate("/CreateEvents")}>
                    Criar Evento
                </button>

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

export default ListEventsByEnterprise