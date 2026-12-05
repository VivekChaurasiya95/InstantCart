package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 extends androidx.compose.ui.p implements androidx.compose.ui.node.x0 {
    public Function1 o;
    public long p;

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return true;
    }

    @Override // androidx.compose.ui.node.x0
    public final void a(long j2) {
        if (androidx.compose.ui.unit.m.b(this.p, j2)) {
            return;
        }
        this.o.invoke(new androidx.compose.ui.unit.m(j2));
        this.p = j2;
    }
}
