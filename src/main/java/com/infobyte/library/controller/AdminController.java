package com.infobyte.library.controller;

import com.infobyte.library.model.Book;
import com.infobyte.library.model.User;
import com.infobyte.library.model.Query;
import com.infobyte.library.repository.QueryRepository;
import com.infobyte.library.service.BookService;
import com.infobyte.library.service.IssueService;
import com.infobyte.library.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final BookService bookService;
    private final UserService userService;
    private final IssueService issueService;
    private final QueryRepository queryRepository;

    public AdminController(BookService bookService, UserService userService, IssueService issueService, QueryRepository queryRepository) {
        this.bookService = bookService;
        this.userService = userService;
        this.issueService = issueService;
        this.queryRepository = queryRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalBooks", bookService.getAllBooks().size());
        model.addAttribute("totalUsers", userService.getAllUsers().size());
        model.addAttribute("totalIssues", issueService.getAllIssues().size());
        return "admin/dashboard";
    }

    // Book Management
    @GetMapping("/books")
    public String manageBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("newBook", new Book());
        return "admin/books";
    }

    @PostMapping("/books/add")
    public String addBook(@ModelAttribute Book book) {
        bookService.saveBook(book);
        return "redirect:/admin/books";
    }

    @GetMapping("/books/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.getBookById(id));
        return "admin/edit-book";
    }

    @PostMapping("/books/edit/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book) {
        book.setId(id);
        bookService.saveBook(book);
        return "redirect:/admin/books";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/admin/books";
    }

    // User Management
    @GetMapping("/users")
    public String manageUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin/users";
    }

    @GetMapping("/users/add-admin")
    public String addAdminPage(Model model) {
        model.addAttribute("user", new User());
        return "admin/add-admin";
    }

    @PostMapping("/users/add-admin")
    public String addAdminSubmit(@ModelAttribute User user, Model model) {
        try {
            userService.registerAdminUser(user);
            return "redirect:/admin/users?success";
        } catch (Exception e) {
            model.addAttribute("error", "Username or email already exists!");
            return "admin/add-admin";
        }
    }

    // Issue and Fine Management
    @GetMapping("/issues")
    public String manageIssues(Model model) {
        model.addAttribute("issues", issueService.getAllIssues());
        return "admin/issues";
    }

    @GetMapping("/issues/paid/{id}")
    public String markFinePaid(@PathVariable Long id) {
        issueService.markFineAsPaid(id);
        return "redirect:/admin/issues";
    }

    // Queries Management
    @GetMapping("/queries")
    public String viewQueries(Model model) {
        model.addAttribute("queries", queryRepository.findAll());
        return "admin/queries";
    }

    @PostMapping("/queries/resolve/{id}")
    public String resolveQuery(@PathVariable Long id, @RequestParam String response) {
        Query query = queryRepository.findById(id).orElseThrow();
        query.setResponse(response);
        query.setStatus("RESOLVED");
        queryRepository.save(query);
        return "redirect:/admin/queries";
    }
}
