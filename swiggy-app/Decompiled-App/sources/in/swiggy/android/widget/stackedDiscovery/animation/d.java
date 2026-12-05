package in.swiggy.android.widget.stackedDiscovery.animation;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.stackedDiscovery.databinding.c f78567a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.stackedDiscovery.databinding.b f78568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.widget.stackedDiscovery.databinding.e f78569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f78570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f78571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewTreeObserver f78572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f78573h;

    public d(in.swiggy.android.widget.stackedDiscovery.databinding.c cVar) {
        this.f78567a = cVar;
        ConstraintLayout constraintLayout = cVar.x;
        constraintLayout.getClass();
        this.b = constraintLayout;
        in.swiggy.android.widget.stackedDiscovery.databinding.b bVar = cVar.D;
        bVar.getClass();
        this.f78568c = bVar;
        this.f78573h = constraintLayout.getResources().getDisplayMetrics().density;
    }

    public final void a(h hVar) {
        in.swiggy.android.widget.stackedDiscovery.databinding.c cVar = this.f78567a;
        View view = cVar.H;
        float f2 = hVar.b;
        float f3 = hVar.f78584a;
        view.setScaleX((f3 / 16.0f) * f2);
        view.setScaleY((f3 / 16.0f) * f2);
        float f4 = hVar.f78585c;
        float f5 = this.f78573h;
        view.setTranslationY(f4 * f5);
        cVar.J.setTranslationY(hVar.f78586d * f5);
        cVar.G.setAlpha(hVar.f78587e);
        float f6 = hVar.f78588f;
        ConstraintLayout constraintLayout = cVar.F;
        constraintLayout.getClass();
        int iB = kotlin.math.c.b(f6 * f5);
        if (constraintLayout.getLayoutParams().height == iB) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.height = iB;
        constraintLayout.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    public final void b() {
        c cVar = this.f78571f;
        if (cVar != null) {
            this.f78571f = null;
            ViewTreeObserver viewTreeObserver = this.f78572g;
            if (viewTreeObserver == null) {
                viewTreeObserver = this.b.getViewTreeObserver();
            } else {
                if (!viewTreeObserver.isAlive()) {
                    viewTreeObserver = null;
                }
                if (viewTreeObserver == null) {
                    viewTreeObserver = this.b.getViewTreeObserver();
                }
            }
            this.f78572g = null;
            viewTreeObserver.removeOnPreDrawListener(cVar);
        }
    }

    public final void c() {
        ConstraintLayout constraintLayout = this.f78567a.F;
        constraintLayout.getClass();
        if (constraintLayout.getLayoutParams().height != -2) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = -2;
            constraintLayout.setLayoutParams(layoutParams);
        }
    }

    public final float d() {
        float f2 = this.f78570e;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return f2;
        }
        ConstraintLayout constraintLayout = this.f78567a.F;
        constraintLayout.getClass();
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        ConstraintLayout constraintLayout2 = this.b;
        int width = constraintLayout2.getWidth() > 0 ? constraintLayout2.getWidth() : constraintLayout2.getResources().getDisplayMetrics().widthPixels;
        int i2 = layoutParams.height;
        layoutParams.height = -2;
        constraintLayout.measure(View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = constraintLayout.getMeasuredHeight();
        layoutParams.height = i2;
        constraintLayout.forceLayout();
        if (measuredHeight <= 0) {
            return 48.0f;
        }
        float f3 = measuredHeight / this.f78573h;
        this.f78570e = f3;
        return f3;
    }

    public final float e() {
        return (this.f78573h * 100.0f) + this.b.getResources().getDisplayMetrics().widthPixels;
    }

    public final void f(float f2) {
        ViewStub viewStub;
        in.swiggy.android.widget.stackedDiscovery.databinding.e eVar = this.f78569d;
        if (eVar == null) {
            androidx.compose.runtime.internal.b bVar = this.f78567a.I;
            if (!bVar.m() && (viewStub = (ViewStub) bVar.f6552a) != null) {
                viewStub.inflate();
            }
            z zVar = (z) bVar.b;
            eVar = zVar instanceof in.swiggy.android.widget.stackedDiscovery.databinding.e ? (in.swiggy.android.widget.stackedDiscovery.databinding.e) zVar : null;
            if (eVar != null) {
                this.f78569d = eVar;
            } else {
                eVar = null;
            }
        }
        if (eVar != null) {
            eVar.w.setTranslationX(f2);
            eVar.x.setTranslationX(f2);
        }
    }

    public final void g() {
        ConstraintLayout constraintLayout = this.b;
        if (constraintLayout.isAttachedToWindow()) {
            b();
            ViewTreeObserver viewTreeObserver = constraintLayout.getViewTreeObserver();
            c cVar = new c(this);
            this.f78571f = cVar;
            this.f78572g = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(cVar);
        }
    }
}
