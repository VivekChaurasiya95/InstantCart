package androidx.core.view;

/* JADX INFO: loaded from: classes.dex */
public abstract class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k2 f10014a;
    public androidx.core.graphics.c[] b;

    public y1() {
        this(new k2((k2) null));
    }

    public final void a() {
        androidx.core.graphics.c[] cVarArr = this.b;
        if (cVarArr != null) {
            androidx.core.graphics.c cVarG = cVarArr[0];
            androidx.core.graphics.c cVarG2 = cVarArr[1];
            k2 k2Var = this.f10014a;
            if (cVarG2 == null) {
                cVarG2 = k2Var.f9964a.g(2);
            }
            if (cVarG == null) {
                cVarG = k2Var.f9964a.g(1);
            }
            g(androidx.core.graphics.c.a(cVarG, cVarG2));
            androidx.core.graphics.c cVar = this.b[com.facebook.appevents.j.A(16)];
            if (cVar != null) {
                f(cVar);
            }
            androidx.core.graphics.c cVar2 = this.b[com.facebook.appevents.j.A(32)];
            if (cVar2 != null) {
                d(cVar2);
            }
            androidx.core.graphics.c cVar3 = this.b[com.facebook.appevents.j.A(64)];
            if (cVar3 != null) {
                h(cVar3);
            }
        }
    }

    public abstract k2 b();

    public void c(int i2, androidx.core.graphics.c cVar) {
        if (this.b == null) {
            this.b = new androidx.core.graphics.c[10];
        }
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                this.b[com.facebook.appevents.j.A(i3)] = cVar;
            }
        }
    }

    public void d(androidx.core.graphics.c cVar) {
    }

    public abstract void e(androidx.core.graphics.c cVar);

    public void f(androidx.core.graphics.c cVar) {
    }

    public abstract void g(androidx.core.graphics.c cVar);

    public void h(androidx.core.graphics.c cVar) {
    }

    public y1(k2 k2Var) {
        this.f10014a = k2Var;
    }
}
