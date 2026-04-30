import java.util.*;

public class program7 {

  interface Expr {
    Integer eval(Map<String, Expr> env, Set<String> visiting);
  }

  static final class Num implements Expr {
    private final int value;
    Num(int value) { this.value = value; }
    public Integer eval(Map<String, Expr> env, Set<String> visiting) { return value; }
  }

  static final class Var implements Expr {
    private final String name;
    Var(String name) { this.name = name; }
    public Integer eval(Map<String, Expr> env, Set<String> visiting) {
      if (visiting.contains(name)) return null;
      Expr e = env.get(name);
      if (e == null) return null;
      visiting.add(name);
      Integer v = e.eval(env, visiting);
      visiting.remove(name);
      return v;
    }
  }

  static abstract class Bin implements Expr {
    protected final Expr left, right;
    Bin(Expr left, Expr right) { this.left = left; this.right = right; }
    protected abstract Integer op(Integer a, Integer b);
    public Integer eval(Map<String, Expr> env, Set<String> visiting) {
      Integer a = left.eval(env, visiting);
      if (a == null) return null;
      Integer b = right.eval(env, visiting);
      if (b == null) return null;
      return op(a, b);
    }
  }

  static final class Add extends Bin {
    Add(Expr left, Expr right) { super(left, right); }
    protected Integer op(Integer a, Integer b) { return a + b; }
  }

  static final class Sub extends Bin {
    Sub(Expr left, Expr right) { super(left, right); }
    protected Integer op(Integer a, Integer b) { return a - b; }
  }

  static final class Mul extends Bin {
    Mul(Expr left, Expr right) { super(left, right); }
    protected Integer op(Integer a, Integer b) { return a * b; }
  }

  static final class Neg implements Expr {
    private final Expr expr;
    Neg(Expr expr) { this.expr = expr; }
    public Integer eval(Map<String, Expr> env, Set<String> visiting) {
      Integer v = expr.eval(env, visiting);
      return v == null ? null : -v;
    }
  }

  public static void main(String[] args) {
    Map<String, Expr> env = new LinkedHashMap<>();
    env.put("x", new Num(0));
    env.put("y", new Num(0));
    env.put("r", new Num(0));
    env.put("t", new Num(0));
    env.put("z", new Num(0));
    env.put("z", new Sub(new Var("r"), new Var("t")));
    env.put("x", new Sub(new Add(new Var("y"), new Var("z")), new Num(1)));
    env.put("t", new Num(1));
    env.put("r", new Add(new Mul(new Num(2), new Var("t")), new Num(3)));
    env.put("y", new Add(new Add(new Var("z"), new Var("r")), new Var("t")));
    { Set<String> visiting = new HashSet<>();
      visiting.add("x");
      Integer value = env.get("x").eval(env, visiting);
      System.out.println("x ---> " + value);
    }
    { Set<String> visiting = new HashSet<>();
      visiting.add("z");
      Integer value = env.get("z").eval(env, visiting);
      System.out.println("z ---> " + value);
    }
    { Set<String> visiting = new HashSet<>();
      visiting.add("y");
      Integer value = env.get("y").eval(env, visiting);
      System.out.println("y ---> " + value);
    }
  }
}
