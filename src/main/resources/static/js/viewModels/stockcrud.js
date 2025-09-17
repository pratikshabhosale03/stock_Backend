define(["knockout", "ojs/ojarraydataprovider"], function (ko, ArrayDataProvider) {
  function StockCrudViewModel() {
    this.stocks = ko.observableArray([]);
    this.stockName = ko.observable("");
    this.stockPrice = ko.observable(0);
    this.stockQty = ko.observable(0);
    this.selectedStock = ko.observable(null);

    this.dataProvider = new ArrayDataProvider(this.stocks, { keyAttributes: "stockName" });

    this.loadStocks = () => {
      fetch("/stocks")
        .then(res => res.json())
        .then(data => this.stocks(data))
        .catch(err => alert("Failed to load stocks"));
    };

    this.addStock = () => {
      fetch("/stocks", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          stockName: this.stockName(),
          stockPrice: this.stockPrice(),
          stockQty: this.stockQty()
        })
      })
        .then(res => res.json())
        .then(data => {
          this.stocks.push(data);
          this.clearForm();
        })
        .catch(err => alert("Add failed"));
    };

    this.updateStock = () => {
      fetch(`/stocks/${this.stockName()}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          stockPrice: this.stockPrice(),
          stockQty: this.stockQty()
        })
      })
        .then(res => res.json())
        .then(data => {
          this.loadStocks();
          this.clearForm();
        })
        .catch(err => alert("Update failed"));
    };

    this.deleteStock = () => {
      fetch(`/stocks/${this.stockName()}`, {
        method: "DELETE"
      })
        .then(res => {
          if (res.ok) {
            this.loadStocks();
            this.clearForm();
          } else {
            alert("Delete failed");
          }
        });
    };

    this.selectStock = (event) => {
      const stock = event.detail.row;
      this.stockName(stock.stockName);
      this.stockPrice(stock.stockPrice);
      this.stockQty(stock.stockQty);
    };

    this.clearForm = () => {
      this.stockName("");
      this.stockPrice(0);
      this.stockQty(0);
    };

    this.loadStocks();
  }

  return new StockCrudViewModel();
});
