import PublicHeader from "../components/PublicHeader.jsx";
import LandingHero from "../components/LandingHero.jsx";
import HowItWorks from "../components/HowItWorks.jsx";
import CommunityIntro from "../components/CommunityIntro.jsx";
import PublicFooter from "../components/PublicFooter.jsx";

export default function LandingPage() {
    return <div className="landing"><PublicHeader /><main><LandingHero /><HowItWorks /><CommunityIntro /></main><PublicFooter /></div>;
}
