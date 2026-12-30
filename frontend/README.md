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

- `src/App.jsx` handles basic hash navigation.
- `src/components/` contains shared interface components.
- `src/pages/` contains the landing, login, registration and design preview pages.
- `src/styles/` contains plain CSS.
- `src/main.jsx` starts React.

The Spring Boot project remains in the repository root. Backend integration begins after the frontend is complete.

## Frontend roadmap

- [x] 1. Project setup
- [x] 2. Design foundation
- [x] 3. Landing page
- [x] 4. Login and registration forms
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

Last completed daily steps: 3 and 4 (2026-12-30). The landing page is the default route. Use #/login, #/register and #/design to open the other pages. The forms demonstrate local validation and submission feedback. Authentication and account creation will be connected during backend integration.

Next: dashboard layout and citizen dashboard.
