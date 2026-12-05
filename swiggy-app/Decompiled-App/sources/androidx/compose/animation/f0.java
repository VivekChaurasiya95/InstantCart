package androidx.compose.animation;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 {
    public static final f0 b = new f0(new x1((h0) null, (v1) null, (t) null, (r0) null, (LinkedHashMap) null, 127));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1 f2709a;

    public f0(x1 x1Var) {
        this.f2709a = x1Var;
    }

    public final f0 a(f0 f0Var) {
        x1 x1Var = f0Var.f2709a;
        h0 h0Var = x1Var.f2863a;
        x1 x1Var2 = this.f2709a;
        if (h0Var == null) {
            h0Var = x1Var2.f2863a;
        }
        v1 v1Var = x1Var.b;
        if (v1Var == null) {
            v1Var = x1Var2.b;
        }
        t tVar = x1Var.f2864c;
        if (tVar == null) {
            tVar = x1Var2.f2864c;
        }
        r0 r0Var = x1Var.f2865d;
        if (r0Var == null) {
            r0Var = x1Var2.f2865d;
        }
        return new f0(new x1(h0Var, v1Var, tVar, r0Var, kotlin.collections.p0.k(x1Var2.f2867f, x1Var.f2867f), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f0) && ((f0) obj).f2709a.equals(this.f2709a);
    }

    public final int hashCode() {
        return this.f2709a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        x1 x1Var = this.f2709a;
        h0 h0Var = x1Var.f2863a;
        sb.append(h0Var != null ? h0Var.toString() : null);
        sb.append(",\nSlide - ");
        v1 v1Var = x1Var.b;
        sb.append(v1Var != null ? v1Var.toString() : null);
        sb.append(",\nShrink - ");
        t tVar = x1Var.f2864c;
        sb.append(tVar != null ? tVar.toString() : null);
        sb.append(",\nScale - ");
        r0 r0Var = x1Var.f2865d;
        sb.append(r0Var != null ? r0Var.toString() : null);
        return sb.toString();
    }
}
