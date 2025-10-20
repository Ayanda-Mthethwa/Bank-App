async function postData(url, data) {
    const res = await fetch(url, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(data)
    });
    return res.json();
}

document.getElementById('depositForm').addEventListener('submit', async e => {
    e.preventDefault();
    const accountNumber = e.target.accountNumber.value;
    const amount = e.target.amount.value;
    const result = await postData('/deposit', {accountNumber, amount});
    alert(result.message);
});

document.getElementById('withdrawForm').addEventListener('submit', async e => {
    e.preventDefault();
    const accountNumber = e.target.accountNumber.value;
    const amount = e.target.amount.value;
    const result = await postData('/withdraw', {accountNumber, amount});
    alert(result.message);
});

document.getElementById('transferForm').addEventListener('submit', async e => {
    e.preventDefault();
    const fromAccount = e.target.fromAccount.value;
    const toAccount = e.target.toAccount.value;
    const amount = e.target.amount.value;
    const result = await postData('/transfer', {fromAccount, toAccount, amount});
    alert(result.message);
});