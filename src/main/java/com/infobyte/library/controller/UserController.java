package com.infobyte.library.controller;

import com.infobyte.library.model.Book;
import com.infobyte.library.model.Query;
import com.infobyte.library.model.User;
import com.infobyte.library.repository.QueryRepository;
import com.infobyte.library.service.BookService;
import com.infobyte.library.service.IssueService;
import com.infobyte.library.service.ReservationService;
import com.infobyte.library.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
@RequestMapping("/user")
public class UserController {

    private final BookService bookService;
    private final UserService userService;
    private final IssueService issueService;
    private final ReservationService reservationService;
    private final QueryRepository queryRepository;

    public UserController(BookService bookService, UserService userService, IssueService issueService, ReservationService reservationService, QueryRepository queryRepository) {
        this.bookService = bookService;
        this.userService = userService;
        this.issueService = issueService;
        this.reservationService = reservationService;
        this.queryRepository = queryRepository;
    }

    private User getLoggedInUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userService.findByUsername(auth.getName());
    }

    @GetMapping("/dashboard")
    public String dashboard(@RequestParam(required = false) String search, Model model) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("books", bookService.searchBooks(search));
        } else {
            model.addAttribute("books", bookService.getAllBooks());
        }
        return "user/dashboard";
    }

    @GetMapping("/books/{id}")
    public String bookDetails(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.getBookById(id));
        return "user/book-details";
    }

    @PostMapping("/issue/{bookId}")
    public String issueBook(@PathVariable Long bookId, Model model) {
        try {
            issueService.issueBook(getLoggedInUser(), bookService.getBookById(bookId));
            return "redirect:/user/my-issues?success";
        } catch (Exception e) {
            return "redirect:/user/books/" + bookId + "?error=" + e.getMessage();
        }
    }

    @PostMapping("/return/{issueId}")
    public String returnBook(@PathVariable Long issueId) {
        issueService.returnBook(issueId);
        return "redirect:/user/my-issues";
    }

    @PostMapping("/reserve/{bookId}")
    public String reserveBook(@PathVariable Long bookId) {
        reservationService.reserveBook(getLoggedInUser(), bookService.getBookById(bookId));
        return "redirect:/user/dashboard?reserved";
    }

    @GetMapping("/my-issues")
    public String myIssues(Model model) {
        model.addAttribute("issues", issueService.getIssuesByUser(getLoggedInUser()));
        return "user/my-issues";
    }

    @GetMapping("/contact")
    public String contactForm(Model model) {
        model.addAttribute("query", new Query());
        return "user/contact";
    }

    @PostMapping("/contact")
    public String submitContact(@ModelAttribute Query query) {
        User user = getLoggedInUser();
        query.setName(user.getName());
        query.setEmail(user.getEmail());
        query.setDate(LocalDate.now());
        query.setStatus("UNREAD");
        queryRepository.save(query);
        return "redirect:/user/contact?success";
    }

    @GetMapping("/my-queries")
    public String myQueries(Model model) {
        User user = getLoggedInUser();
        model.addAttribute("queries", queryRepository.findAll().stream()
                .filter(q -> q.getEmail().equals(user.getEmail())).toList());
        return "user/my-queries";
    }
}
