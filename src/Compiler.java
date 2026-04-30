import org.antlr.v4.runtime.tree.ParseTree;
import java.util.LinkedHashSet;
import java.util.Set;

public class Compiler extends AnasintBaseVisitor<String> {

    private final LinkedHashSet<String> declared = new LinkedHashSet<>();
    private final StringBuilder body = new StringBuilder();

    @Override
    public String visitProgram(Anasint.ProgramContext ctx) {
        body.setLength(0);
        declared.clear();

        String className = ctx.IDENT().getText();

        collectDeclared(ctx.variables().idents());

        StringBuilder java = new StringBuilder();
        java.append("import java.util.*;\n\n");
        java.append("public class ").append(className).append(" {\n");

        appendRuntime(java);

        java.append("\n  public static void main(String[] args) {\n");
        java.append("    Map<String, Expr> env = new LinkedHashMap<>();\n");

        for (String v : declared) {
            java.append("    env.put(\"").append(v).append("\", new Num(0));\n");
        }

        visit(ctx.instructions());
        java.append(body);

        java.append("  }\n");
        java.append("}\n");
        return java.toString();
    }

    @Override
    public String visitInstructions(Anasint.InstructionsContext ctx) {
        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);
            if (child instanceof Anasint.DefinitionContext || child instanceof Anasint.EvaluationContext) {
                visit(child);
            }
        }
        return "";
    }

    @Override
    public String visitDefinition(Anasint.DefinitionContext ctx) {
        String id = ctx.IDENT().getText();
        ensureDeclared(id);

        body.append("    env.put(\"")
                .append(id)
                .append("\", ")
                .append(visit(ctx.expression()))
                .append(");\n");

        return "";
    }

    @Override
    public String visitEvaluation(Anasint.EvaluationContext ctx) {
        String id = ctx.IDENT().getText();
        ensureDeclared(id);

        body.append("    { Set<String> visiting = new HashSet<>();\n");
        body.append("      visiting.add(\"").append(id).append("\");\n");
        body.append("      Integer value = env.get(\"").append(id).append("\").eval(env, visiting);\n");
        body.append("      System.out.println(\"").append(id).append(" ---> \" + value);\n");
        body.append("    }\n");

        return "";
    }

    @Override
    public String visitParenExpression(Anasint.ParenExpressionContext ctx) {
        return visit(ctx.expression());
    }

    @Override
    public String visitUnaryMinusExpression(Anasint.UnaryMinusExpressionContext ctx) {
        return "new Neg(" + visit(ctx.expression()) + ")";
    }

    @Override
    public String visitTimesExpression(Anasint.TimesExpressionContext ctx) {
        return "new Mul(" + visit(ctx.expression(0)) + ", " + visit(ctx.expression(1)) + ")";
    }

    @Override
    public String visitPlusExpression(Anasint.PlusExpressionContext ctx) {
        return "new Add(" + visit(ctx.expression(0)) + ", " + visit(ctx.expression(1)) + ")";
    }

    @Override
    public String visitMinusExpression(Anasint.MinusExpressionContext ctx) {
        return "new Sub(" + visit(ctx.expression(0)) + ", " + visit(ctx.expression(1)) + ")";
    }

    @Override
    public String visitNumberExpression(Anasint.NumberExpressionContext ctx) {
        return "new Num(" + ctx.NUMBER().getText() + ")";
    }

    @Override
    public String visitVarExpression(Anasint.VarExpressionContext ctx) {
        String id = ctx.IDENT().getText();
        ensureDeclared(id);
        return "new Var(\"" + id + "\")";
    }

    private void collectDeclared(Anasint.IdentsContext ctx) {
        if (ctx == null) return;
        declared.add(ctx.IDENT().getText());
        if (ctx.idents() != null) {
            collectDeclared(ctx.idents());
        }
    }

    private void ensureDeclared(String id) {
        if (!declared.contains(id)) {
            throw new RuntimeException("Undeclared variable: " + id);
        }
    }

    private void appendRuntime(StringBuilder java) {
        java.append("\n");
        java.append("  interface Expr {\n");
        java.append("    Integer eval(Map<String, Expr> env, Set<String> visiting);\n");
        java.append("  }\n\n");

        java.append("  static final class Num implements Expr {\n");
        java.append("    private final int value;\n");
        java.append("    Num(int value) { this.value = value; }\n");
        java.append("    public Integer eval(Map<String, Expr> env, Set<String> visiting) { return value; }\n");
        java.append("  }\n\n");

        java.append("  static final class Var implements Expr {\n");
        java.append("    private final String name;\n");
        java.append("    Var(String name) { this.name = name; }\n");
        java.append("    public Integer eval(Map<String, Expr> env, Set<String> visiting) {\n");
        java.append("      if (visiting.contains(name)) return null;\n");
        java.append("      Expr e = env.get(name);\n");
        java.append("      if (e == null) return null;\n");
        java.append("      visiting.add(name);\n");
        java.append("      Integer v = e.eval(env, visiting);\n");
        java.append("      visiting.remove(name);\n");
        java.append("      return v;\n");
        java.append("    }\n");
        java.append("  }\n\n");

        java.append("  static abstract class Bin implements Expr {\n");
        java.append("    protected final Expr left, right;\n");
        java.append("    Bin(Expr left, Expr right) { this.left = left; this.right = right; }\n");
        java.append("    protected abstract Integer op(Integer a, Integer b);\n");
        java.append("    public Integer eval(Map<String, Expr> env, Set<String> visiting) {\n");
        java.append("      Integer a = left.eval(env, visiting);\n");
        java.append("      if (a == null) return null;\n");
        java.append("      Integer b = right.eval(env, visiting);\n");
        java.append("      if (b == null) return null;\n");
        java.append("      return op(a, b);\n");
        java.append("    }\n");
        java.append("  }\n\n");

        java.append("  static final class Add extends Bin {\n");
        java.append("    Add(Expr left, Expr right) { super(left, right); }\n");
        java.append("    protected Integer op(Integer a, Integer b) { return a + b; }\n");
        java.append("  }\n\n");

        java.append("  static final class Sub extends Bin {\n");
        java.append("    Sub(Expr left, Expr right) { super(left, right); }\n");
        java.append("    protected Integer op(Integer a, Integer b) { return a - b; }\n");
        java.append("  }\n\n");

        java.append("  static final class Mul extends Bin {\n");
        java.append("    Mul(Expr left, Expr right) { super(left, right); }\n");
        java.append("    protected Integer op(Integer a, Integer b) { return a * b; }\n");
        java.append("  }\n\n");

        java.append("  static final class Neg implements Expr {\n");
        java.append("    private final Expr expr;\n");
        java.append("    Neg(Expr expr) { this.expr = expr; }\n");
        java.append("    public Integer eval(Map<String, Expr> env, Set<String> visiting) {\n");
        java.append("      Integer v = expr.eval(env, visiting);\n");
        java.append("      return v == null ? null : -v;\n");
        java.append("    }\n");
        java.append("  }\n");
    }
}