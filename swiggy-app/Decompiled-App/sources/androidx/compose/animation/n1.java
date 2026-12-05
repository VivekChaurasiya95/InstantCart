package androidx.compose.animation;

import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2814a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Serializable f2819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2820h;

    public n1(x0 x0Var) {
        this.f2815c = x0Var;
        this.f2816d = androidx.compose.runtime.t.p(n0.f2813a);
        this.f2817e = androidx.compose.runtime.j.p(0);
        this.f2819g = StateChangeRequest.NoRequest;
        this.f2818f = androidx.compose.runtime.j.p(0);
    }

    public l1 a() {
        return (l1) ((w2) ((androidx.compose.runtime.h1) this.f2816d)).getValue();
    }

    public void b() {
        Object obj;
        List listC = ((x0) this.f2815c).c();
        int size = listC.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = listC.get(i2);
            if (((y0) obj).d().b()) {
                break;
            } else {
                i2++;
            }
        }
        y0 y0Var = (y0) obj;
        if (y0Var == null && ((u0) this.f2820h) == null) {
            return;
        }
        if (Intrinsics.e(y0Var != null ? y0Var.f2883l : null, (u0) this.f2820h)) {
            return;
        }
        ((s2) ((androidx.compose.runtime.g1) this.f2818f)).j(this.b + 1);
    }

    public void c() {
        Object obj;
        Object obj2;
        androidx.compose.runtime.g1 g1Var = (androidx.compose.runtime.g1) this.f2818f;
        x0 x0Var = (x0) this.f2815c;
        androidx.compose.runtime.g1 g1Var2 = (androidx.compose.runtime.g1) this.f2817e;
        int i2 = 0;
        if (((s2) g1Var2).i() != this.f2814a) {
            this.f2814a = ((s2) g1Var2).i();
            int i3 = m1.f2809a[((StateChangeRequest) this.f2819g).ordinal()];
            l1 l1VarA = n0.f2813a;
            if (i3 != 1) {
                if (i3 == 2) {
                    l1VarA = a();
                } else if (i3 == 3) {
                    l1VarA = a().g((u0) this.f2820h);
                } else {
                    if (i3 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    List listC = x0Var.c();
                    int size = listC.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            l1VarA = a().h();
                            break;
                        } else if (Intrinsics.e(((y0) listC.get(i4)).f2883l, (u0) this.f2820h)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            ((w2) ((androidx.compose.runtime.h1) this.f2816d)).setValue(l1VarA);
            this.f2819g = StateChangeRequest.NoRequest;
        }
        if (((s2) g1Var).i() != this.b) {
            u0 u0Var = null;
            if (x0Var.b.c()) {
                List listC2 = x0Var.c();
                int size2 = listC2.size();
                while (true) {
                    if (i2 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = listC2.get(i2);
                    if (((y0) obj2).d().b()) {
                        break;
                    } else {
                        i2++;
                    }
                }
                y0 y0Var = (y0) obj2;
                if (y0Var != null) {
                    u0Var = y0Var.f2883l;
                }
            } else {
                List listB = x0Var.b();
                int size3 = listB.size();
                while (true) {
                    if (i2 >= size3) {
                        obj = null;
                        break;
                    }
                    obj = listB.get(i2);
                    if (((y0) obj).d().b()) {
                        break;
                    } else {
                        i2++;
                    }
                }
                y0 y0Var2 = (y0) obj;
                if (y0Var2 != null) {
                    u0Var = y0Var2.f2883l;
                }
            }
            if (!Intrinsics.e(u0Var, (u0) this.f2820h)) {
                this.f2820h = u0Var;
            }
            this.b = ((s2) g1Var).i();
        }
    }

    public n1(org.bouncycastle.pqc.crypto.xmss.q qVar) {
        this.f2814a = 0;
        this.b = -1;
        this.f2816d = null;
        this.f2817e = null;
        this.f2818f = null;
        this.f2819g = null;
        this.f2820h = null;
        this.f2815c = qVar;
    }
}
