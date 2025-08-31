// Store for application state
const store = {
};

// Function to select a product
function selectProduct(index) {
  store.selectedProduct = store.images[index];
  updateSelectedProduct();
}

    let images = [{name: "Sushi Platter", source: ".././images/1.jpg", details: "Assorted fresh sushi rolls with salmon, tuna, and avocado."}, {name: "Cheeseburger Deluxe", source: ".././images/2.jpg", details: "Juicy beef burger with cheese, lettuce, tomato, and pickles."}, {name: "Chocolate Cake", source: ".././images/3.jpg", details: "Rich and moist chocolate cake with creamy frosting."}, {name: "Pizza Margherita", source: ".././images/4.jpg", details: "Classic Italian pizza with tomato, mozzarella, and basil."}];
    let selectedProduct = null;
    function selectProduct(index) {
    selectedProduct = images[index];
    updateSelectedProduct(); 
    }


function populateImages() {
  const container = document.getElementById('images-container');
  container.innerHTML = '';
  images.forEach((images, index) => {
    const div = document.createElement('div');
    div.className = 'item';
    div.onclick = () => selectProduct(index);
    div.innerHTML = `<p>${images.name}</p><img src="${images.source}" alt="${images.name}" style="width: 100px; display: block;">`;
    container.appendChild(div);
  });
}
function updateSelectedProduct() {
  const container = document.getElementById('selectedProduct-container');
  if (selectedProduct) {
    container.style.display = 'block';
    document.getElementById('interpolation-selectedProductname').textContent = selectedProduct.name;
    document.getElementById('interpolation-selectedProductdetails').textContent = selectedProduct.details;
    document.getElementById('selectedProduct-image').src = selectedProduct.source;
    document.getElementById('selectedProduct-image').alt = selectedProduct.name;
    
    // Button opens new tab with product info
    const btn = document.getElementById('selectedProduct-open-btn');
    btn.onclick = () => {
      const newWin = window.open('', '_blank');
      newWin.document.write(`
        <html>
        <head><title>${selectedProduct.name}</title></head>
        <body>
          <h2>${selectedProduct.name}</h2>
          <img src='${selectedProduct.source}' alt='${selectedProduct.name}' style='width:300px; display:block; margin-bottom:10px;'>
          <p>${selectedProduct.details}</p>
        </body>
        </html>`);
      newWin.document.close();
    };
  } else {
    container.style.display = 'none';
  }
}


// Initialize the page
document.addEventListener('DOMContentLoaded', function() {
  populateImages();
  updateSelectedProduct();
});
