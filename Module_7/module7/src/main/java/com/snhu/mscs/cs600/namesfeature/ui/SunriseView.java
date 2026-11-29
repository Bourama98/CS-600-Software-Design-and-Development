/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 7-2 Activity: API Integration and Testing
 * SunriseView.java for displaying sunrise and sunset information.
 * @author: Bourama Mangara
 * @Date: November 5, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.namesfeature.ui;

import com.snhu.mscs.cs600.base.ui.component.ViewToolbar;
import com.snhu.mscs.cs600.namesfeature.data.Results;
import com.snhu.mscs.cs600.namesfeature.data.SunriseService;


import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.theme.lumo.LumoUtility;
import com.vaadin.flow.component.icon.VaadinIcon;

import jakarta.annotation.security.PermitAll;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Displays SunriseSunset.io data in a Vaadin astronomical dashboard.
 * Uses reusable Vaadin layouts for solar and lunar information and
 * displays error feedback if the requested data cannot be loaded.
 */
@Route("sunrise")
@PermitAll
@Menu(order = 2, icon = "vaadin:clipboard-check", title = "Sunrise & Sunset")
public class SunriseView extends VerticalLayout {

    /**
     * Builds the dashboard, retrieves Seattle Space Needle data, and
     * shows an error message if the API request fails.
     *
     * @param sunriseService service used to request astronomical information
     */
    public SunriseView(SunriseService sunriseService) {

        getElement().setAttribute("theme", "dark");

        setWidthFull();
        setPadding(true);
        setSpacing(true);

        addClassNames(
                LumoUtility.Background.BASE,
                LumoUtility.BorderRadius.LARGE
        );

        /**Dashboard header */
        Span subtitle = new Span("THE DAILY SKY");
        subtitle.addClassNames(
                LumoUtility.TextColor.PRIMARY,
                LumoUtility.FontWeight.BOLD
        );
        HorizontalLayout subtitleRow = new HorizontalLayout(
                new ViewToolbar(""),
                subtitle
        );

        subtitleRow.setAlignItems(Alignment.CENTER);
        subtitleRow.setSpacing(false);
        subtitleRow.setPadding(false);

        H2 title = new H2(
                "Celestial & Astronomical Insights"
        );

        VerticalLayout heading = new VerticalLayout(
                subtitleRow, title
        );
        heading.setPadding(false);
        heading.setSpacing(false);


        add(heading, new Hr());

        /** Seattle Space Needle coordinates */
        Results data;

        try {
            data = sunriseService.getSunriseSunset(
                    "47.62061", "-122.34926"
            );
            // for Debugging output purposes only
            System.out.println("Sunrise data");
            System.out.println(data);

        } catch (IllegalArgumentException e) {

            /** Invalid latitude or longitude */
            Notification.show(
                    "Invalid location: " + e.getMessage(),
                    5000,
                    Notification.Position.TOP_CENTER
            );

            add(new H3("Invalid location coordinates"),
                    new Paragraph(e.getMessage()));

            return;

        } catch (IllegalStateException e) {

            /** API returned an error or could not be reached */
            Notification.show(
                    "Unable to retrieve astronomical data.",
                    5000,
                    Notification.Position.TOP_CENTER
            );

            add(new H3("Unable to load astronomical data"),
                    new Paragraph(e.getMessage()));

            return;
        }catch (Exception e) {
            Notification.show(
                    "An unexpected error occurred.",
                    5000,
                    Notification.Position.TOP_CENTER
            );

            add(new H3("Unexpected error"),
                    new Paragraph("Please try again later."));

            return;
        }

        /** Format API date */
        String displayDate = safe(data.date());

        try {
            displayDate = LocalDate.parse(data.date())
                    .format(DateTimeFormatter.ofPattern(
                            "EEEE, MMM d, yyyy",
                            Locale.US
                    ));
        } catch (Exception ignored) {
            /** Preserve the original API date */
        }

        VerticalLayout location = new VerticalLayout(
                new H4("Seattle, Washington"),
                muted(data.timeZone())
        );

        VerticalLayout date = new VerticalLayout(
                new H4(displayDate),
                muted("Day Length: " + safe(data.dayLength()))
        );

        location.setPadding(false);
        location.setSpacing(false);
        date.setPadding(false);
        date.setSpacing(false);

        HorizontalLayout locationRow =
                new HorizontalLayout(location, date);
        locationRow.setWidthFull();
        locationRow.setFlexGrow(1, location, date);

        add(locationRow);

        /** Sunrise, solar noon, sunset */
        Div sunCards = grid(3);

        sunCards.add(
                sunCard(
                        "SUNRISE",
                        data.sunrise(),
                        VaadinIcon.SUN_RISE,
                        true
                ),
                sunCard(
                        "SOLAR NOON",
                        data.solarNoon(),
                        VaadinIcon.SUN,
                        false
                ),
                sunCard(
                        "SUNSET",
                        data.sunset(),
                        VaadinIcon.SUN_DOWN,
                        true
                )
        );

        add(sunCards);

        /** Magic hours panel*/
        VerticalLayout magicHours = panel();

        Span magicTitle = new Span("✧ MAGIC HOURS TIMELINE");
        magicTitle.addClassName(
                LumoUtility.TextColor.SECONDARY
        );

        Div periods = grid(2);

        periods.add(
                periodCard(
                        "Morning",
                        "Blue Hour",
                        data.blueHourMorning(),
                        "Golden Hour",
                        data.goldenHourMorning()
                ),
                periodCard(
                        "Evening",
                        "Golden Hour",
                        data.goldenHourEvening(),
                        "Blue Hour",
                        data.blueHourEvening()
                )
        );

        magicHours.add(magicTitle, periods);

        /** Moon phase panel */
        VerticalLayout moon = panel();

        Span moonTitle = new Span(
                "☾ MOON PHASE & TRANSITIONS"
        );
        moonTitle.addClassName(
                LumoUtility.TextColor.SECONDARY
        );

        var moonIcon = VaadinIcon.MOON.create();
        moonIcon.addClassName(
                LumoUtility.TextColor.PRIMARY
        );

        H3 moonPhase = new H3(safe(data.moonPhase()));

        H2 illumination = new H2(
                data.moonIllumination() == null
                        ? "Not available"
                        : String.format(
                        Locale.US,
                        "%.2f%%",
                        data.moonIllumination()
                )
        );

        illumination.addClassName(
                LumoUtility.TextColor.PRIMARY
        );

        moon.add(
                moonTitle,
                moonIcon,
                moonPhase,
                illumination,
                muted("Moon Illumination")
        );

        /** Two lower panels */
        Div bottom = grid(2);
        bottom.add(magicHours, moon);

        add(bottom);

        /** API attribution */
        Anchor attribution = new Anchor(
                "https://sunrisesunset.io",
                "Data provided by SunriseSunset.io"
        );
        attribution.setTarget("https://sunrisesunset.io");

        add(attribution);
    }

