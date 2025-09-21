package My.Web.Really.Me.controller;

import My.Web.Really.Me.model.ContactMessage;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {

    // in-memory store for demo (clear on restart)
    private final List<ContactMessage> messages = new ArrayList<>();

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("name", "Suman Tamang");
        model.addAttribute("college", "Patan College for Professional Studies, Lalitpur");
        return "index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("joined", "January 2025");
        model.addAttribute("bio", "I love coding and debugging. Python feels easier than Java, and since childhood I've been interested in art — HTML/CSS/JS let me combine art & code.");
        return "about";
    }

    @GetMapping("/skills")
    public String skills(Model model) {
        // skills as [category, items]
        List<String[]> skills = new ArrayList<>();
        skills.add(new String[]{"Programming", "Java, Python, JavaScript, HTML, CSS"});
        skills.add(new String[]{"Frameworks / Tools", "Spring Boot, Thymeleaf, IntelliJ, VS Code, Git"});
        skills.add(new String[]{"Design", "UI/UX, Responsive Design, Wireframing"});
        skills.add(new String[]{"Other", "Debugging, Problem Solving, Digital Art"});
        model.addAttribute("skillsTable", skills);
        return "skills";
    }

    @GetMapping("/contact")
    public String contactForm(Model model) {
        model.addAttribute("email", "sumanofficial0077@gmail.com");
        model.addAttribute("phone", "--------");
        model.addAttribute("subjectDefault", "Software Engineer");
        return "contact";
    }

    @PostMapping("/contact")
    public String submitContact(@ModelAttribute ContactMessage message, Model model) {
        messages.add(message);
        model.addAttribute("success", true);
        model.addAttribute("email", "sumanofficial0077@gmail.com");
        model.addAttribute("phone", "--------");
        model.addAttribute("subjectDefault", "Software Engineer");
        return "contact";
    }

    // (Optional) quick JSON view of messages for testing
    @GetMapping("/messages")
    @ResponseBody
    public List<ContactMessage> messages() { return messages; }
}
