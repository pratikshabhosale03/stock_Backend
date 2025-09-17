define(["knockout"], function (ko) {
  function ProfileViewModel() {
    this.profile = ko.observable({});

    this.loadProfile = () => {
      const dmat = localStorage.getItem("dmatAccNo");
      if (!dmat) return oj.Router.rootInstance.go("login");

      fetch(`/stockholders/${dmat}`)
        .then(res => res.json())
        .then(data => this.profile(data))
        .catch(err => alert("Could not load profile"));
    };

    this.loadProfile();
  }

  return new ProfileViewModel();
});
