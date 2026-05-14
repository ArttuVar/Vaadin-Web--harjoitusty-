package com.example.application.views.asiakkaat;

import com.example.application.data.Bookstorecustomers;
import com.example.application.services.BookstorecustomersService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.dependency.Uses;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.data.renderer.LitRenderer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.data.VaadinSpringDataHelpers;
import jakarta.annotation.security.RolesAllowed;
import java.util.Optional;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.vaadin.lineawesome.LineAwesomeIconUrl;

@PageTitle("Asiakkaat")
@Route("customers/:bookstorecustomersID?/:action?(edit)")
@Menu(order = 3, icon = LineAwesomeIconUrl.USER)
@RolesAllowed("ADMIN")
@Uses(Icon.class)
@Uses(Icon.class)
public class AsiakkaatView extends Div implements BeforeEnterObserver {

    private final String BOOKSTORECUSTOMERS_ID = "bookstorecustomersID";
    private final String BOOKSTORECUSTOMERS_EDIT_ROUTE_TEMPLATE = "customers/%s/edit";

    private final Grid<Bookstorecustomers> grid = new Grid<>(Bookstorecustomers.class, false);

    private TextField firstName;
    private TextField lastName;
    private TextField email;
    private TextField phone;
    private Checkbox reservation;
    private Checkbox activeburrow;

    private final Button cancel = new Button("Cancel");
    private final Button save = new Button("Save");

    private final BeanValidationBinder<Bookstorecustomers> binder;

    private Bookstorecustomers bookstorecustomers;

    private final BookstorecustomersService bookstorecustomersService;

    public AsiakkaatView(BookstorecustomersService bookstorecustomersService) {
        this.bookstorecustomersService = bookstorecustomersService;
        addClassNames("asiakkaat-view");

        // Create UI
        SplitLayout splitLayout = new SplitLayout();

        createGridLayout(splitLayout);
        createEditorLayout(splitLayout);

        add(splitLayout);

        // Configure Grid
        grid.addColumn("firstName").setAutoWidth(true);
        grid.addColumn("lastName").setAutoWidth(true);
        grid.addColumn("email").setAutoWidth(true);
        grid.addColumn("phone").setAutoWidth(true);
        LitRenderer<Bookstorecustomers> reservationRenderer = LitRenderer.<Bookstorecustomers>of(
                "<vaadin-icon icon='vaadin:${item.icon}' style='width: var(--lumo-icon-size-s); height: var(--lumo-icon-size-s); color: ${item.color};'></vaadin-icon>")
                .withProperty("icon", reservation -> reservation.isReservation() ? "check" : "minus")
                .withProperty("color",
                        reservation -> reservation.isReservation()
                                ? "var(--lumo-primary-text-color)"
                                : "var(--lumo-disabled-text-color)");

        grid.addColumn(reservationRenderer).setHeader("Reservation").setAutoWidth(true);

        LitRenderer<Bookstorecustomers> activeburrowRenderer = LitRenderer.<Bookstorecustomers>of(
                "<vaadin-icon icon='vaadin:${item.icon}' style='width: var(--lumo-icon-size-s); height: var(--lumo-icon-size-s); color: ${item.color};'></vaadin-icon>")
                .withProperty("icon", activeburrow -> activeburrow.isActiveburrow() ? "check" : "minus")
                .withProperty("color",
                        activeburrow -> activeburrow.isActiveburrow()
                                ? "var(--lumo-primary-text-color)"
                                : "var(--lumo-disabled-text-color)");

        grid.addColumn(activeburrowRenderer).setHeader("Activeburrow").setAutoWidth(true);

        grid.setItems(
                query -> bookstorecustomersService.list(VaadinSpringDataHelpers.toSpringPageRequest(query)).stream());
        grid.addThemeVariants(GridVariant.LUMO_NO_BORDER);

        // when a row is selected or deselected, populate form
        grid.asSingleSelect().addValueChangeListener(event -> {
            if (event.getValue() != null) {
                UI.getCurrent()
                        .navigate(String.format(BOOKSTORECUSTOMERS_EDIT_ROUTE_TEMPLATE, event.getValue().getId()));
            } else {
                clearForm();
                UI.getCurrent().navigate(AsiakkaatView.class);
            }
        });

        // Configure Form
        binder = new BeanValidationBinder<>(Bookstorecustomers.class);

        // Bind fields. This is where you'd define e.g. validation rules

        binder.bindInstanceFields(this);

        cancel.addClickListener(e -> {
            clearForm();
            refreshGrid();
        });

        save.addClickListener(e -> {
            try {
                if (this.bookstorecustomers == null) {
                    this.bookstorecustomers = new Bookstorecustomers();
                }
                binder.writeBean(this.bookstorecustomers);
                bookstorecustomersService.save(this.bookstorecustomers);
                clearForm();
                refreshGrid();
                Notification.show("Data updated");
                UI.getCurrent().navigate(AsiakkaatView.class);
            } catch (ObjectOptimisticLockingFailureException exception) {
                Notification n = Notification.show(
                        "Error updating the data. Somebody else has updated the record while you were making changes.");
                n.setPosition(Position.MIDDLE);
                n.addThemeVariants(NotificationVariant.LUMO_ERROR);
            } catch (ValidationException validationException) {
                Notification.show("Failed to update the data. Check again that all values are valid");
            }
        });
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        Optional<Long> bookstorecustomersId = event.getRouteParameters().get(BOOKSTORECUSTOMERS_ID)
                .map(Long::parseLong);
        if (bookstorecustomersId.isPresent()) {
            Optional<Bookstorecustomers> bookstorecustomersFromBackend = bookstorecustomersService
                    .get(bookstorecustomersId.get());
            if (bookstorecustomersFromBackend.isPresent()) {
                populateForm(bookstorecustomersFromBackend.get());
            } else {
                Notification.show(String.format("The requested bookstorecustomers was not found, ID = %s",
                        bookstorecustomersId.get()), 3000, Notification.Position.BOTTOM_START);
                // when a row is selected but the data is no longer available,
                // refresh grid
                refreshGrid();
                event.forwardTo(AsiakkaatView.class);
            }
        }
    }

