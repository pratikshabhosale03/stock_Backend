/**
 * @license
 * Copyright (c) 2014, 2025, Oracle and/or its affiliates.
 * Licensed under The Universal Permissive License (UPL), Version 1.0
 * as shown at https://oss.oracle.com/licenses/upl/
 * @ignore
 */
/*define(["../accUtils"],(function(e){return function(){this.connected=()=>{e.announce("Dashboard page loaded.","assertive"),document.title="Dashboard"},this.disconnected=()=>{},this.transitionCompleted=()=>{}}})); */

/*define(["knockout", "ojs/ojarraydataprovider"], function(ko, ArrayDataProvider) {
  function DashboardViewModel() {
    this.title = ko.observable("My Stock Holdings");
    this.holdings = ko.observableArray([]);
    this.holdingsDataProvider = new ArrayDataProvider(this.holdings, { keyAttributes: "stockName" });

    this.totalValuation = ko.computed(() => {
      return this.holdings().reduce((sum, h) => sum + h.valuation, 0);
    });

    this.loadHoldings = () => {
      const dmat = localStorage.getItem("dmatAccNo");
      if (!dmat) {
        alert("DMAT number not found. Please log in.");
        return;
      }

      fetch(`/stockholdings/valuation/${dmat}`, {
        method: "GET",
        headers: { "Content-Type": "application/json" }
      })
      .then(response => {
        if (!response.ok) {
          throw new Error("Failed to fetch holdings");
        }
        return response.json();
      })
      .then(data => {
        // Ensure each item matches the expected DTO structure
        const formatted = data.map(item => ({
          stockName: item.stockName,
          quantity: item.quantity,
          price: item.price,
          valuation: item.valuation
        }));
        this.holdings(formatted);
      })
      .catch(err => {
        console.error("Error loading holdings:", err);
        alert("Could not load holdings. Please try again.");
      });
    };

    this.loadHoldings();
  }

  return DashboardViewModel;
});



define(["knockout", "ojs/ojarraydataprovider"], function (ko, ArrayDataProvider) {
  function DashboardViewModel() {
    this.holdings = ko.observableArray([]);
    this.holdingsDataProvider = new ArrayDataProvider(this.holdings, { keyAttributes: "stockName" });

    this.totalValuation = ko.computed(() => {
      return this.holdings().reduce((sum, h) => sum + h.valuation, 0);
    });

    this.loadHoldings = () => {
      const dmat = localStorage.getItem("dmatAccNo");
      //if (!dmat) return oj.Router.rootInstance.go("login");

      if (!dmat) {
          window.appRouter.go("login");
           return;
      }

      fetch(`/stockholdings/valuation/${dmat}`)
        .then(res => res.json())
        .then(data => this.holdings(data))
        .catch(err => alert("Could not load holdings"));
    };

    this.loadHoldings();
  }

  return new DashboardViewModel();
}); 

define(["knockout", "ojs/ojarraydataprovider"], function (ko, ArrayDataProvider) {
  function DashboardViewModel(params) {
    const router = params.router;

    this.holdings = ko.observableArray([]);
    this.holdingsDataProvider = new ArrayDataProvider(this.holdings, { keyAttributes: "stockName" });

    this.totalValuation = ko.computed(() => {
      return this.holdings().reduce((sum, h) => sum + h.valuation, 0);
    });

    this.loadHoldings = () => {
      const dmat = localStorage.getItem("dmatAccNo");
      if (!dmat) {
        router.go("login");
        return;
      }

      fetch(`/stockholdings/valuation/${dmat}`)
        .then(res => res.json())
        .then(data => this.holdings(data))
        .catch(err => alert("Could not load holdings"));
    };

    this.loadHoldings();
  }

  return DashboardViewModel;
});

*/

define(["knockout", "ojs/ojarraydataprovider"], function (ko, ArrayDataProvider) {
  function DashboardViewModel(params) {
    const router = params.router;

    this.holdings = ko.observableArray([]);
    this.holdingsDataProvider = new ArrayDataProvider(this.holdings, { keyAttributes: "stockName" });

    this.totalValuation = ko.computed(() => {
      return this.holdings().reduce((sum, h) => sum + h.valuation, 0);
    });

    this.loadHoldings = () => {
      const dmat = localStorage.getItem("dmatAccNo");
      if (!dmat) {
        router.go("login");
        return;
      }

      fetch(`/stockholdings/valuation/${dmat}`)
        .then(res => res.json())
        .then(data => this.holdings(data))
        .catch(err => alert("Could not load holdings"));
    };

    this.loadHoldings();
  }

  return DashboardViewModel;
});
