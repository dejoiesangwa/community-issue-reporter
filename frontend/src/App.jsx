import { useEffect, useState } from "react";
import DesignPreview from "./pages/DesignPreview.jsx";
import LandingPage from "./pages/LandingPage.jsx";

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
    if (route === "#/design") return <DesignPreview />;
    return <LandingPage />;
}
export default App;
