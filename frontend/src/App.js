import React from 'react';
import './App.css';
import ProductList from './components/ProductList';

function App() {
  return (
    <div className="App">
      <header className="App-header">
        <h1>🛍️ Commerce App</h1>
        <p>Your modern e-commerce platform</p>
      </header>
      <main>
        <ProductList />
      </main>
      <footer className="App-footer">
        <p>&copy; 2024 Commerce App. All rights reserved.</p>
      </footer>
    </div>
  );
}

export default App;
