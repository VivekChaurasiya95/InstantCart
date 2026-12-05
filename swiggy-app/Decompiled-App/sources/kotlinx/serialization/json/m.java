package kotlinx.serialization.json;

import androidx.compose.ui.node.w1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f88698a;

    static {
        com.facebook.appevents.j.V(kotlin.jvm.internal.t.f87459a);
        f88698a = m1.a("kotlinx.serialization.json.JsonUnquotedLiteral", z1.f88597a);
    }

    public static final d0 a(Boolean bool) {
        return bool == null ? w.INSTANCE : new t(bool, false, null);
    }

    public static final d0 b(Number number) {
        return number == null ? w.INSTANCE : new t(number, false, null);
    }

    public static final d0 c(String str) {
        return str == null ? w.INSTANCE : new t(str, true, null);
    }

    public static final void d(String str, l lVar) {
        throw new IllegalArgumentException("Element " + kotlin.jvm.internal.q.a(lVar.getClass()) + " is not a " + str);
    }

    public static final boolean e(d0 d0Var) {
        Boolean boolB = kotlinx.serialization.json.internal.a0.b(d0Var.a());
        if (boolB != null) {
            return boolB.booleanValue();
        }
        throw new IllegalStateException(d0Var + " does not represent a Boolean");
    }

    public static final String f(d0 d0Var) {
        d0Var.getClass();
        if (d0Var instanceof w) {
            return null;
        }
        return d0Var.a();
    }

    public static final int g(d0 d0Var) {
        try {
            long jM = m(d0Var);
            if (-2147483648L <= jM && jM <= 2147483647L) {
                return (int) jM;
            }
            throw new NumberFormatException(d0Var.a() + " is not an Int");
        } catch (JsonDecodingException e2) {
            throw new NumberFormatException(e2.f88601a);
        }
    }

    public static final Integer h(d0 d0Var) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(m(d0Var));
        } catch (JsonDecodingException unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    public static final d i(l lVar) {
        lVar.getClass();
        d dVar = lVar instanceof d ? (d) lVar : null;
        if (dVar != null) {
            return dVar;
        }
        d("JsonArray", lVar);
        throw null;
    }

    public static final z j(l lVar) {
        lVar.getClass();
        z zVar = lVar instanceof z ? (z) lVar : null;
        if (zVar != null) {
            return zVar;
        }
        d("JsonObject", lVar);
        throw null;
    }

    public static final d0 k(l lVar) {
        lVar.getClass();
        d0 d0Var = lVar instanceof d0 ? (d0) lVar : null;
        if (d0Var != null) {
            return d0Var;
        }
        d("JsonPrimitive", lVar);
        throw null;
    }

    public static final long l(d0 d0Var) {
        try {
            return m(d0Var);
        } catch (JsonDecodingException e2) {
            throw new NumberFormatException(e2.f88601a);
        }
    }

    public static final long m(d0 d0Var) {
        d0Var.getClass();
        w1 w1VarE = com.bumptech.glide.e.e(b.f88604d, d0Var.a());
        String str = (String) w1VarE.f7908g;
        long jI = w1VarE.i();
        if (w1VarE.f() == 10) {
            return jI;
        }
        int i2 = w1VarE.b;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        w1.q(w1VarE, defpackage.w.D("Expected input to contain a single valid number, but got '", (i2 == str.length() || i3 < 0) ? "EOF" : String.valueOf(str.charAt(i3)), "' after it"), i3, null, 4);
        throw null;
    }
}
