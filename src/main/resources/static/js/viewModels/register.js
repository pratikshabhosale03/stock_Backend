define(["knockout"], function (ko) {
  function RegisterViewModel() {
    this.dmatAccNo = ko.observable("");
    this.fname = ko.observable("");
    this.lname = ko.observable("");
    this.dob = ko.observable("");
    this.email = ko.observable("");
    this.mobile = ko.observable("");
    this.username = ko.observable("");
    this.password = ko.observable("");

    this.register = () => {
      fetch("/stockholders", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          dmatAccNo: this.dmatAccNo(),
          holderFname: this.fname(),
          holderLname: this.lname(),
          holderDob: this.dob(),
          holderEmail: this.email(),
          holderMobile: this.mobile(),
          holderUid: this.username(),
          holderPwd: this.password()
        })
      })
        .then(res => res.json())
        .then(data => {
          localStorage.setItem("dmatAccNo", data.dmatAccNo);
          oj.Router.rootInstance.go("dashboard");
        })
        .catch(err => alert("Registration failed"));
    };
  }

  return new RegisterViewModel();
});
