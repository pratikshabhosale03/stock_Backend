define([], function () {
  function LogoutViewModel() {
    localStorage.removeItem("dmatAccNo");
    oj.Router.rootInstance.go("login");
  }

  return new LogoutViewModel();
});
