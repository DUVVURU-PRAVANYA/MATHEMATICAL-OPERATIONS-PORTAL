import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.util.ArrayList;
import java.util.List;

public class n extends HttpServlet {

    private String message;

    public void init() throws ServletException {
        // Initialization (optional)
        message = "Number Operations Servlet is ready!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response content type
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Get the number parameter
        String numStr = request.getParameter("number");
        if (numStr == null) {
            outputStyledResults(out, 12, new String[]{"factorial", "palindrome", "fibonacci", "prime", "cuberoot"});
            return;
        }

        int number;
        try {
            number = Integer.parseInt(numStr);
        } catch (NumberFormatException e) {
            outputErrorPage(out, "Invalid number format.", 
                "Please enter a valid integer number.");
            return;
        }

        // Get selected operations
        String[] operations = request.getParameterValues("operations");
        if (operations == null || operations.length == 0) {
            outputErrorPage(out, "No operation selected.", 
                "Please select at least one mathematical operation to perform.");
            return;
        }

        // Output styled HTML
        outputStyledResults(out, number, operations);
    }

    private void outputErrorPage(PrintWriter out, String title, String message) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Mathematical Operations - Error</title>");
        out.println("<link href='https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&family=JetBrains+Mono:wght@400;500;600&display=swap' rel='stylesheet'>");
        out.println(getCommonCSS());
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='math-symbols'></div>");
        out.println("<div class='container error-container'>");
        out.println("<div class='error-icon'>⚠️</div>");
        out.println("<h1 class='error-title'>" + title + "</h1>");
        out.println("<p class='error-message'>" + message + "</p>");
        out.println("<div class='navigation-buttons'>");
        out.println("<a href='http://localhost:8080/WT_4034/index.html' class='back-btn'>");
        out.println("<span>🔙 Go Back to Calculator</span>");
        out.println("</a>");
        out.println("</div>");
        out.println("</div>");
        out.println(getFloatingSymbolsScript());
        out.println("</body>");
        out.println("</html>");
    }

    private void outputStyledResults(PrintWriter out, int number, String[] operations) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Mathematical Results for " + number + "</title>");
        out.println("<link href='https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&family=JetBrains+Mono:wght@400;500;600&display=swap' rel='stylesheet'>");
        out.println(getCommonCSS());
        out.println(getResultsCSS());
        out.println("</head>");
        out.println("<body>");
        
        // Floating math symbols background
        out.println("<div class='math-symbols'></div>");
        
        // Main container
        out.println("<div class='container results-container'>");
        
        // Header section
        out.println("<header class='header'>");
        out.println("<h1>🧮 Mathematical Results</h1>");
        out.println("<div class='number-display'>");
        out.println("<span class='number-label'>Input Number:</span>");
        out.println("<span class='number-value'>" + number + "</span>");
        out.println("</div>");
        out.println("</header>");

        // Results grid
        out.println("<div class='results-grid'>");

        for (String op : operations) {
            out.println("<div class='result-card' data-operation='" + op + "'>");
            
            switch (op) {
                case "factorial":
                    long factResult = factorial(number);
                    out.println("<div class='result-header'>");
                    out.println("<div class='operation-icon'>🎯</div>");
                    out.println("<h3 class='operation-title'>Factorial</h3>");
                    out.println("<div class='math-notation'>n!</div>");
                    out.println("</div>");
                    out.println("<div class='result-content'>");
                    out.println("<div class='calculation-display'>" + number + "! = " + factResult + "</div>");
                    out.println("<div class='result-description'>The product of all positive integers less than or equal to " + number + "</div>");
                    out.println("</div>");
                    break;
                    
                case "palindrome":
                    boolean isPalindrom = isPalindrome(number);
                    out.println("<div class='result-header'>");
                    out.println("<div class='operation-icon'>" + (isPalindrom ? "✅" : "❌") + "</div>");
                    out.println("<h3 class='operation-title'>Palindrome Check</h3>");
                    out.println("<div class='math-notation'>n ≟ reverse(n)</div>");
                    out.println("</div>");
                    out.println("<div class='result-content'>");
                    out.println("<div class='calculation-display status-" + (isPalindrom ? "yes" : "no") + "'>");
                    out.println(isPalindrom ? "Yes, it's a palindrome!" : "No, not a palindrome");
                    out.println("</div>");
                    out.println("<div class='result-description'>" + number + (isPalindrom ? " reads the same forwards and backwards" : " does not read the same forwards and backwards") + "</div>");
                    out.println("</div>");
                    break;
                    
                case "fibonacci":
                    List<Integer> fibSeries = fibonacciSeries(number);
                    out.println("<div class='result-header'>");
                    out.println("<div class='operation-icon'>🌀</div>");
                    out.println("<h3 class='operation-title'>Fibonacci Series</h3>");
                    out.println("<div class='math-notation'>F(n)</div>");
                    out.println("</div>");
                    out.println("<div class='result-content'>");
                    out.println("<div class='calculation-display fibonacci-series'>");
                    for (int i = 0; i < fibSeries.size(); i++) {
                        if (i > 0) out.print(", ");
                        out.print("<span class='fib-number'>" + fibSeries.get(i) + "</span>");
                    }
                    out.println("</div>");
                    out.println("<div class='result-description'>The first " + number + " numbers in the Fibonacci sequence</div>");
                    out.println("</div>");
                    break;
                    
                case "prime":
                    boolean isPrim = isPrime(number);
                    out.println("<div class='result-header'>");
                    out.println("<div class='operation-icon'>" + (isPrim ? "⭐" : "🔢") + "</div>");
                    out.println("<h3 class='operation-title'>Prime Number Check</h3>");
                    out.println("<div class='math-notation'>∀p ∈ ℙ</div>");
                    out.println("</div>");
                    out.println("<div class='result-content'>");
                    out.println("<div class='calculation-display status-" + (isPrim ? "yes" : "no") + "'>");
                    out.println(isPrim ? "Yes, it's prime!" : "No, not prime");
                    out.println("</div>");
                    out.println("<div class='result-description'>" + number + (isPrim ? " is only divisible by 1 and itself" : " has divisors other than 1 and itself") + "</div>");
                    out.println("</div>");
                    break;
                    
                case "cuberoot":
                    double cubeRt = Math.cbrt(number);
                    out.println("<div class='result-header'>");
                    out.println("<div class='operation-icon'>📦</div>");
                    out.println("<h3 class='operation-title'>Cube Root</h3>");
                    out.println("<div class='math-notation'>∛n</div>");
                    out.println("</div>");
                    out.println("<div class='result-content'>");
                    out.println("<div class='calculation-display'>∛" + number + " = " + String.format("%.6f", cubeRt) + "</div>");
                    out.println("<div class='result-description'>The cube root of " + number + "</div>");
                    out.println("</div>");
                    break;
                    
                default:
                    out.println("<div class='result-header'>");
                    out.println("<div class='operation-icon'>❓</div>");
                    out.println("<h3 class='operation-title'>Unknown Operation</h3>");
                    out.println("</div>");
                    out.println("<div class='result-content'>");
                    out.println("<div class='calculation-display'>Unknown operation: " + op + "</div>");
                    out.println("</div>");
            }
            
            out.println("</div>"); // Close result-card
        }

        out.println("</div>"); // Close results-grid

        // Navigation buttons
        out.println("<div class='navigation-buttons'>");
        out.println("<a href='http://localhost:8080/WT_4034/index.html' class='back-btn'>");
        out.println("<span>🔙 Calculate Another Number</span>");
        out.println("</a>");
        out.println("<button onclick='window.print()' class='print-btn'>");
        out.println("<span>🖨️ Print Results</span>");
        out.println("</button>");
        out.println("</div>");

        out.println("</div>"); // Close container
        
        // Add JavaScript for animations
        out.println(getFloatingSymbolsScript());
        out.println(getResultsScript());
        
        out.println("</body>");
        out.println("</html>");
    }

    private String getCommonCSS() {
        return "<style>" +
            "* { margin: 0; padding: 0; box-sizing: border-box; }" +
            "body { font-family: 'Inter', sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 25%, #f093fb 50%, #4facfe 75%, #00f2fe 100%); background-size: 400% 400%; animation: gradientShift 15s ease infinite; min-height: 100vh; display: flex; align-items: center; justify-content: center; padding: 20px; position: relative; overflow-x: hidden; }" +
            "@keyframes gradientShift { 0% { background-position: 0% 50%; } 50% { background-position: 100% 50%; } 100% { background-position: 0% 50%; } }" +
            ".math-symbols { position: fixed; top: 0; left: 0; width: 100%; height: 100%; pointer-events: none; z-index: 1; overflow: hidden; }" +
            ".symbol { position: absolute; font-size: 2rem; color: rgba(255, 255, 255, 0.1); font-family: 'JetBrains Mono', monospace; animation: float 20s linear infinite; }" +
            "@keyframes float { 0% { transform: translateY(100vh) rotate(0deg); opacity: 0; } 10% { opacity: 1; } 90% { opacity: 1; } 100% { transform: translateY(-100px) rotate(360deg); opacity: 0; } }" +
            ".container { background: rgba(255, 255, 255, 0.15); backdrop-filter: blur(20px); border: 2px solid rgba(255, 255, 255, 0.2); border-radius: 25px; padding: 40px; max-width: 1000px; width: 100%; box-shadow: 0 25px 50px rgba(0, 0, 0, 0.2), inset 0 1px 0 rgba(255, 255, 255, 0.3); position: relative; z-index: 10; animation: containerEnter 1s ease-out; }" +
            "@keyframes containerEnter { 0% { opacity: 0; transform: scale(0.9) translateY(30px); } 100% { opacity: 1; transform: scale(1) translateY(0); } }" +
            ".header { text-align: center; margin-bottom: 40px; }" +
            "h1 { font-size: 3rem; font-weight: 700; color: white; text-shadow: 0 4px 20px rgba(0, 0, 0, 0.3); margin-bottom: 20px; animation: titleGlow 3s ease-in-out infinite alternate; }" +
            "@keyframes titleGlow { 0% { text-shadow: 0 4px 20px rgba(0, 0, 0, 0.3); } 100% { text-shadow: 0 4px 30px rgba(255, 255, 255, 0.5); } }" +
            ".navigation-buttons { display: flex; justify-content: center; gap: 20px; margin-top: 30px; flex-wrap: wrap; }" +
            ".back-btn, .print-btn { display: inline-block; background: linear-gradient(135deg, #667eea, #764ba2); color: white; padding: 15px 30px; text-decoration: none; border-radius: 50px; font-weight: 600; font-size: 1rem; transition: all 0.3s ease; box-shadow: 0 8px 25px rgba(102, 126, 234, 0.4); position: relative; overflow: hidden; border: none; cursor: pointer; font-family: 'Inter', sans-serif; }" +
            ".back-btn:hover, .print-btn:hover { transform: translateY(-3px); box-shadow: 0 12px 35px rgba(102, 126, 234, 0.6); }" +
            ".back-btn span, .print-btn span { position: relative; z-index: 1; }" +
            ".error-container { text-align: center; max-width: 600px; }" +
            ".error-icon { font-size: 4rem; margin-bottom: 20px; }" +
            ".error-title { color: #ff6b6b; margin-bottom: 20px; }" +
            ".error-message { color: white; font-size: 1.2rem; margin-bottom: 30px; opacity: 0.9; }" +
            "@media (max-width: 768px) { .container { padding: 30px 25px; margin: 15px; } h1 { font-size: 2.3rem; } .navigation-buttons { flex-direction: column; align-items: center; } }" +
            "</style>";
    }

    private String getResultsCSS() {
        return "<style>" +
            ".results-container { max-width: 1200px; }" +
            ".number-display { background: rgba(255, 255, 255, 0.2); border: 2px solid rgba(255, 255, 255, 0.3); border-radius: 15px; padding: 20px; margin-top: 20px; }" +
            ".number-label { color: rgba(255, 255, 255, 0.8); font-size: 1.2rem; margin-right: 15px; }" +
            ".number-value { color: white; font-size: 2rem; font-weight: 700; font-family: 'JetBrains Mono', monospace; text-shadow: 0 2px 10px rgba(0, 0, 0, 0.3); }" +
            ".results-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(400px, 1fr)); gap: 25px; margin-bottom: 30px; }" +
            ".result-card { background: rgba(255, 255, 255, 0.15); backdrop-filter: blur(15px); border: 2px solid rgba(255, 255, 255, 0.2); border-radius: 20px; padding: 25px; transition: all 0.4s ease; position: relative; overflow: hidden; animation: cardEnter 0.8s ease-out; }" +
            "@keyframes cardEnter { 0% { opacity: 0; transform: translateY(30px) scale(0.95); } 100% { opacity: 1; transform: translateY(0) scale(1); } }" +
            ".result-card:hover { transform: translateY(-5px) scale(1.02); box-shadow: 0 15px 40px rgba(0, 0, 0, 0.3); border-color: rgba(255, 255, 255, 0.4); }" +
            ".result-header { display: flex; align-items: center; margin-bottom: 20px; gap: 15px; }" +
            ".operation-icon { font-size: 2.5rem; }" +
            ".operation-title { color: white; font-size: 1.4rem; font-weight: 600; flex-grow: 1; }" +
            ".math-notation { background: rgba(255, 255, 255, 0.2); color: rgba(255, 255, 255, 0.9); padding: 8px 15px; border-radius: 10px; font-family: 'JetBrains Mono', monospace; font-size: 1rem; font-weight: 600; border: 1px solid rgba(255, 255, 255, 0.3); }" +
            ".result-content { }" +
            ".calculation-display { background: rgba(255, 255, 255, 0.25); border: 2px solid rgba(255, 255, 255, 0.3); border-radius: 15px; padding: 20px; margin-bottom: 15px; font-family: 'JetBrains Mono', monospace; font-size: 1.3rem; font-weight: 600; color: white; text-align: center; word-wrap: break-word; }" +
            ".status-yes { background: linear-gradient(135deg, rgba(46, 213, 115, 0.3), rgba(0, 206, 201, 0.3)); border-color: rgba(46, 213, 115, 0.6); color: #2ed573; }" +
            ".status-no { background: linear-gradient(135deg, rgba(255, 107, 107, 0.3), rgba(238, 90, 36, 0.3)); border-color: rgba(255, 107, 107, 0.6); color: #ff6b6b; }" +
            ".fibonacci-series { display: flex; flex-wrap: wrap; justify-content: center; gap: 8px; }" +
            ".fib-number { background: rgba(79, 172, 254, 0.3); border: 1px solid rgba(79, 172, 254, 0.5); border-radius: 8px; padding: 6px 12px; color: #4facfe; font-weight: 700; }" +
            ".result-description { color: rgba(255, 255, 255, 0.8); font-size: 1rem; text-align: center; line-height: 1.4; }" +
            "@media (max-width: 768px) { .results-grid { grid-template-columns: 1fr; } .result-card { padding: 20px; } .calculation-display { font-size: 1.1rem; } .fibonacci-series { gap: 5px; } .fib-number { padding: 4px 8px; font-size: 0.9rem; } }" +
            "</style>";
    }

    private String getFloatingSymbolsScript() {
        return "<script>" +
            "function createMathSymbols() {" +
            "const symbols = ['π', 'Σ', '∞', '∫', '∂', '∆', '√', '∛', '∑', '∏', 'α', 'β', 'γ', 'θ', 'λ', '≠', '≤', '≥', '∈', '⊂', '∪', '∩'];" +
            "const container = document.querySelector('.math-symbols');" +
            "function addSymbol() {" +
            "const symbol = document.createElement('div');" +
            "symbol.className = 'symbol';" +
            "symbol.textContent = symbols[Math.floor(Math.random() * symbols.length)];" +
            "symbol.style.left = Math.random() * 100 + '%';" +
            "symbol.style.animationDuration = (Math.random() * 10 + 15) + 's';" +
            "symbol.style.animationDelay = Math.random() * 2 + 's';" +
            "symbol.style.fontSize = (Math.random() * 1 + 1.5) + 'rem';" +
            "container.appendChild(symbol);" +
            "setTimeout(() => { if (symbol.parentNode) symbol.parentNode.removeChild(symbol); }, 25000);" +
            "}" +
            "for (let i = 0; i < 8; i++) setTimeout(addSymbol, i * 300);" +
            "setInterval(addSymbol, 2000);" +
            "}" +
            "document.addEventListener('DOMContentLoaded', createMathSymbols);" +
            "</script>";
    }

    private String getResultsScript() {
        return "<script>" +
            "document.addEventListener('DOMContentLoaded', function() {" +
            "const cards = document.querySelectorAll('.result-card');" +
            "cards.forEach((card, index) => {" +
            "card.style.animationDelay = (index * 0.2) + 's';" +
            "});" +
            "});" +
            "</script>";
    }

    public void destroy() {
        // Cleanup if needed
    }

    // Utility methods (unchanged)
    private long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    private boolean isPalindrome(int n) {
        String s = String.valueOf(n);
        return new StringBuilder(s).reverse().toString().equals(s);
    }

    private List<Integer> fibonacciSeries(int n) {
        List<Integer> series = new ArrayList<>();
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            series.add(a);
            int next = a + b;
            a = b;
            b = next;
        }
        return series;
    }

    private boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}