# Commerce App - API Documentation

## Base URL

- **Development**: `http://localhost:8080/api`
- **Production**: `/api` (relative path)

## Endpoints

### Products

#### Get All Products
```
GET /api/products
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "Sample Product 1",
    "price": 29.99,
    "description": "This is a sample product"
  }
]
```

#### Get Product by ID
```
GET /api/products/{id}
```

**Response:**
```json
{
  "id": 1,
  "name": "Product 1",
  "price": 29.99,
  "description": "Product with ID: 1"
}
```

#### Create Product
```
POST /api/products
Content-Type: application/json

{
  "name": "New Product",
  "price": 49.99,
  "description": "A new product"
}
```

**Response:**
```json
{
  "id": 3,
  "message": "Product created successfully",
  "data": {
    "name": "New Product",
    "price": 49.99,
    "description": "A new product"
  }
}
```

#### Health Check
```
GET /api/products/health
```

**Response:**
```json
{
  "status": "UP",
  "message": "Backend API is running"
}
```

## CORS Configuration

The API endpoints are configured to accept requests from:
- `http://localhost:3000` (React dev server)
- `http://localhost:8080` (Production)

## Error Handling

Include proper error handling in your React components:

```javascript
try {
  const response = await apiClient.get('/products');
  // Handle success
} catch (error) {
  if (error.response) {
    // Server responded with error status
    console.error('Error:', error.response.status, error.response.data);
  } else if (error.request) {
    // Request made but no response received
    console.error('No response from server');
  } else {
    // Error in setup
    console.error('Error:', error.message);
  }
}
```

## Testing Endpoints

### Using curl

```bash
# Get all products
curl http://localhost:8080/api/products

# Get single product
curl http://localhost:8080/api/products/1

# Create product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"New Product","price":99.99,"description":"Test"}'

# Health check
curl http://localhost:8080/api/products/health
```

### Using Postman/Thunder Client

1. Set base URL: `http://localhost:8080/api`
2. Test each endpoint above
3. Use the provided curl commands as reference

## Adding New Endpoints

1. Create a new controller in `src/main/java/com/commerceTool/app/controller/`
2. Add `@RestController` and `@RequestMapping` annotations
3. Include `@CrossOrigin` for frontend access
4. Add methods with `@GetMapping`, `@PostMapping`, etc.
5. Create corresponding frontend API client methods in `frontend/src/api/`
