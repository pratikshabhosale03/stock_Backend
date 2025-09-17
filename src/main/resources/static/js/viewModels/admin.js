define(["knockout"], function (ko) {
  function AdminLoginViewModel() {
    this.username = ko.observable("");
    this.password = ko.observable("");

    this.login = () => {
      fetch("/admin/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          adminUid: this.username(),
          adminPwd: this.password()
        })
      })
        .then(res => res.ok ? res.text() : Promise.reject("Invalid credentials"))
        .then(adminId => {
          localStorage.setItem("adminId", adminId);
          oj.Router.rootInstance.go("stockcrud");
        })
        .catch(err => alert(err));
    };
  }

  return new AdminLoginViewModel();
});
