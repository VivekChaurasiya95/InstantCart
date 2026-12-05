package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3939a;
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f3940c;

    public a1(c1 c1Var, int i2) {
        this.f3940c = c1Var;
        this.f3939a = i2;
    }

    public final void a(int i2) {
        c1 c1Var = this.f3940c;
        r1 r1Var = c1Var.f3950c;
        if (r1Var == null) {
            return;
        }
        this.b.add(new q1(r1Var, i2, c1Var.b, null));
    }
}
