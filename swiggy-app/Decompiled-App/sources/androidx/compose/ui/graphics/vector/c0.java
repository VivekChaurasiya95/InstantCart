package androidx.compose.ui.graphics.vector;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends androidx.compose.runtime.a {
    public c0(b0 b0Var) {
        super(b0Var);
    }

    public static c r(b0 b0Var) {
        if (b0Var instanceof c) {
            return (c) b0Var;
        }
        defpackage.e.f("Cannot only insert VNode into Group");
        return null;
    }

    @Override // androidx.compose.runtime.b
    public final void a(int i2, int i3, int i4) {
        c cVarR = r((b0) this.b);
        ArrayList arrayList = cVarR.f7260c;
        int i5 = 0;
        if (i2 > i3) {
            while (i5 < i4) {
                b0 b0Var = (b0) arrayList.get(i2);
                arrayList.remove(i2);
                arrayList.add(i3, b0Var);
                i3++;
                i5++;
            }
        } else {
            while (i5 < i4) {
                b0 b0Var2 = (b0) arrayList.get(i2);
                arrayList.remove(i2);
                arrayList.add(i3 - 1, b0Var2);
                i5++;
            }
        }
        cVarR.c();
    }

    @Override // androidx.compose.runtime.b
    public final void b(int i2, int i3) {
        r((b0) this.b).h(i2, i3);
    }

    @Override // androidx.compose.runtime.b
    public final /* bridge */ /* synthetic */ void d(int i2, Object obj) {
    }

    @Override // androidx.compose.runtime.b
    public final void h(int i2, Object obj) {
        r((b0) this.b).e(i2, (b0) obj);
    }

    @Override // androidx.compose.runtime.a
    public final void o() {
        c cVarR = r((b0) this.f6272a);
        cVarR.h(0, cVarR.f7260c.size());
    }
}
