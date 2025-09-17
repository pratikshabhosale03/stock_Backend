/**
 * @license
 * Copyright (c) 2014, 2025, Oracle and/or its affiliates.
 * Licensed under The Universal Permissive License (UPL), Version 1.0
 * as shown at https://oss.oracle.com/licenses/upl/
 * @ignore
 */
define([
  "knockout",
  "ojs/ojcontext",
  "ojs/ojmodule-element-utils",
  "ojs/ojknockouttemplateutils",
  "ojs/ojcorerouter",
  "ojs/ojmodulerouter-adapter",
  "ojs/ojknockoutrouteradapter",
  "ojs/ojurlparamadapter",
  "ojs/ojresponsiveutils",
  "ojs/ojresponsiveknockoututils",
  "ojs/ojarraydataprovider",
  "ojs/ojdrawerpopup",
  "ojs/ojmodule-element",
  "ojs/ojknockout"
], function (
  ko,
  Context,
  ModuleElementUtils,
  KnockoutTemplateUtils,
  CoreRouter,
  ModuleRouterAdapter,
  KnockoutRouterAdapter,
  UrlParamAdapter,
  ResponsiveUtils,
  ResponsiveKnockoutUtils,
  ArrayDataProvider
) {
  Context.getPageContext().getBusyContext().applicationBootstrapComplete();

  return new function AppController() {
    const self = this;

    // Template utils
    this.KnockoutTemplateUtils = KnockoutTemplateUtils;

    // Accessibility announcement
    this.manner = ko.observable("polite");
    this.message = ko.observable();
    const announcementHandler = (event) => {
      this.message(event.detail.message);
      this.manner(event.detail.manner);
    };
    document.getElementById("globalBody").addEventListener("announce", announcementHandler, false);

    // Responsive screen observables
    const smQuery = ResponsiveUtils.getFrameworkQuery(ResponsiveUtils.FRAMEWORK_QUERY_KEY.SM_ONLY);
    this.smScreen = ResponsiveKnockoutUtils.createMediaQueryObservable(smQuery);

    const mdQuery = ResponsiveUtils.getFrameworkQuery(ResponsiveUtils.FRAMEWORK_QUERY_KEY.MD_UP);
    this.mdScreen = ResponsiveKnockoutUtils.createMediaQueryObservable(mdQuery);

    // Router configuration
    const navRoutes = [
  { path: "", redirect: "login" }, // Default route

  // 🔐 Authentication
  { path: "login", detail: { label: "Login", iconClass: "oj-ux-ico-person" } },
  { path: "register", detail: { label: "Register", iconClass: "oj-ux-ico-person-add" } },

  // 👤 Share Holder Features
  { path: "dashboard", detail: { label: "Dashboard", iconClass: "oj-ux-ico-bar-chart" } },
  { path: "buysell", detail: { label: "Buy/Sell Shares", iconClass: "oj-ux-ico-cart" } },
  { path: "valuation", detail: { label: "Holdings & Valuation", iconClass: "oj-ux-ico-dollar" } },
  { path: "profile", detail: { label: "Profile Settings", iconClass: "oj-ux-ico-contact" } },
  { path: "logout", detail: { label: "Logout", iconClass: "oj-ux-ico-exit" } },

  // 🛠️ Administrator Features
  { path: "adminlogin", detail: { label: "Admin Login", iconClass: "oj-ux-ico-lock" } },
  { path: "stockcrud", detail: { label: "Manage Stocks", iconClass: "oj-ux-ico-database" } }
];


    const router = new CoreRouter(navRoutes, { urlAdapter: new UrlParamAdapter() });
   // window.appRouter = router;
    self.router = router;

    router.sync();

    this.moduleAdapter = new ModuleRouterAdapter(router);
    this.selection = new KnockoutRouterAdapter(router);

    // Navigation drawer
  /*  this.navDataProvider = new ArrayDataProvider(navRoutes.slice(1), { keyAttributes: "path" });
    this.sideDrawerOn = ko.observable(false);
    this.mdScreen.subscribe(() => {
      self.sideDrawerOn(false);
    });
    this.toggleDrawer = () => {
      self.sideDrawerOn(!self.sideDrawerOn());
    };

    // App info
    this.appName = ko.observable("Stock Holdings Portal");
    this.userLogin = ko.observable("demo.user@stocks.com");
    this.isAuthenticated = ko.observable(false);

    // Footer links
    this.footerLinks = [
      {
        name: "About Oracle",
        linkId: "aboutOracle",
        linkTarget: "http://www.oracle.com/us/corporate/index.html#menu-about"
      },
      {
        name: "Contact Us",
        id: "contactUs",
        linkTarget: "http://www.oracle.com/us/corporate/contact/index.html"
      },
      {
        name: "Legal Notices",
        id: "legalNotices",
        linkTarget: "http://www.oracle.com/us/legal/index.html"
      },
      {
        name: "Terms Of Use",
        id: "termsOfUse",
        linkTarget: "http://www.oracle.com/us/legal/terms/index.html"
      },
      {
        name: "Your Privacy Rights",
        id: "yourPrivacyRights",
        linkTarget: "http://www.oracle.com/us/legal/privacy/index.html"
      }
    ]; */
    this.appName = ko.observable("Stock Holdings Portal");
    this.userLogin = ko.observable("demo.user@stocks.com");
  };
});
