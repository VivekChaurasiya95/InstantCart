package in.swiggy.android.instamart_tooltip_kit;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f54347a;
    public final in.swiggy.android.mxn.feature.instamart.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f54348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f54349d = new int[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f54350e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewTreeObserver f54351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f54352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f54353h;

    public f1(View view, Rect rect, in.swiggy.android.mxn.feature.instamart.a aVar) {
        this.f54347a = view;
        this.b = aVar;
        this.f54348c = new Rect(rect);
    }

    public final boolean a() {
        View view = this.f54347a;
        if (view.isAttachedToWindow() && view.getVisibility() == 0 && view.isShown()) {
            int[] iArr = this.f54349d;
            view.getLocationOnScreen(iArr);
            int i2 = iArr[0];
            Rect rect = this.f54348c;
            if (i2 == rect.left && iArr[1] == rect.top && view.getWidth() == rect.width() && view.getHeight() == rect.height()) {
                Rect rect2 = this.f54350e;
                if (view.getGlobalVisibleRect(rect2) && rect2.width() >= view.getWidth() && rect2.height() >= view.getHeight()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b() {
        if (this.f54352g) {
            return !this.f54353h;
        }
        if (!a()) {
            return false;
        }
        this.f54352g = true;
        View view = this.f54347a;
        view.addOnAttachStateChangeListener(this);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        this.f54351f = viewTreeObserver;
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(this);
            return true;
        }
        c();
        return false;
    }

    public final void c() {
        ViewTreeObserver viewTreeObserver = this.f54351f;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
        }
        this.f54347a.removeOnAttachStateChangeListener(this);
        this.f54351f = null;
        this.f54352g = false;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (this.f54352g && !a() && !this.f54353h) {
            this.f54353h = true;
            c();
            this.b.invoke();
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        if (this.f54353h) {
            return;
        }
        this.f54353h = true;
        c();
        this.b.invoke();
    }
}
