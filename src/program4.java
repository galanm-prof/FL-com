import java.util.*;

public class program4 {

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
    env.put("z", new Num(0));
    env.put("a", new Num(0));
    env.put("b", new Num(0));
    env.put("a", new Sub(new Var("x"), new Num(1)));
    { Set<String> visiting = new HashSet<>();
      visiting.add("a");
      Integer value = env.get("a").eval(env, visiting);
      System.out.println("a ---> " + value);
    }
    env.put("x", new Add(new Var("y"), new Num(1)));
    { Set<String> visiting = new HashSet<>();
      visiting.add("x");
      Integer value = env.get("x").eval(env, visiting);
      System.out.println("x ---> " + value);
    }
    env.put("y", new Add(new Var("b"), new Var("z")));
    { Set<String> visiting = new HashSet<>();
      visiting.add("y");
      Integer value = env.get("y").eval(env, visiting);
      System.out.println("y ---> " + value);
    }
    env.put("z", new Add(new Var("x"), new Num(2)));
    env.put("b", new Num(1));
    { Set<String> visiting = new HashSet<>();
      visiting.add("a");
      Integer value = env.get("a").eval(env, visiting);
      System.out.println("a ---> " + value);
    }
    { Set<String> visiting = new HashSet<>();
      visiting.add("b");
      Integer value = env.get("b").eval(env, visiting);
      System.out.println("b ---> " + value);
    }
    { Set<String> visiting = new HashSet<>();
      visiting.add("x");
      Integer value = env.get("x").eval(env, visiting);
      System.out.println("x ---> " + value);
    }
    { Set<String> visiting = new HashSet<>();
      visiting.add("y");
      Integer value = env.get("y").eval(env, visiting);
      System.out.println("y ---> " + value);
    }
    { Set<String> visiting = new HashSet<>();
      visiting.add("z");
      Integer value = env.get("z").eval(env, visiting);
      System.out.println("z ---> " + value);
    }
  }
}
