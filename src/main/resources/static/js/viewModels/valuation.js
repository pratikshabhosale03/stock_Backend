/*define(["knockout"], function(ko) {
  function ValuationViewModel() {
    this.dmatNumber = ko.observable("");
    this.totalValue = ko.observable(null);

    this.calculateValuation = () => {
      fetch(`/api/valuation/${this.dmatNumber()}`, {
        method: "GET",
        headers: { "Content-Type": "application/json" }
      })
      .then(response => {
        if (!response.ok) throw new Error("Valuation failed");
        return response.json();
      })
      .then(data => this.totalValue(data.totalValue))
      .catch(err => alert(err.message));
    };
  }

  return ValuationViewModel;
});
*/

define(["knockout"], function (ko) {
  function ValuationViewModel() {
    this.valuation = ko.observable(0);

    this.loadValuation = () => {
      const dmat = localStorage.getItem("dmatAccNo");
      if (!dmat) return oj.Router.rootInstance.go("login");

      fetch(`/stockholdings/valuation/${dmat}`)
        .then(res => res.json())
        .then(data => {
          const total = data.reduce((sum, h) => sum + h.valuation, 0);
          this.valuation(total);
        })
        .catch(err => alert("Could not fetch valuation"));
    };

    this.loadValuation();
  }

  return new ValuationViewModel();
});
