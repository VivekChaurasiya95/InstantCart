package in.swiggy.android.dodineoutwidgets.bindingadapters;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f46535a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewTreeObserver f46536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f46537d;

    public b(View view, Function0 function0) {
        view.getClass();
        this.f46535a = view;
        this.b = function0;
    }

    public final void a() {
        if (this.f46537d) {
            return;
        }
        View view = this.f46535a;
        if (!view.isShown() || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            if (((long) rect.width()) * ((long) rect.height()) * 100 < ((long) view.getWidth()) * ((long) view.getHeight()) * 50) {
                return;
            }
            this.f46537d = true;
            this.b.invoke();
            b();
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public final void b() {
        ViewTreeObserver viewTreeObserver = this.f46536c;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
                viewTreeObserver.removeOnScrollChangedListener(this);
            }
        }
        this.f46536c = null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        a();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
        b();
        ViewTreeObserver viewTreeObserver = this.f46535a.getViewTreeObserver();
        ViewTreeObserver viewTreeObserver2 = null;
        if (!viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver2 = viewTreeObserver;
        }
        this.f46536c = viewTreeObserver2;
        view.post(new in.swiggy.android.commonsui.swipeslider.e(this, 14));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        b();
    }
}
