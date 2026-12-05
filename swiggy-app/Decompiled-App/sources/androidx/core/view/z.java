package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f10015a;
    public ViewTreeObserver b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f10016c;

    public z(View view, Runnable runnable) {
        this.f10015a = view;
        this.b = view.getViewTreeObserver();
        this.f10016c = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view == null) {
            com.google.gson.internal.c.s("view == null");
            return;
        }
        z zVar = new z(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(zVar);
        view.addOnAttachStateChangeListener(zVar);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (this.b.isAlive()) {
            this.b.removeOnPreDrawListener(this);
        } else {
            this.f10015a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f10015a.removeOnAttachStateChangeListener(this);
        this.f10016c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (this.b.isAlive()) {
            this.b.removeOnPreDrawListener(this);
        } else {
            this.f10015a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f10015a.removeOnAttachStateChangeListener(this);
    }
}
