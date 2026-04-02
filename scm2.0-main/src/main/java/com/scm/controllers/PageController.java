package com.scm.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.scm.entities.User;
import com.scm.forms.UserForm;
import com.scm.helpers.Message;
import com.scm.helpers.MessageType;
import com.scm.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class PageController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @RequestMapping("/home")
    public String home(Model model) {
        System.out.println("Home page handler");
        // sending data to view
        model.addAttribute("name", "UTKARSH GUPTA");
        model.addAttribute("githubRepo", "https://github.com/Utkarsh-Gupta-Git-Hub/");
        return "home";
    }

    // about route

    @RequestMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("isLogin", true);
        System.out.println("About page loading");
        return "about";
    }

    // services

    @RequestMapping("/services")
    public String servicesPage() {
        System.out.println("services page loading");
        return "services";
    }

    // contact page

    @GetMapping("/contact")
    public String contact() {
        return new String("contact");
    }

    // this is showing login page
    @GetMapping("/login")
    public String login() {
        return new String("login");
    }

    // registration page
    @GetMapping("/register")
    public String register(Model model) {

        UserForm userForm = new UserForm();
        
        model.addAttribute("userForm", userForm);

        return "register";
    }

    // processing register

    @RequestMapping(value = "/do-register", method = RequestMethod.POST)
    public String processRegister(@Valid @ModelAttribute UserForm userForm, BindingResult rBindingResult,
            HttpSession session) {
        System.out.println("Processing registration");
        // fetch form data
        // UserForm
        System.out.println(userForm);

        // validate form data
        if (rBindingResult.hasErrors()) {
            return "register";
        }

        // TODO::Validate userForm[Next Video]


        User user = new User();
        user.setName(userForm.getName());
        user.setEmail(userForm.getEmail());
        user.setPassword(userForm.getPassword());
        user.setAbout(userForm.getAbout());
        user.setPhoneNumber(userForm.getPhoneNumber());
        user.setEnabled(false);
        user.setProfilePic(
                "data:image/jpeg;base64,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");

        User savedUser = userService.saveUser(user);

        System.out.println("user saved :");

        // message = "Registration Successful"



        Message message = Message.builder().content("Registration Successful.Please check your email to activate your account.").type(MessageType.green).build();

        session.setAttribute("message", message);

        return "redirect:/register";
    }

}
