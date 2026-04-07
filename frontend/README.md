# Commerce App - Frontend

React-based frontend for the Commerce App application.

## Setup

1. Install dependencies:
   ```bash
   npm install
   ```

2. Create `.env` file from `.env.example`:
   ```bash
   cp .env.example .env
   ```

3. Update the `REACT_APP_API_URL` to match your backend server URL.

## Development

Start the development server:
```bash
npm start
```

The application will open at `http://localhost:3000`

## Build

Build the production bundle:
```bash
npm run build
```

The optimized build will be created in the `build/` directory.

## Testing

Run tests:
```bash
npm test
```

## Project Structure

- `public/` - Static HTML and assets
- `src/` - React source code
  - `api/` - API client and services
  - `components/` - Reusable React components
  - `pages/` - Page-level components
  - `utils/` - Utility functions
  - `App.js` - Main App component
  - `index.js` - Application entry point

## API Integration

The frontend communicates with the backend API at `REACT_APP_API_URL`. Use the `apiClient` from `src/api/apiClient.js` to make requests:

```javascript
import apiClient from './api/apiClient';

apiClient.get('/products')
  .then(response => console.log(response.data))
  .catch(error => console.error(error));
```
