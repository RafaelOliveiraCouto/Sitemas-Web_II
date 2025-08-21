import { Link } from 'react-router-dom';
import './Menu.css';

const MenuTickets = () => {
    return (
        <>
            <header className="header">
                <div className="container">
                    <h1 className="logo">Sistema de Vendas de Tickets</h1>
                    <nav>
                        <ul className="nav-links">
                            <li><Link to="/">Início</Link></li>
                            <li><Link to="/Events">Eventos</Link></li>
                            <li><Link to="/Login">Login</Link></li>
                            <li><Link to="/Cadastro">Cadastro</Link></li>
                        </ul>
                    </nav>
                </div>
            </header>

            <section className="project-info">
                <div className="container">
                    <div className="info-text">
                        <h2>Sobre o Sistema</h2>
                        <p>
                            O <strong>Sistema de Vendas de Tickets</strong> permite que você visualize eventos,
                            compre ingressos de forma rápida e segura, e acompanhe suas compras. Ideal para shows,
                            teatros, cinema e eventos esportivos.
                        </p>
                    </div>
                    <div className="features">
                        <div className="feature-card">🎫 Compra Rápida</div>
                        <div className="feature-card">🔒 Pagamento Seguro</div>
                        <div className="feature-card">📊 Histórico de Compras</div>
                        <div className="feature-card">💳 Pagamento Facilitado</div>
                    </div>
                </div>
            </section>
        </>
    );
};

export default MenuTickets;
