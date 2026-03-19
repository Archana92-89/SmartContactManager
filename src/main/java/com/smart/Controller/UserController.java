package com.smart.Controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.smart.dao.ContactRepository;
import com.smart.dao.UserRepository;
import com.smart.entities.Contact;
import com.smart.entities.User;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ContactRepository contactRepository;
    
    
    @GetMapping("/search/{query}")
    @ResponseBody
    public List<Contact> search(@PathVariable("query") String query, Principal principal) {

        User user = this.userRepository.getUserByUserName(principal.getName());

        return this.contactRepository.search("%" + query + "%", user.getId());
    }

    // Dashboard
    @RequestMapping("/index")
    public String dashboard(Model model, Principal principal) {

        String userName = principal.getName();
        User user = userRepository.getUserByUserName(userName);

        model.addAttribute("user", user);

        return "normal/user_dashboard";
    }

    // Add Contact Page
    @GetMapping("/add-contact")
    public String openAddContactForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "normal/add_contact_form";
    }

    // Redirect to first page
    @GetMapping("/show-contacts")
    public String redirectToFirstPage() {
        return "redirect:/user/show-contacts/0";
    }

    // Show Contacts with Pagination
    @GetMapping("/show-contacts/{page}")
    public String showContacts(@PathVariable("page") int page, Model model, Principal principal) {

        String username = principal.getName();
        User user = userRepository.getUserByUserName(username);

        Pageable pageable = PageRequest.of(page, 5);

        Page<Contact> contacts = contactRepository.findContactsByUser(user.getId(), pageable);

        model.addAttribute("contacts", contacts);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", contacts.getTotalPages());

        return "normal/show_contacts";
    }

    // Save Contact
    @PostMapping("/save-contact")
    public String saveContact(@ModelAttribute("contact") Contact contact, Principal principal) {

        String username = principal.getName();
        User user = userRepository.getUserByUserName(username);

        contact.setUser(user);

        contactRepository.save(contact);

        return "redirect:/user/show-contacts/0";
    }

    // Delete Contact
    @GetMapping("/delete-contact/{cid}")
    public String deleteContact(@PathVariable("cid") int cid) {

        Contact contact = contactRepository.findById(cid).get();

        contact.setUser(null);

        contactRepository.delete(contact);

        return "redirect:/user/show-contacts/0";
    }

    // Update Form
    @GetMapping("/update-contact/{cid}")
    public String updateForm(@PathVariable("cid") int cid, Model model) {

        Contact contact = contactRepository.findById(cid).get();

        model.addAttribute("contact", contact);

        return "normal/update_contact_form";
    }
    
    @GetMapping("/contact/{cid}")
    public String showContactDetail(@PathVariable("cid") int cid, Model model) {

        Contact contact = contactRepository.findById(cid).get();

        model.addAttribute("contact", contact);

        return "normal/contact_detail";
    }

    // Process Update
    @PostMapping("/process-update")
    public String updateContact(@ModelAttribute Contact contact, Principal principal) {

        String username = principal.getName();
        User user = userRepository.getUserByUserName(username);

        contact.setUser(user);

        contactRepository.save(contact);

        return "redirect:/user/show-contacts/0";
    }
}