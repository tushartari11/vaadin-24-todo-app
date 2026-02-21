package com.zetcom.learning.vaadin.examplefeature.ui;

import com.vaadin.flow.component.ClientCallable;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.html.Pre;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route("greet-hello")
@JsModule("./recipe/greeting/server-greeting.js")
public class HelloWorldView extends VerticalLayout {

    private final Pre output;

    public HelloWorldView() {

        // Here starts the test playground area.
        output = new Pre();
        output.setWidthFull();
        output.getStyle()
                .set("border", "1px dashed lightgray")
                .set("background-color", "whitesmoke")
                .set("color", "var(--lumo-text-color)")
                .set("font-size", "0.8rem")
                .set("overflow-y", "auto");
        output.setMaxHeight("300px");

        Button clear = new Button("Clear Log", event -> {
            Notification.show("Log cleared");
            output.removeAll();
        });

        Button greetButton = new Button("Greet user with a message", e ->
                getElement().executeJs("window.Vaadin.getServerGreeting(this);")
        );

        add(new HorizontalLayout(clear, greetButton), output);
    }

    @ClientCallable
    public String getGreeting(String name) {
        output.getElement().setText(output.getElement().getText() + "\n" + "Server says: " + name);
        return "Hello " + name;
    }
};
