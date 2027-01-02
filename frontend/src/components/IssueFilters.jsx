import { sampleCategories } from "../data/sampleCategories.js";

export default function IssueFilters({ search, setSearch, status, setStatus, category, setCategory, onReset }) {
    return <div className="issue-filters">
        <div className="form-field">
            <label htmlFor="report-search">Search reports</label>
            <input id="report-search" type="search" value={search} onChange={event => setSearch(event.target.value)} placeholder="Search by title or location" />
        </div>
        <div className="form-field">
            <label htmlFor="report-status">Status</label>
            <select id="report-status" value={status} onChange={event => setStatus(event.target.value)}>
                <option value="">All statuses</option><option value="REPORTED">Reported</option><option value="ASSIGNED">Assigned</option><option value="PROGRESS">In progress</option><option value="RESOLVED">Resolved</option><option value="CLOSED">Closed</option>
            </select>
        </div>
        <div className="form-field">
            <label htmlFor="report-category">Category</label>
            <select id="report-category" value={category} onChange={event => setCategory(event.target.value)}>
                <option value="">All categories</option>
                {sampleCategories.map(item => <option key={item.id} value={item.id}>{item.title}</option>)}
            </select>
        </div>
        <button type="button" className="button button-secondary" onClick={onReset}>Clear filters</button>
    </div>;
}
