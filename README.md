# Finance Guardian

Finance Guardian is a financial education and decision-support application designed to help users understand their financial situation, prioritize expenses, and make healthier financial decisions.

The project started as an academic Android application using Jetpack Compose and Navigation Compose, but it was intentionally designed with a roadmap that allows gradual evolution into a complete MVP and eventually a production-ready personal finance platform.

---

## Current Version

This first delivery focuses on creating the foundation of the application by implementing:

- Dashboard overview
- Budget planning
- Financial item details
- Expense prioritization
- Financial recommendations
- Navigation between screens
- Component-based architecture
- Material Design 3

The current solution uses mock data to validate the user experience and architecture before introducing persistence and business rules.

---

## Screens

### Dashboard

Provides a high-level view of the user's financial situation.

Features:

- Financial Health Score
- Risk Indicator
- Financial Stage
- Emergency Fund Progress
- Budget Distribution

The goal is to provide an immediate understanding of financial health through visual indicators.

---

### Budget Plan

Presents registered financial items grouped within the user's financial plan.

Examples:

- Housing
- Food
- Healthcare
- Transportation
- Education
- Family & Generosity
- Entertainment

Each item contains:

- Monthly estimated cost
- Priority classification
- Financial recommendation

---

### Financial Item Details

Displays detailed information about a selected financial item including:

- Priority
- Estimated monthly cost
- Financial guidance
- Recommendations

This screen helps users understand the impact of each financial commitment.

---

## Financial Priorities

The application classifies budget items into three categories:

### ESSENTIAL

Expenses required to maintain basic living standards.

Examples:

- Housing
- Food
- Healthcare

### IMPORTANT

Expenses that contribute to growth and quality of life.

Examples:

- Education
- Transportation
- Family support

### OPTIONAL

Discretionary expenses that can be reduced when financial stability is required.

Examples:

- Entertainment
- Leisure activities

---

## Application Architecture

The project follows a modular package structure:

```text
io.mrsantana.financeguardian

├── components
├── models
├── navigation

├── screens
│   ├── dashboard
│   ├── categories
│   └── details

├── FinanceGuardianApp.kt
└── MainActivity.kt
```

Main technologies:

- Kotlin
- Jetpack Compose
- Material Design 3
- Navigation Compose

---

## Current Limitations

This first version intentionally uses in-memory mock data.

The application currently does not include:

- Local database
- User authentication
- Cloud synchronization
- Financial calculations
- Budget editing
- Transaction registration

These limitations are expected and part of the planned evolution roadmap.

---

## Product Vision

Finance Guardian is envisioned as more than a budgeting application.

The long-term goal is to become a financial coaching platform capable of helping users improve financial discipline and make better decisions.

The platform will evolve incrementally throughout future deliveries, always increasing technical complexity, business capabilities, and user value.

The current version represents the foundation of this journey.

---

## Planned MVP Evolution

### Delivery 1 — Foundation (Current Version)

Implemented:

- Dashboard
- Budget Plan
- Financial Item Details
- Navigation
- Priority Classification
- Financial Recommendations
- Compose Architecture

Status: Completed

---

### Delivery 2 — User Managed Budget

Planned:

- Add financial items
- Edit financial items
- Delete financial items
- Better state management
- Form validation

Goal:

Allow users to manage their own budget instead of relying on static sample data.

---

### Delivery 3 — Local Persistence

Planned:

- Room Database
- Data persistence
- Financial history
- Offline support

Goal:

Store and retrieve user information between sessions.

---

### Delivery 4 — Financial Intelligence

Planned:

- Financial Health calculation
- Risk calculation
- Budget analysis
- Emergency fund recommendations
- Personalized insights

Goal:

Transform raw financial data into actionable guidance.

---

### Delivery 5 — MVP Release

Planned:

- Financial goals
- Savings tracking
- Scenario simulation
- Progress monitoring
- Enhanced dashboards
- Data visualization

Goal:

Deliver a complete Minimum Viable Product focused on financial awareness and decision support.

---

### Future Product

Potential future capabilities:

- Open Banking integration
- AI-assisted financial recommendations
- Investment guidance
- Financial coaching
- Predictive analytics
- Personalized action plans

---

## Design Principles

The application follows a few core principles:

- Simplicity over complexity
- Financial education over expense tracking
- Decision support over data collection
- Progressive enhancement across deliveries
- Clean and modular architecture

---

## Author

Marcelo de Carvalho Santana

Senior Software Developer

Capgemini Brazil

This project was developed as part of an Android learning journey while simultaneously exploring software architecture, financial education concepts, user experience design, and product thinking.