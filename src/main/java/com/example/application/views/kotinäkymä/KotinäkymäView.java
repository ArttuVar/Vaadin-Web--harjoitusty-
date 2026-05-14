package com.example.application.views.kotinäkymä;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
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

        getContent().setWidth("100%");
        getContent().getStyle().set("flex-grow", "1");

        h1.setText("Tervetuloa kirjakauppaan!");
        getContent().setAlignSelf(FlexComponent.Alignment.CENTER, h1);
        h1.setWidth("max-content");

        h3.setText("Tutustu kirjakauppamme valikoimaan ja nauti selaamisesta.");
        getContent().setAlignSelf(FlexComponent.Alignment.CENTER, h3);
        h3.setWidth("max-content");

        getContent().add(h1);
        getContent().add(h3);
    }
}