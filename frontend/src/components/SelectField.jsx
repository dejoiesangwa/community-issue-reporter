function SelectField({ id, label, value, onChange, options, required = false }) {
    return (
        <div className="form-field">
            <label htmlFor={id}>{label}</label>
            <select id={id} value={value} onChange={onChange} required={required}>
                <option value="">Select a category</option>
                {options.map(option => (
                    <option key={option.id} value={option.id}>
                        {option.title}
                    </option>
                ))}
            </select>
        </div>
    );
}

export default SelectField;
