/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 5-2 Activity: Implementing a Framework-Based Web Interface
 * Author: Bourama Mangara
 * Date: October 22, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.module5.booksfeature.ui;


import com.snhu.mscs.cs600.module5.booksfeature.data.Book;
import com.snhu.mscs.cs600.module5.booksfeature.data.BookService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.snhu.mscs.cs600.module5.base.ui.component.ViewToolbar;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Route("books")
@PermitAll
@Menu(order = 1, icon = "vaadin:clipboard-check", title = "Book List")
public class BookView extends VerticalLayout {

//    @Autowired
//    private BookService bookService;
//
//    public BookView(BookService bookServ) {
//        this.bookService = bookServ;
//        Grid<Book> grid = new Grid<>(Book.class, false);
//        grid.addColumn(Book::getTitle).setHeader("Title");
//        grid.addColumn(Book::getAuthor).setHeader("Author");
//        grid.addColumn(Book::getYear).setHeader("Year");
//
//        List<Book> books = bookService.findAllBooks();
//        grid.setItems(books);
//        add(new ViewToolbar("Book List"));
//        add(grid);
//
//
//    }

    private final BookService bookService;
    private final Grid<Book> grid =
            new Grid<>(Book.class, false);

    public BookView(BookService bookService) {

        this.bookService = bookService;

        setWidthFull();
        setPadding(true);
        setSpacing(true);

        // Page title
        H2 title = new H2("Books List");
        title.getStyle().set("margin", "0");

        // Button for creating new book records
        Button addBook = new Button(
                "Add Book",
                event -> openBookDialog(null)
        );

        addBook.addThemeVariants(
                ButtonVariant.LUMO_PRIMARY);

        HorizontalLayout toolbar =
                new HorizontalLayout(title, addBook);

        toolbar.setWidthFull();
        toolbar.setAlignItems(Alignment.CENTER);
        toolbar.expand(title);

        // Database columns to display in the grid
        grid.addColumn(Book::getTitle)
                .setHeader("Title")
                .setSortable(true);

        grid.addColumn(Book::getAuthor)
                .setHeader("Author")
                .setSortable(true);

        grid.addColumn(Book::getYear)
                .setHeader("Year")
                .setSortable(true);

        // Edit and Delete buttons for each book
        grid.addComponentColumn(book -> {

            Button editButton = new Button(
                    "Edit",
                    event -> openBookDialog(book)
            );

            Button deleteButton = new Button(
                    "Delete",
                    event -> confirmDelete(book)
            );

            deleteButton.addThemeVariants(
                    ButtonVariant.LUMO_ERROR,
                    ButtonVariant.LUMO_TERTIARY
            );

            return new HorizontalLayout(
                    editButton, deleteButton
            );

        }).setHeader("Actions");

        // Grid remains read-only: no inline editor.
        grid.setSelectionMode(
                Grid.SelectionMode.NONE);

        grid.setWidthFull();
        grid.setHeight("450px");

        // Retrieve data from PostgreSQL
        refreshGrid();

        add(toolbar, grid);
    }

    /**
     * Refresh the book list from the database and update the grid.
     * This method is called after adding, editing, or deleting a book.
     * It retrieves the latest list of books from the BookService
     * and updates the grid to reflect any changes.
     * This ensures that the UI always displays the most current data.
     */
    private void refreshGrid() {
        grid.setItems(bookService.findAllBooks());
    }

    /**
     * Open the Add Book or Edit Book dialog.
     *
     * @param book Null for a new book,
     *             existing Book for editing.
     */
    private void openBookDialog(Book book) {

        boolean isEditing = book != null;

        Dialog dialog = new Dialog();

        dialog.setHeaderTitle(
                isEditing ? "Edit Book" : "Add Book");

        // Input fields
        TextField titleField =
                new TextField("Title");

        TextField authorField =
                new TextField("Author");

        IntegerField yearField =
                new IntegerField("Publication Year");

        titleField.setRequiredIndicatorVisible(true);
        authorField.setRequiredIndicatorVisible(true);
        yearField.setRequiredIndicatorVisible(true);

        yearField.setMin(1000);
        yearField.setMax(9999);
        yearField.setStep(1);

        titleField.setWidthFull();
        authorField.setWidthFull();
        yearField.setWidthFull();

        // Fill fields when editing an existing book
        if (isEditing) {
            titleField.setValue(book.getTitle());
            authorField.setValue(book.getAuthor());
            yearField.setValue(book.getYear());
        }

        VerticalLayout form = new VerticalLayout(
                titleField,
                authorField,
                yearField
        );

        form.setPadding(false);
        form.setSpacing(true);

        dialog.add(form);

        // Cancel button
        Button cancelButton = new Button(
                "Cancel",
                event -> dialog.close()
        );

        // Save button
        Button saveButton = new Button(
                "Save",
                event -> {

                    String title =
                            titleField.getValue().trim();

                    String author =
                            authorField.getValue().trim();

                    Integer year =
                            yearField.getValue();

                    // Validate input
                    if (title.isBlank()
                            || author.isBlank()
                            || year == null
                            || year < 1000
                            || year > 9999) {

                        Notification.show(
                                "Please enter a valid " +
                                        "title, author, and year.");

                        return;
                    }

                    try {

                        if (isEditing) {

                            bookService.updateBook(
                                    book.getId(),
                                    title,
                                    author,
                                    year
                            );

                            Notification.show(
                                    "Book updated successfully");

                        } else {

                            bookService.insertBook(
                                    title,
                                    author,
                                    year
                            );

                            Notification.show(
                                    "Book added successfully");
                        }

                        refreshGrid();
                        dialog.close();

                    } catch (RuntimeException ex) {

                        Notification.show(
                                "Unable to save book: "
                                        + ex.getMessage());
                    }
                }
        );

        saveButton.addThemeVariants(
                ButtonVariant.LUMO_PRIMARY);

        dialog.getFooter().add(
                cancelButton,
                saveButton
        );

        dialog.open();
    }

    /**
     * Ask for confirmation before deleting.
     * Call the BookService to delete the book if confirmed.
     */
    private void confirmDelete(Book book) {

        ConfirmDialog dialog = new ConfirmDialog();

        dialog.setHeader("Delete Book");

        dialog.setText(
                "Are you sure you want to delete \""
                        + book.getTitle() + "\"?"
        );

        dialog.setCancelable(true);
        dialog.setConfirmText("Delete");

        dialog.setConfirmButtonTheme(
                "error primary"
        );
        // Handle the confirmation action
        dialog.addConfirmListener(event -> {

            try {

                bookService.deleteBook(book.getId());

                refreshGrid();

                Notification.show(
                        "Book deleted successfully");

            } catch (RuntimeException ex) {

                Notification.show(
                        "Unable to delete book: "
                                + ex.getMessage());
            }
        });

        dialog.open();
    }

}
