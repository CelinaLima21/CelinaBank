function definirValor(valor) {
    document.getElementById('valorDesejado').value = valor;
}

function simularEmprestimo() {
    const valor = parseFloat(document.getElementById('valorDesejado').value);
    const meses = parseInt(document.getElementById('meses').value);
    const resultadoDiv = document.getElementById('resultadoParcela');

    if (isNaN(valor) || valor <= 0) {
        alert("Por favor, insira um valor válido.");
        return;
    }

    // Simulação simples: taxa de 2% ao mês
    const taxa = 0.02;
    const parcela = (valor * Math.pow(1 + taxa, meses)) / meses;

    resultadoDiv.innerHTML = `<h4>Resultado:</h4>
                              <p>Parcelas de: <strong>R$ ${parcela.toFixed(2)}</strong></p>
                              <p>Total a pagar: R$ ${(parcela * meses).toFixed(2)}</p>`;
}