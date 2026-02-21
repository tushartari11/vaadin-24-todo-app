// Expose a helper on window.Vaadin to avoid modifying HTMLElement.prototype
// Usage from server-side executeJs: "window.Vaadin.getServerGreeting(this);"
window.Vaadin = window.Vaadin || {};
if (!window.Vaadin.getServerGreeting) {
    window.Vaadin.getServerGreeting = function (el) {
        const greetingPromise = el.$server.getGreeting("JavaScript");
        greetingPromise.then(greeting => console.log(greeting));
        return greetingPromise;
    };
}