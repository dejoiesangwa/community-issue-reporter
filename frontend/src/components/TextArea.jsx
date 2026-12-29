function TextArea({ id, label, value, onChange, placeholder, required = false }) {
    return (
        <div className="form-field">
            <label htmlFor={id}>{label}</label>
            <textarea
                id={id}
                value={value}
                onChange={onChange}
                placeholder={placeholder}
                required={required}
                rows={3}
            />
        </div>
    );
}

export default TextArea;
