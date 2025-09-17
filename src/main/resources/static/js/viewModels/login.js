/*oj.Router.rootInstance.go("dashboard");

define(["knockout"], function(ko) {
  function LoginViewModel() {
    this.holderUid = ko.observable("");
    this.holderPwd = ko.observable("");

    this.login = () => {
      fetch("/stockholders/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          holderUid: this.holderUid(),
          holderPwd: this.holderPwd()
        })
      })
      .then(res => res.ok ? res.text() : Promise.reject("Login failed"))
      .then(dmat => {
        localStorage.setItem("dmatAccNo", dmat);
        oj.Router.rootInstance.go("dashboard");
      })
      .catch(err => alert(err));
    };
  }

  return new LoginViewModel();
});

define(["knockout"], function (ko) {
  function LoginViewModel() {
    this.username = ko.observable("");
    this.password = ko.observable("");

    this.login = () => {
      fetch("/stockholders/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          holderUid: this.username(),
          holderPwd: this.password()
        })
      })
        .then(res => res.ok ? res.text() : Promise.reject("Login failed"))
        .then(dmat => {
          localStorage.setItem("dmatAccNo", dmat);
         // oj.Router.rootInstance.go("dashboard");
         window.appRouter.go("dashboard");

        })
        .catch(err => alert(err));
    };
  }

  return new LoginViewModel();
});


define(["knockout"], function (ko) {
  function LoginViewModel(params) {
    const router = params.router;

    this.username = ko.observable("");
    this.password = ko.observable("");

    this.login = () => {
      fetch("/stockholders/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          holderUid: this.username(),
          holderPwd: this.password()
        })
      })
        .then(res => res.ok ? res.text() : Promise.reject("Login failed"))
        .then(dmat => {
          localStorage.setItem("dmatAccNo", dmat);
          router.go("dashboard");
        })
        .catch(err => alert(err));
    };
  }

  return LoginViewModel;
});
*/
define(["knockout"], function (ko) {
  function LoginViewModel(params) {
    const router = params.router;

    this.username = ko.observable("");
    this.password = ko.observable("");

    this.login = () => {
      fetch("/stockholders/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          holderUid: this.username(),
          holderPwd: this.password()
        })
      })
        .then(res => res.ok ? res.text() : Promise.reject("Login failed"))
        .then(dmat => {
          localStorage.setItem("dmatAccNo", dmat);
          router.go("dashboard");
        })
        .catch(err => alert(err));
    };
    this.goToRegister = () => {
  router.go('register');
};

  }

  return LoginViewModel;
});