    private void createEditorLayout(SplitLayout splitLayout) {
        Div editorLayoutDiv = new Div();
        editorLayoutDiv.setClassName("editor-layout");

        Div editorDiv = new Div();
        editorDiv.setClassName("editor");
        editorLayoutDiv.add(editorDiv);

        FormLayout formLayout = new FormLayout();
        firstName = new TextField("First Name");
        lastName = new TextField("Last Name");
        email = new TextField("Email");
        phone = new TextField("Phone");
        reservation = new Checkbox("Reservation");
        activeburrow = new Checkbox("Activeburrow");
        formLayout.add(firstName, lastName, email, phone, reservation, activeburrow);

        editorDiv.add(formLayout);
        createButtonLayout(editorLayoutDiv);

        splitLayout.addToSecondary(editorLayoutDiv);
    }

    private void createButtonLayout(Div editorLayoutDiv) {
        HorizontalLayout buttonLayout = new HorizontalLayout();
        buttonLayout.setClassName("button-layout");
        cancel.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        buttonLayout.add(save, cancel);
        editorLayoutDiv.add(buttonLayout);
    }

    private void createGridLayout(SplitLayout splitLayout) {
        Div wrapper = new Div();
        wrapper.setClassName("grid-wrapper");
        splitLayout.addToPrimary(wrapper);
        wrapper.add(grid);
    }

    private void refreshGrid() {
        grid.select(null);
        grid.getDataProvider().refreshAll();
    }

    private void clearForm() {
        populateForm(null);
    }

    private void populateForm(Bookstorecustomers value) {
        this.bookstorecustomers = value;
        binder.readBean(this.bookstorecustomers);

    }
}
