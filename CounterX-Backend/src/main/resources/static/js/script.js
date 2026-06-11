
// CounterX Restaurant Script

// ==========================
// Add Item To Cart
// ==========================

function addCart(itemName, price) {

    let cart = JSON.parse(
        localStorage.getItem("cart")
    ) || [];

    cart.push({
        itemName: itemName,
        price: price,
        quantity: 1
    });

    localStorage.setItem(
        "cart",
        JSON.stringify(cart)
    );

    alert(itemName + " Added To Cart");

}

// ==========================
// Load Cart
// ==========================

function loadCart() {

    let cart = JSON.parse(
        localStorage.getItem("cart")
    ) || [];

    let output = "";

    let grandTotal = 0;

    cart.forEach(item => {

        let total =
            item.price * item.quantity;

        grandTotal += total;

        output += `

        <tr>

        <td>${item.itemName}</td>

        <td>₹${item.price}</td>

        <td>${item.quantity}</td>

        <td>₹${total}</td>

        </tr>

        `;

    });

    if(document.getElementById("cartBody")){

        document.getElementById(
            "cartBody"
        ).innerHTML = output;

    }

    if(document.getElementById("grandTotal")){

        document.getElementById(
            "grandTotal"
        ).innerHTML =
        "Grand Total : ₹" + grandTotal;

    }

    localStorage.setItem(
        "totalAmount",
        grandTotal
    );

}

// ==========================
// Place Order
// ==========================

function placeOrder(){

    let total =
    localStorage.getItem(
        "totalAmount"
    );

    let orderType = "DINE_IN";

    fetch(
    "http://localhost:8082/orders",

    {

    method:"POST",

    headers:{

    "Content-Type":"application/json"

    },

    body:JSON.stringify({

    totalAmount:parseFloat(total),

    orderType:orderType

    })

    })

    .then(response=>response.json())

    .then(data=>{

        localStorage.setItem(

        "orderId",

        data.orderId

        );

        window.location.href =
        "bill.html";

    });

}

// ==========================
// Show Bill Amount
// ==========================

function showBill(){

    let amount =
    localStorage.getItem(
        "totalAmount"
    );

    if(document.getElementById("amount")){

        document.getElementById(
            "amount"
        ).innerHTML =
        "₹" + amount;

    }

}

// ==========================
// Generate QR
// ==========================

function generateQR(){

    let billId = 1;

    document.getElementById(
        "qrImage"
    ).src =

    "http://localhost:8082/payments/qr/"
    + billId;

    document.getElementById(
        "qrDiv"
    ).style.display="block";

}

// ==========================
// Payment Success
// ==========================

function paymentDone(){

    fetch(

    "http://localhost:8082/payments",

    {

    method:"POST",

    headers:{

    "Content-Type":"application/json"

    },

    body:JSON.stringify({

    billId:1,

    paymentMethod:"PHONEPE"

    })

    })

    .then(response=>response.json())

    .then(data=>{

        alert(
        "Payment Successful"
        );

        localStorage.clear();

        window.location.href =
        "index.html";

    });

}

