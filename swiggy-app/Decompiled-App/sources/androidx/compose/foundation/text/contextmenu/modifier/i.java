package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.runtime.w2;
import androidx.compose.ui.layout.c0;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements androidx.compose.foundation.text.contextmenu.provider.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4664a;
    public final /* synthetic */ j b;

    public i(j jVar, long j2) {
        this.b = jVar;
        this.f4664a = j2;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.e
    public final androidx.compose.ui.geometry.c D0(c0 c0Var) {
        return u.a(J0(c0Var), 0L);
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.e
    public final androidx.compose.foundation.text.contextmenu.data.c G() {
        return m.a(this.b);
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.e
    public final long J0(c0 c0Var) {
        c0 c0Var2 = (c0) ((w2) this.b.r).getValue();
        if (c0Var2 != null) {
            return c0Var.d(c0Var2, this.f4664a);
        }
        androidx.compose.foundation.internal.a.d("Tried to open context menu before the anchor was placed.");
        androidx.work.impl.model.p.e();
        return 0L;
    }
}
