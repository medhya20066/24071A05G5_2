import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class QuizServlet extends HttpServlet {

    static final String ROLL_NO = "24071A05G5";

    static final String[] ANSWERS = {
        "Paris",
        "Mars",
        "144",
        "Oxygen",
        "William Shakespeare",
        "Pacific Ocean",
        "UK",
        "6",
        "Carbon Dioxide",
        "Cheetah"
    };

    static final String[] QUESTIONS = {
        "What is the capital of France?",
        "Which planet is known as the Red Planet?",
        "What is 12 x 12?",
        "Which element has the chemical symbol O?",
        "Who wrote Romeo and Juliet?",
        "What is the largest ocean on Earth?",
        "Which country invented the World Wide Web?",
        "How many sides does a hexagon have?",
        "What gas do plants absorb from the atmosphere?",
        "Which is the fastest land animal?"
    };

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String studentName = request.getParameter("studentName");
        if (studentName == null || studentName.trim().isEmpty()) {
            studentName = "Student";
        }

        int score = 0;
        String[] userAnswers = new String[10];

        for (int i = 1; i <= 10; i++) {
            String ans = request.getParameter("q" + i);
            userAnswers[i - 1] = (ans != null) ? ans : "Not Answered";
            if (ANSWERS[i - 1].equals(ans)) {
                score++;
            }
        }

        int percent = (score * 100) / 10;

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>QuizBee - Results</title>");
        out.println("<style>");
        out.println("* { box-sizing: border-box; margin: 0; padding: 0; }");
        out.println("body { font-family: Arial, sans-serif; background: #ffffff; color: #000000; }");
        out.println(".header { background: #000000; color: #ffffff; text-align: center; padding: 16px; position: sticky; top: 0; z-index: 999; }");
        out.println(".header h1 { font-size: 1.4rem; font-weight: bold; letter-spacing: 1px; }");
        out.println(".header .rollno { font-size: 0.85rem; margin-top: 4px; color: #cccccc; }");
        out.println(".container { max-width: 700px; margin: 30px auto; padding: 0 20px 40px; }");
        out.println(".score-section { border: 1px solid #000000; padding: 24px; text-align: center; margin-bottom: 30px; }");
        out.println(".score-section h2 { font-size: 1rem; font-weight: normal; margin-bottom: 10px; }");
        out.println(".score-number { font-size: 3rem; font-weight: bold; }");
        out.println(".score-sub { font-size: 0.9rem; margin-top: 6px; color: #444; }");
        out.println(".info-row { display: flex; gap: 0; margin-bottom: 30px; border: 1px solid #000; }");
        out.println(".info-box { flex: 1; padding: 14px; text-align: center; border-right: 1px solid #000; }");
        out.println(".info-box:last-child { border-right: none; }");
        out.println(".info-val { font-size: 1.4rem; font-weight: bold; }");
        out.println(".info-key { font-size: 0.75rem; margin-top: 4px; text-transform: uppercase; color: #555; }");
        out.println("table { width: 100%; border-collapse: collapse; margin-bottom: 24px; font-size: 0.88rem; }");
        out.println("th { background: #000000; color: #ffffff; padding: 10px; text-align: left; }");
        out.println("td { padding: 10px; border-bottom: 1px solid #cccccc; }");
        out.println(".correct { background: #f0f0f0; }");
        out.println(".wrong { background: #ffffff; }");
        out.println("a.back { display: block; width: 100%; padding: 12px; background: #000000; color: #ffffff; font-size: 1rem; font-weight: bold; border: none; cursor: pointer; text-align: center; text-decoration: none; margin-top: 10px; }");
        out.println("a.back:hover { background: #333333; }");
        out.println("footer { text-align: center; padding: 12px; background: #000000; color: #ffffff; font-size: 0.85rem; margin-top: 40px; }");
        out.println("</style></head><body>");

        out.println("<div class='header'>");
        out.println("<h1>QuizBee</h1>");
        out.println("<div class='rollno'>" + ROLL_NO + "</div>");
        out.println("</div>");

        out.println("<div class='container'>");

        out.println("<div class='score-section'>");
        out.println("<h2>Result for: " + studentName + "</h2>");
        out.println("<div class='score-number'>" + score + " / 10</div>");
        out.println("<div class='score-sub'>Score: " + percent + "%</div>");
        out.println("</div>");

        out.println("<div class='info-row'>");
        out.println("<div class='info-box'><div class='info-val'>" + score + "</div><div class='info-key'>Correct</div></div>");
        out.println("<div class='info-box'><div class='info-val'>" + (10 - score) + "</div><div class='info-key'>Wrong</div></div>");
        out.println("<div class='info-box'><div class='info-val'>" + percent + "%</div><div class='info-key'>Score</div></div>");
        out.println("</div>");

        out.println("<table>");
        out.println("<tr><th>No</th><th>Question</th><th>Your Answer</th><th>Correct Answer</th><th>Result</th></tr>");

        for (int i = 0; i < 10; i++) {
            boolean correct = ANSWERS[i].equals(userAnswers[i]);
            String rowClass = correct ? "correct" : "wrong";
            String result = correct ? "Correct" : "Wrong";
            out.println("<tr class='" + rowClass + "'>");
            out.println("<td>" + (i + 1) + "</td>");
            out.println("<td>" + QUESTIONS[i] + "</td>");
            out.println("<td>" + userAnswers[i] + "</td>");
            out.println("<td>" + ANSWERS[i] + "</td>");
            out.println("<td>" + result + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("<a class='back' href='javascript:history.back()'>Try Again</a>");
        out.println("</div>");
        out.println("<footer>Copyright 24071A05G5</footer>");
        out.println("</body></html>");
    }
}