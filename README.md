# KMP Product App

A Kotlin Multiplatform application built using **Clean Architecture** and **Compose Multiplatform**, sharing business logic and UI across Android and iOS.


## Screenshots

<table>
  <tr>
    <th align="center">Android</th>
    <th align="center">iOS</th>
  </tr>
  <tr>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/91c0c25d-5b60-4fd7-94cb-255fc9450147" width="320"/>
    </td>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/eab99772-4863-48bc-8862-b287f89bb3d8" width="320"/>
    </td>
  </tr>
</table>



The application consumes the DummyJSON API to display a list of products, search products, filter by category, and view product details.

---

## Features

- ✅ Kotlin Multiplatform (Android & iOS)
- ✅ Compose Multiplatform UI
- ✅ Product List
- ✅ Product Details
- ✅ API-based Product Search
- ✅ Category Filtering
- ✅ Clean Architecture
- ✅ StateFlow for UI State Management
- ✅ Dependency Injection using Koin
- ✅ Networking with Ktor Client
- ✅ JSON Parsing using kotlinx.serialization
- ✅ Unit Testing using Mockito

---

# Tech Stack

- **Kotlin Multiplatform**
- **Compose Multiplatform**
- **Ktor Client**
- **Koin**
- **Kotlin Coroutines**
- **StateFlow**
- **kotlinx.serialization**
- **Mockito**

---

# Project Structure

```
app
├── src
│   ├── di
│   ├── MainActivity
│   └── App

data
├── remote
├── dto
├── mapper
├── repository

domain
├── model
├── repository
└── usecase

feature
├── product_list
└── product_detail

iosApp
```

---

# Architecture

The project follows **Clean Architecture**.

```
Presentation
        │
        ▼
     Use Cases
        │
        ▼
 Repository Interface
        │
        ▼
 Repository Implementation
        │
        ▼
     Remote API
```

### Data Layer

Responsible for:

- API communication using Ktor Client
- DTO models
- Repository implementations
- Mapping DTOs to domain models

### Domain Layer

Contains the application's business logic.

Example use cases:

- GetProducts
- SearchProducts
- GetProductDetails

The domain layer is completely independent of platform-specific frameworks.

### Presentation Layer

Built using Compose Multiplatform.

Responsible for:

- UI Screens
- ViewModels
- StateFlow
- User interactions
- Navigation

---

# Feature Modules

## Product List

- Displays products from the API
- Product thumbnail
- Product title
- Product price
- Search products
- Filter by category

## Product Detail

Displays detailed product information including:

- Product image
- Title
- Description
- Brand
- Price
- Rating
- Category

---

# API Endpoints

The application uses the **DummyJSON** API.

```
GET /products
```

```
GET /products/search?q={query}
```

```
GET /products/categories
```

```
GET /products/category/{category}
```

```
GET /products/{id}
```

---

# State Management

The application uses **StateFlow** inside ViewModels to expose reactive UI state.

Typical states include:

- Loading
- Success
- Error

---

# Dependency Injection

Dependency Injection is implemented using **Koin**.

Configured modules include:

- Network Module
- Repository Module
- Use Case Module
- ViewModel Module

---

# Networking

Networking is implemented using **Ktor Client**.

Responsibilities include:

- REST API requests
- JSON serialization/deserialization
- Error handling
- Platform-specific HTTP engines

---

# JSON Serialization

The application uses **kotlinx.serialization** for parsing API responses into Kotlin models.

---

# Unit Testing

Unit tests are written using **Mockito**.

Test coverage includes:

- Repository implementation
- Use Cases

Example:

```
GetProductsUseCaseTest
SearchProductsUseCaseTest
```

---

# Build & Run

## Android

Run the `app` configuration from Android Studio on an emulator or physical device.

## iOS

Open the `iosApp` project in Xcode and run it on an iOS Simulator or a physical iPhone.

> **Note:** Building and running the iOS application requires macOS with Xcode.

---

# Future Enhancements

- Pagination
- Offline caching
- Pull-to-refresh
- Favorites
- Sorting
- Better error handling
- UI animations

---

# Architecture Summary

- Clean Architecture
- Kotlin Multiplatform
- Compose Multiplatform
- Ktor Client
- Koin Dependency Injection
- StateFlow
- Coroutines
- kotlinx.serialization
- Mockito Unit Testing

---

## Author

A sample Kotlin Multiplatform application demonstrating modern Android and iOS development using shared business logic, Compose Multiplatform UI, and Clean Architecture.
