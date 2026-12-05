package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class f1 implements ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f8038a;

    public f1(g1 g1Var) {
        this.f8038a = g1Var;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f8038a.d(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        g1 g1Var = this.f8038a;
        g1Var.f8045f.f8184a.clear();
        androidx.compose.ui.res.d dVar = g1Var.f8046g;
        synchronized (dVar) {
            dVar.f8185a.c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        g1 g1Var = this.f8038a;
        g1Var.f8045f.f8184a.clear();
        androidx.compose.ui.res.d dVar = g1Var.f8046g;
        synchronized (dVar) {
            dVar.f8185a.c();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        ((androidx.compose.runtime.w2) this.f8038a.s.f8151c).setValue(Boolean.valueOf(z));
    }
}
