import { useEffect, useState } from "react";
import DesignPreview from "./pages/DesignPreview.jsx";
import LandingPage from "./pages/LandingPage.jsx";
import LoginPage from "./pages/LoginPage.jsx";
import RegisterPage from "./pages/RegisterPage.jsx";
import CitizenDashboard from "./pages/CitizenDashboard.jsx";
import "./styles/register.css";

function App() {
    const [route, setRoute] = useState(window.location.hash);
    useEffect(() => {
        function handleRoute() {
            setRoute(window.location.hash);
            if (window.location.hash.startsWith("#/")) window.scrollTo(0, 0);
        }
        window.addEventListener("hashchange", handleRoute);
        return () => window.removeEventListener("hashchange", handleRoute);
    }, []);
    if (route === "#/login") return <LoginPage />;
    if (route === "#/register") return <RegisterPage />;
    if (route === "#/design") return <DesignPreview />;
    if (route === "#/citizen") return <CitizenDashboard />;
    return <LandingPage />;
}
export default App;
