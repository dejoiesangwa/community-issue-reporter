import "../styles/preview.css";
import Card from "../components/Card.jsx";
import Button from "../components/Button.jsx";
import Brand from "../components/Brand.jsx";

function DesignPreview() {
    return (
        <div className="preview-page">
            <header className="preview-header">
                <Brand />
                <span className="preview-label">Design preview</span>
            </header>

            <main className="preview-main">
                <section className="preview-intro">
                    <div>
                        <p className="preview-kicker">COMMUNITYPULSE</p>
                        <h1>Building a clearer way to report local issues.</h1>
                        <p>Our shared colors, components and styles for the upcoming website.</p>
                    </div>
                    <div className="palette" aria-label="CommunityPulse main colors">
                        <div><span className="swatch swatch-blue"></span><span>Primary</span></div>
                        <div><span className="swatch swatch-navy"></span><span>Navy</span></div>
                        <div><span className="swatch swatch-light"></span><span>Canvas</span></div>
                    </div>
                </section>
                <div className="preview-grid">
                    <Card className="preview-section">
                        <h2>Buttons</h2>
                        <p>Primary and secondary actions share a consistent style.</p>
                        <div className="preview-row">
                            <Button>Primary action</Button>
                            <Button variant="secondary">Secondary action</Button>
                            <Button disabled>Disabled</Button>
                        </div>
                    </Card>
                    {/* Shared components are rendered here as we build them. */}
                </div>
            </main>
        </div>
    );
}

export default DesignPreview;
