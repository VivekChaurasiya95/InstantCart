package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class z1 extends a1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11608g;

    public z1() {
        this.f11380a = null;
        this.b = new ArrayList();
        this.f11381c = 120L;
        this.f11382d = 120L;
        this.f11383e = 250L;
        this.f11384f = 250L;
        this.f11608g = true;
    }

    public abstract void i(w1 w1Var);

    public abstract boolean j(w1 w1Var, w1 w1Var2, int i2, int i3, int i4, int i5);

    public abstract boolean k(w1 w1Var, int i2, int i3, int i4, int i5);

    public abstract void l(w1 w1Var);
}
