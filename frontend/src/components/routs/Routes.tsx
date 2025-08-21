import { BrowserRouter, Route, Routes } from "react-router-dom";
import App from "../app/App";
import ListEvents from "../events/ListEvents";
import Login from "../login/Login";
import Cadastro from "../cadastro/Cadastro";
import ListSales from "../sales/ListSales";
import CreateSales from "../sales/CreateSales";
import ListEventsByEnterprise from "../events/ListEventsByEnterprise";
import CreateEvents from "../events/CreateEvents";
import ListEventsByAdmin from "../events/admin/ListEventsByAdmin";
import UpdateEvents from "../events/admin/UpdateEvents";

const AppRouts = () => {
    return(
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<App />} />
                <Route path="/Events" element={<ListEvents />} />
                <Route path="/Login" element={<Login />} />
                <Route path="/Cadastro" element={<Cadastro />} />

                <Route path="/YourSales" element={<ListSales />} />
                <Route path="/BySales" element={<CreateSales />} />
                
                <Route path="/YourEvents" element={<ListEventsByEnterprise />} />
                <Route path="/CreateEvents" element={<CreateEvents />} />

                <Route path="/AdminEvents" element={<ListEventsByAdmin />} />
                <Route path="/UpdateEvents/:id" element={<UpdateEvents />} />
            </Routes>
        </BrowserRouter>
    )
}

export default AppRouts;