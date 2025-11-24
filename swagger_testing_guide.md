# Swagger Testing Guide for Spring Security JWT

This guide provides step-by-step instructions on how to verify the Spring Security and JWT implementation using the Swagger UI interface.

## Prerequisites

1.  Ensure the application is running:
    ```bash
    ./mvnw spring-boot:run
    ```
2.  Open your browser and navigate to:
    [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)

---

## Scenario 1: Admin Access (Successful Operation)

In this scenario, we will log in as an administrator and verify that we can perform a protected action (deleting a product).

### Step 1: Login as Admin
1.  Scroll down to the **`auth-controller`** section.
2.  Click on **`POST /api/auth/login`** to expand it.
3.  Click the **`Try it out`** button.
4.  In the **Request body** text area, enter the admin credentials:
    ```json
    {
      "username": "admin",
      "password": "1234"
    }
    ```
5.  Click the blue **`Execute`** button.
6.  Scroll down to the **Server response** section.
7.  Copy the JWT token from the **Response body**. It will be a long string starting with `eyJ...`.

### Step 2: Authorize
1.  Scroll to the top of the Swagger UI page.
2.  Click the **`Authorize`** button (with the lock icon).
3.  In the **Value** field, paste the token you just copied.
4.  Click **`Authorize`**, then click **`Close`**.

### Step 3: Perform Admin Action
1.  Scroll down to the **`produit-controlleur`** section.
2.  Click on **`DELETE /api/product/delete/{id}`** to expand it.
3.  Click the **`Try it out`** button.
4.  In the **id** field, enter `1` (or any valid product ID).
5.  Click **`Execute`**.

### Step 4: Verify Result
1.  Check the **Server response** code.
2.  You should see **`200`**, indicating the product was successfully deleted (or the operation was allowed).

---

## Scenario 2: User Access (Forbidden Operation)

In this scenario, we will log in as a standard user and verify that we are **denied** access to the same protected action.

### Step 1: Login as User
1.  Go back to the **`auth-controller`** > **`POST /api/auth/login`** section.
2.  If **`Try it out`** is not active, click it.
3.  Update the **Request body** with user credentials:
    ```json
    {
      "username": "user",
      "password": "1234"
    }
    ```
4.  Click **`Execute`**.
5.  Copy the **new** JWT token from the **Response body**.

### Step 2: Switch Authorization
1.  Scroll to the top and click the **`Authorize`** button.
2.  Click **`Logout`** to clear the admin session.
3.  Paste the **user's token** into the **Value** field.
4.  Click **`Authorize`**, then click **`Close`**.

### Step 3: Attempt Admin Action
1.  Go back to the **`produit-controlleur`** > **`DELETE /api/product/delete/{id}`** section.
2.  Ensure the **id** is still set (e.g., `1`).
3.  Click **`Execute`**.

### Step 4: Verify Result
1.  Check the **Server response** code.
2.  You should see **`403`** (Forbidden).
3.  This confirms that the standard user does **not** have permission to delete products, and the security configuration is working correctly.
