package androidx.compose.ui.focus;

import androidx.collection.l0;
import androidx.collection.q0;
import androidx.collection.x0;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f6958a;
    public final androidx.compose.ui.platform.u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f6959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f6960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6961e;

    public h(m mVar, androidx.compose.ui.platform.u uVar) {
        this.f6958a = mVar;
        this.b = uVar;
        q0 q0Var = x0.f2207a;
        this.f6959c = new q0();
        this.f6960d = new q0();
    }

    public final void a() {
        if (this.f6961e) {
            return;
        }
        FocusInvalidationManager$scheduleInvalidation$1 focusInvalidationManager$scheduleInvalidation$1 = new FocusInvalidationManager$scheduleInvalidation$1(0, this, h.class, "invalidateNodes", "invalidateNodes()V", 0);
        l0 l0Var = this.b.g2;
        if (l0Var.g(focusInvalidationManager$scheduleInvalidation$1) < 0) {
            l0Var.a(focusInvalidationManager$scheduleInvalidation$1);
        }
        this.f6961e = true;
    }
}
