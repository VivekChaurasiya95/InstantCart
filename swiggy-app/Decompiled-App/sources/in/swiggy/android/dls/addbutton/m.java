package in.swiggy.android.dls.addbutton;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.pager.h0;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.dls.componentkit.menuitem.PriceComparisonStripView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43974a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f43975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f43976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f43977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f43978f;

    public m(float f2, int i2, h0 h0Var, androidx.interpolator.view.animation.b bVar, PriceComparisonStripView priceComparisonStripView) {
        this.b = i2;
        this.f43976d = priceComparisonStripView;
        this.f43977e = h0Var;
        this.f43975c = f2;
        this.f43978f = bVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f43974a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f43974a) {
            case 0:
                break;
            default:
                h0 h0Var = (h0) this.f43977e;
                PriceComparisonStripView priceComparisonStripView = (PriceComparisonStripView) this.f43976d;
                View view = priceComparisonStripView.b;
                int i2 = this.b;
                if (i2 >= 0 && i2 < priceComparisonStripView.f80958g.size()) {
                    in.swiggy.android.dls.imageloading.d dVar = priceComparisonStripView.f80964m;
                    List list = priceComparisonStripView.f80958g;
                    if (dVar != null) {
                        priceComparisonStripView.c((in.swiggy.dls.componentkit.menuitem.u) list.get(i2), dVar);
                    } else {
                        priceComparisonStripView.d((in.swiggy.dls.componentkit.menuitem.u) list.get(i2));
                    }
                    float f2 = this.f43975c;
                    view.setTranslationY(f2);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat.setDuration(400L);
                    objectAnimatorOfFloat.setInterpolator((androidx.interpolator.view.animation.b) this.f43978f);
                    objectAnimatorOfFloat.addListener(new androidx.camera.view.n(h0Var, 26));
                    objectAnimatorOfFloat.start();
                } else {
                    view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    h0Var.invoke();
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f43974a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f43974a) {
            case 0:
                AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) this.f43976d;
                addItemButtonV2.getButtonTextSwitcher().c(this.b, addItemButtonV2.f43920i, true);
                ((DLSLottieAnimationView) ((in.swiggy.android.clusterwidget.databinding.g) this.f43977e).f31142d).setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ConstraintLayout constraintLayout = (ConstraintLayout) this.f43978f;
                constraintLayout.setTranslationY(this.f43975c);
                constraintLayout.setVisibility(0);
                break;
        }
    }

    public m(AddItemButtonV2 addItemButtonV2, int i2, in.swiggy.android.clusterwidget.databinding.g gVar, ConstraintLayout constraintLayout, float f2) {
        this.f43976d = addItemButtonV2;
        this.b = i2;
        this.f43977e = gVar;
        this.f43978f = constraintLayout;
        this.f43975c = f2;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }
}
