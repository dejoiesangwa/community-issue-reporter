import Card from "./Card.jsx";

const steps = [
    { title: "Report an issue", text: "Describe the problem, choose a category and add a location." },
    { title: "Follow progress", text: "See when the report is assigned and when staff start work." },
    { title: "See the resolution", text: "Read the outcome and follow the complete status history." }
];

export default function HowItWorks() {
    return <section id="how-it-works" className="landing-section">
        <h2>From report to resolution</h2>
        <div className="how-grid">{steps.map((step, index) => <Card key={step.title} className="how-card">
            <span className="step-number">{index + 1}</span><h3>{step.title}</h3><p>{step.text}</p>
        </Card>)}</div>
    </section>;
}