    /**
     * Creates a Vaadin utility-class grid with two or three columns.
     *
     * @param columns number of columns requested; three selects a three-column
     *                grid and other values select a two-column grid
     * @return grid container for dashboard cards
     */
    private Div grid(int columns) {
        Div grid = new Div();

        grid.addClassNames(
                LumoUtility.Display.GRID,
                LumoUtility.Gap.MEDIUM
        );

        if (columns == 3) {
            grid.addClassName(
                    LumoUtility.Grid.Column.COLUMNS_3
            );
        } else {
            grid.addClassName(
                    LumoUtility.Grid.Column.COLUMNS_2
            );
        }

        grid.setWidthFull();
        return grid;
    }

    /**
     * Creates a reusable dashboard panel with Lumo styling.
     *
     * @return padded, bordered Vaadin layout
     */
    private VerticalLayout panel() {
        VerticalLayout panel = new VerticalLayout();

        panel.setWidthFull();
        panel.setPadding(true);
        panel.setSpacing(true);

        panel.addClassNames(
                LumoUtility.Background.CONTRAST_5,
                LumoUtility.Border.ALL,
                LumoUtility.BorderColor.CONTRAST_10,
                LumoUtility.BorderRadius.LARGE
        );

        return panel;
    }

    /**
     * Creates a card for a solar event and its time.
     *
     * @param name heading shown on the card
     * @param value reported time or other display value
     * @param icon icon representing the event
     * @param warmAccent whether to use the warning accent rather than primary
     * @return populated Vaadin card
     */
    private VerticalLayout sunCard(
            String name,
            String value,
            VaadinIcon icon,
            boolean warmAccent) {

        VerticalLayout card = panel();

        var symbol = icon.create();

        symbol.addClassName(warmAccent
                ? LumoUtility.TextColor.WARNING
                : LumoUtility.TextColor.PRIMARY);

        Span heading = new Span(name);
        heading.addClassName(warmAccent
                ? LumoUtility.TextColor.WARNING
                : LumoUtility.TextColor.PRIMARY);

        H2 time = new H2(safe(value));

        card.add(symbol, heading, time);
        return card;
    }

    /**
     * Creates a morning or evening panel for two astronomical time intervals.
     *
     * @param name panel heading
     * @param firstLabel name of the first interval
     * @param first first interval to display
     * @param secondLabel name of the second interval
     * @param second second interval to display
     * @return populated interval panel
     */
    private VerticalLayout periodCard(
            String name,
            String firstLabel,
            Results.TimeInterval first,
            String secondLabel,
            Results.TimeInterval second) {

        VerticalLayout card = panel();

        card.add(
                new H4(name),
                new Hr(),
                hourLabel(firstLabel),
                muted(formatInterval(first)),
                hourLabel(secondLabel),
                muted(formatInterval(second))
        );

        return card;
    }

    /**
     * Creates a golden-hour or blue-hour label with a Lumo accent.
     *
     * @param name label to display
     * @return styled Vaadin text component
     */
    private Span hourLabel(String name) {
        Span label = new Span(name);

        label.addClassName(
                name.equals("Golden Hour")
                        ? LumoUtility.TextColor.WARNING
                        : LumoUtility.TextColor.PRIMARY
        );

        return label;
    }

    /**
     * Displays a value using Lumo's secondary text color.
     *
     * @param value text to display
     * @return secondary text component with missing-value fallback
     */
    private Span muted(String value) {
        Span text = new Span(safe(value));
        text.addClassName(
                LumoUtility.TextColor.SECONDARY
        );
        return text;
    }

    /**
     * Formats the beginning and end of a magic-hour interval.
     *
     * @param interval interval returned by the external API, possibly null
     * @return formatted time range or a missing-value message
     */
    private String formatInterval(
            Results.TimeInterval interval) {

        if (interval == null) {
            return "Not available";
        }

        return safe(interval.begin())
                + " – "
                + safe(interval.end());
    }

    /**
     * Substitutes a readable label when an API string is missing or blank.
     *
     * @param value potentially missing API value
     * @return original value or "Not available"
     */
    private String safe(String value) {
        return value == null || value.isBlank()
                ? "Not available"
                : value;
    }

}
