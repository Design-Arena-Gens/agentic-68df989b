# Canteen Management System

A full-stack canteen management platform tailored for college environments. The solution combines a Spring Boot + MySQL backend with a modern Next.js/MUI frontend optimised for Vercel deployments.

## Features

- **Authentication & RBAC** – JWT-based login/registration for students, staff, and admins with password reset flows.
- **Menu Management** – CRUD for categories and menu items including dietary tags, pricing, and high-quality imagery.
- **Ordering Experience** – Responsive browsing, cart management, checkout, and live order timelines for students.
- **Staff Dashboard** – Real-time order board, status transitions, and analytics visualisations for sales and top items.
- **Payments** – Stripe-backed payment intent service with safe fallbacks for local development.
- **Notifications** – Email alerts covering confirmation, readiness, and broadcast messages.
- **Accessibility & Responsiveness** – Material Design-inspired UI adhering to WCAG colour/contrast guidance.

## Tech Stack

| Layer    | Technology |
|----------|------------|
| Backend  | Spring Boot 3, Spring Security, JPA, MapStruct, Stripe SDK |
| Frontend | Next.js 14 (App Router), React 18, MUI 5, React Query, Recharts |
| Database | MySQL (compatible with PostgreSQL) |

## Getting Started

### Prerequisites

- Node.js 18+
- npm 9+
- Java 17+
- MySQL (or PostgreSQL) instance

### Backend

```bash
cd backend
./mvnw spring-boot:run
```

Environment variables (override defaults in `application.yml`):

```bash
export APP_DATABASE_URL=jdbc:mysql://localhost:3306/canteen
export APP_DATABASE_USERNAME=root
export APP_DATABASE_PASSWORD=secret
export APP_JWT_SECRET=change-me
export STRIPE_SECRET_KEY=sk_test_xxx
```

### Frontend

```bash
npm install
npm run dev
```

Set the API endpoint for the frontend:

```bash
export NEXT_PUBLIC_API_BASE_URL=http://localhost:8080
```

### Testing & Builds

```bash
# Backend
cd backend
./mvnw test

# Frontend
npm run lint
npm run build
```

## Deployment

- The repository root exposes npm scripts (`build`, `dev`, `start`) that delegate to the Next.js app, enabling Vercel deployment.
- Backend can be containerised or hosted on any JVM-compatible service. Update `NEXT_PUBLIC_API_BASE_URL` accordingly.

## API Overview

Key endpoints (see `backend/src/main/java/com/canteen/controller`):

- `POST /api/auth/login`, `POST /api/auth/register` – Authentication flows.
- `GET /api/public/menu/*` – Public menu browsing.
- `POST /api/orders` – Create orders (authenticated).
- `PATCH /api/admin/orders/{id}/status` – Staff order management.
- `GET /api/admin/analytics/summary` – Admin analytics with date-range filters.

## Accessibility & UI Notes

- Responsive 8px spacing grid with focus-visible styling
- Semantic headings and aria labels for interactive components
- High-contrast palette and keyboard-accessible navigation

## License

MIT License
