# CommunityPulse Frontend

A React application for reporting community issues and tracking their progress.

## Run locally

From the frontend directory:

```powershell
npm install
npm run dev
```

Open the address displayed in the terminal. Use `npm run build` to check the production build.

## Project structure

- `src/App.jsx` is the main React component.
- `src/components/` contains the buttons, cards, fields, brand and status UI.
- `src/pages/DesignPreview.jsx` demonstrates the shared design foundation.
- `src/styles/` contains plain CSS.
- `src/main.jsx` starts React.
- `index.html` contains the root element.
- `vite.config.js` configures the development server.

The Spring Boot project remains in the repository root. Backend integration begins after the frontend is complete.

## Frontend roadmap

- [x] 1. Project setup
- [x] 2. Design foundation
- [ ] 3. Landing page
- [ ] 4. Login and registration forms
- [ ] 5. Dashboard layout and navigation
- [ ] 6. Citizen dashboard
- [ ] 7. Report issue page
- [ ] 8. Citizen issue list, search, filter and edit
- [ ] 9. Staff dashboard
- [ ] 10. Admin dashboard
- [ ] 11. Issue management and assignment
- [ ] 12. User management
- [ ] 13. Category management
- [ ] 14. Issue details, comments, resolution and status history
- [ ] 15. Profile page
- [ ] 16. Responsive design review
- [ ] 17. Final frontend review

Last completed daily steps: 1 and 2 (2026-12-29). The preview uses example data. The status style follows the backend values REPORTED, ASSIGNED, PROGRESS, RESOLVED and CLOSED. The report form is a visual demonstration, with no API calls or real submissions.

Next: landing page and authentication pages.
