package androidx.compose.ui.graphics.colorspace;

import androidx.collection.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f7048a;

    static {
        o oVar = c.f7033e;
        int i2 = oVar.f7029c;
        d dVar = new d(oVar, oVar, 1);
        int i3 = oVar.f7029c;
        k kVar = c.x;
        int i4 = (kVar.f7029c << 6) | i3;
        f fVar = new f(oVar, kVar, 0);
        int i5 = (i3 << 6) | kVar.f7029c;
        f fVar2 = new f(kVar, oVar, 0);
        b0 b0Var = androidx.collection.q.f2187a;
        b0 b0Var2 = new b0();
        b0Var2.i(i2 | (i2 << 6), dVar);
        b0Var2.i(i4, fVar);
        b0Var2.i(i5, fVar2);
        f7048a = b0Var2;
    }
}
