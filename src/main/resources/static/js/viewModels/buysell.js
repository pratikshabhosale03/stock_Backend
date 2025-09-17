/*define(["knockout"], function(ko) {
  function BuySellViewModel() {
    this.symbol = ko.observable("");
    this.quantity = ko.observable(null);
    this.action = ko.observable("Buy");

    this.executeTrade = () => {
      const payload = {
        symbol: this.symbol(),
        quantity: parseInt(this.quantity(), 10),
        action: this.action()
      };

      fetch("/api/trade", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
      })
      .then(response => {
        if (!response.ok) throw new Error("Trade failed");
        return response.json();
      })
      .then(() => {
        alert("Trade successful!");
        this.symbol("");
        this.quantity(null);
      })
      .catch(err => alert(err.message));
    };
  }

  return BuySellViewModel;
}); */

define(["knockout"], function (ko) {
  function BuySellViewModel() {
    this.stockName = ko.observable("");
    this.quantity = ko.observable(0);
    this.action = ko.observable("buy"); // "buy" or "sell"

    this.executeTrade = () => {
      const dmat = localStorage.getItem("dmatAccNo");
      if (!dmat) return oj.Router.rootInstance.go("login");

      fetch(`/stockholdings/${this.action()}/${dmat}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          stockName: this.stockName(),
          quantity: this.quantity()
        })
      })
        .then(res => res.ok ? res.text() : Promise.reject("Trade failed"))
        .then(msg => alert(msg))
        .catch(err => alert(err));
    };
  }

  return new BuySellViewModel();
});

