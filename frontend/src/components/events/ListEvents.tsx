import { useEffect, useState } from "react"
import api from "../../services/api"
import "./ListEvents.css"

interface EventsInterface{
    id          : string,
    description : string,
    eventsType  : string,
    date        : string,
    price       : number
}

const ListEvents = () =>{

    // Hook: useState
    const [ events, setEvents ] = useState<EventsInterface[]>([])

    // Hook: useEffect
    useEffect(() => {

        api('/sales/events')
            .then((response: EventsInterface[]) => {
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
            </div>
        </div>
    )
}

export default ListEvents