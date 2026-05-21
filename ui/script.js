function calculate() {

    const frame = parseInt(document.getElementById("frame").value);
    const tyre = parseInt(document.getElementById("tyre").value);

    const total = frame + tyre;

    document.getElementById("total").innerText =
        "Total: ₹" + total;
}
