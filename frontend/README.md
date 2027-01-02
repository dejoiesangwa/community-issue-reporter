# CommunityPulse Frontend

A React application for reporting community issues and tracking their progress.

## Run locally

From the frontend directory:

```powershell
npm install
npm run dev
```

Open the address displayed in the terminal. Use `npm run build` to check the production build and `node --test src/data/dashboardData.test.js src/data/issueData.test.js` to test the dashboard data.

## Project structure

- `src/App.jsx` handles basic hash navigation.
- `src/components/` contains shared interface components.
- `src/pages/` contains public pages and the citizen dashboard.
- `src/data/` contains sample records and dashboard calculations.
- `src/styles/` contains plain CSS.
- `src/main.jsx` starts React.

The Spring Boot project remains in the repository root. Backend integration begins after the frontend is complete.

## Frontend roadmap

- [x] 1. Project setup
- [x] 2. Design foundation
- [x] 3. Landing page
- [x] 4. Login and registration forms
- [x] 5. Dashboard layout and navigation
- [x] 6. Citizen dashboard
- [x] 7. Report issue page
- [x] 8. Citizen issue list, search, filter and edit
- [ ] 9. Staff dashboard
- [ ] 10. Admin dashboard
- [ ] 11. Issue management and assignment
- [ ] 12. User management
- [ ] 13. Category management
- [ ] 14. Issue details, comments, resolution and status history
- [ ] 15. Profile page
- [ ] 16. Responsive design review
- [ ] 17. Final frontend review

Last completed daily steps: 7 and 8 (2027-01-02). Open #/citizen, #/citizen/report or #/citizen/reports. New reports, edits, filters and dashboard counts use React state. Sample changes reset when the browser reloads. Editing is limited to the citizen's REPORTED issues and leaves the category unchanged, matching the backend request.

Next: staff and admin dashboards.
