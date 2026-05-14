package com.example.application.views.kotinäkymä;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import org.vaadin.lineawesome.LineAwesomeIconUrl;

@PageTitle("Kotinäkymä")
@Route("")
@Menu(order = 0, icon = LineAwesomeIconUrl.HOME_SOLID)
@AnonymousAllowed
public class KotinäkymäView extends Composite<VerticalLayout> {

    public KotinäkymäView() {
        H1 h1 = new H1();
        H3 h3 = new H3();
        LoginForm loginForm = new LoginForm();
        LoginForm loginForm2 = new LoginForm();
        LoginForm loginForm3 = new LoginForm();
        LoginForm loginForm4 = new LoginForm();
        getContent().setWidth("100%");
        getContent().getStyle().set("flex-grow", "1");
        h1.setText("Tervetuloa kirjakauppaan!");
        getContent().setAlignSelf(FlexComponent.Alignment.CENTER, h1);
        h1.setWidth("max-content");
        h3.setText(
                "Jotta voit nähdä kirjat, sinun pitää kirjautua sisään. Jollet ole kirjautunut, siunun pitää rekisteröityä sivulle.");
        getContent().setAlignSelf(FlexComponent.Alignment.CENTER, h3);
        h3.setWidth("max-content");
        loginForm.setWidth("100%");
        loginForm2.setWidth("100%");
        loginForm3.setWidth("100%");
        loginForm4.setWidth("100%");
        getContent().add(h1);
        getContent().add(h3);
        getContent().add(loginForm);
        getContent().add(loginForm2);
        getContent().add(loginForm3);
        getContent().add(loginForm4);
    }
}
