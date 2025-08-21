import { useEffect, useState } from "react";
import { useNavigate } from 'react-router-dom';
import api from "../../services/api";
import "./ListSales.css"

interface SalesInterface{
    id          : string;
    user_id     : string;
    eventDTO    : EventInterface;
    saleDate    : string;
    salesStatus : string;
    createdAt   : string;
    updatedAt   : string;
}

interface EventInterface{
    id          : string;
    description : string;
    eventsType  : string;
    date        : string;
    price       : number;
}

const ListSales = () => {
    const [sales, setSales] = useState<SalesInterface[]>([])

    const navigate = useNavigate()

    useEffect(() =>{
        // Pegar o usuário logado do localStorage
        const user = localStorage.getItem("user");
        if (!user) return;

        const loggedUser = JSON.parse(user);
        const userId = loggedUser.id;

        api(`/sales/users/${userId}`)
            .then(response => {
                console.log(response)
                setSales(response)
            })
            .catch((error) => console.error(error))
    }, []);

    // Função de Deletar
    const handleDelete = async (id: string) => {
        if (!window.confirm("Confirma a exclusão da venda?")) {
            return;
        }
        try {
            const message = await api("/sales/remove", {
                method: "DELETE",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ id })
            });

            console.log(message);

            // Remove a venda da lista localmente sem precisar recarregar
            setSales(prevSales => prevSales.filter(sale => sale.id !== id))
            alert("Venda excluída com sucesso!")

        } catch (error) {
            console.error(error);
            alert("Erro ao excluir a venda.")
        }
    }

    return(
        <div className="sales-container">
            <h2>Eventos Comprados</h2>
            <div className="sales-grid">
                {sales.length === 0 && <p>Você ainda não comprou nenhum evento.</p>}

                {sales.map((sale) => (
                    <div key={sale.id} className="sale-card">
                        <p><strong>Evento:</strong> {sale.eventDTO.description}</p>
                        <p><strong>Data do Evento:</strong> {new Date(sale.eventDTO.date).toLocaleString()}</p>
                        <p><strong>Preço:</strong> R$ {sale.eventDTO.price.toFixed(2)}</p>
                        <p><strong>Status da Venda:</strong> {sale.salesStatus}</p>
                        <p><strong>Data da Venda:</strong> {new Date(sale.saleDate).toLocaleString()}</p>
                        <button onClick={() => handleDelete(sale.id)}>
                            Deletar
                        </button>
                    </div>
                ))}
                <div>
                    <button onClick={() => navigate("/BySales")}>
                        Comprar Eventos
                    </button>
                </div>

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

export default ListSales