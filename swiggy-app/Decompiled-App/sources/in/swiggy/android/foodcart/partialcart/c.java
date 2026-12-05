package in.swiggy.android.foodcart.partialcart;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import java.util.Collection;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f51168a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f51169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f51170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f51171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f51172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f51173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewTreeObserver f51174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f51175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f51176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonsui.swipeslider.e f51177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f51178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.appcompat.view.menu.e f51179m;

    /* JADX WARN: Type inference failed for: r1v4, types: [in.swiggy.android.foodcart.partialcart.b] */
    public c(View view, View view2, Function0 function0, Function0 function1, Function0 function2) {
        view.getClass();
        view2.getClass();
        this.f51168a = view;
        this.b = view2;
        this.f51169c = function0;
        this.f51170d = function1;
        this.f51171e = function2;
        this.f51175i = new Rect();
        this.f51176j = new Rect();
        this.f51177k = new in.swiggy.android.commonsui.swipeslider.e(this, 25);
        this.f51178l = new ViewTreeObserver.OnPreDrawListener() { // from class: in.swiggy.android.foodcart.partialcart.b
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                this.f51167a.f();
                return true;
            }
        };
        this.f51179m = new androidx.appcompat.view.menu.e(this, 4);
    }

    public static boolean c(View view) {
        return view.isShown() && view.getAlpha() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && view.getWidth() > 0 && view.getHeight() > 0;
    }

    public final void a() {
        if (this.f51173g) {
            return;
        }
        this.f51173g = true;
        androidx.appcompat.view.menu.e eVar = this.f51179m;
        View view = this.f51168a;
        view.addOnAttachStateChangeListener(eVar);
        if (view.isAttachedToWindow()) {
            e();
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnPreDrawListener(this.f51178l);
                this.f51174h = viewTreeObserver;
            }
        }
        view.post(this.f51177k);
    }

    public final void b() {
        if (this.f51173g) {
            this.f51173g = false;
            this.f51172f = false;
            in.swiggy.android.commonsui.swipeslider.e eVar = this.f51177k;
            View view = this.f51168a;
            view.removeCallbacks(eVar);
            e();
            view.removeOnAttachStateChangeListener(this.f51179m);
            this.f51174h = null;
        }
    }

    public final void d(boolean z) {
        this.f51172f = z;
        f();
    }

    public final void e() {
        ViewTreeObserver viewTreeObserver = this.f51174h;
        b bVar = this.f51178l;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            View view = this.f51168a;
            if (view.getViewTreeObserver().isAlive()) {
                view.getViewTreeObserver().removeOnPreDrawListener(bVar);
            }
        } else {
            viewTreeObserver.removeOnPreDrawListener(bVar);
        }
        this.f51174h = null;
    }

    public final void f() {
        androidx.core.graphics.c cVarG;
        if (this.f51173g) {
            View view = this.f51168a;
            if (view.isAttachedToWindow()) {
                boolean z = this.f51172f;
                int i2 = 8;
                View view2 = this.b;
                if (!z || !((Boolean) this.f51171e.invoke()).booleanValue()) {
                    view2.setVisibility(8);
                    return;
                }
                Iterable iterable = (Iterable) this.f51170d.invoke();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    do {
                        if (!it.hasNext()) {
                            i2 = 0;
                            break;
                        }
                    } while (!c((View) it.next()));
                } else {
                    i2 = 0;
                    break;
                }
                view2.setVisibility(i2);
                if (view2.getVisibility() != 0 || view.getHeight() == 0) {
                    return;
                }
                Rect rect = this.f51175i;
                rect.setEmpty();
                if (!view.getGlobalVisibleRect(rect) || rect.isEmpty()) {
                    return;
                }
                int i3 = rect.bottom;
                int iMax = 0;
                for (View view3 : (Iterable) this.f51169c.invoke()) {
                    Integer numValueOf = null;
                    if (c(view3)) {
                        Rect rect2 = this.f51176j;
                        rect2.setEmpty();
                        if (view3.getGlobalVisibleRect(rect2) && !rect2.isEmpty() && rect2.intersect(rect) && !rect2.isEmpty() && rect2.height() < rect.height()) {
                            numValueOf = Integer.valueOf(rect2.top);
                        }
                    }
                    if (numValueOf != null) {
                        int iIntValue = i3 - numValueOf.intValue();
                        if (iIntValue < 0) {
                            iIntValue = 0;
                        }
                        iMax = Math.max(iMax, iIntValue);
                    }
                }
                WeakHashMap weakHashMap = x0.f10008a;
                k2 k2VarA = p0.a(view);
                int paddingBottom = ((k2VarA == null || (cVarG = k2VarA.f9964a.g(519)) == null) ? 0 : cVarG.f9753d) - view.getPaddingBottom();
                int iMax2 = Math.max(iMax, paddingBottom >= 0 ? paddingBottom : 0);
                Context context = view2.getContext();
                context.getClass();
                int i4 = iMax2 + ((int) (8.0f * context.getResources().getDisplayMetrics().density));
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    return;
                }
                androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
                if (((ViewGroup.MarginLayoutParams) eVar).bottomMargin != i4) {
                    ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i4;
                }
                view2.setLayoutParams(eVar);
            }
        }
    }
}
