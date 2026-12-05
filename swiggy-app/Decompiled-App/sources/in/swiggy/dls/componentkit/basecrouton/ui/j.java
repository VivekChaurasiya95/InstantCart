package in.swiggy.dls.componentkit.basecrouton.ui;

import android.view.View;
import android.view.animation.AccelerateInterpolator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f80220a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f80221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f80222d;

    public j(kotlinx.coroutines.flow.g gVar, d0 d0Var, Lifecycle lifecycle, Function1 function1, Function1 function2) {
        gVar.getClass();
        d0Var.getClass();
        lifecycle.getClass();
        this.f80220a = function1;
        this.b = function2;
        kotlinx.coroutines.n.w(d0Var, null, null, new CroutonVisibilityService$2(lifecycle, gVar, this, null), 3);
    }

    public static void a(final View view) {
        view.animate().cancel();
        float f2 = view.getResources().getDisplayMetrics().density;
        final float elevation = view.getElevation();
        final float translationY = view.getTranslationY();
        view.setElevation(16.0f * f2);
        view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationYBy(f2 * 28.0f).setDuration(200L).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() { // from class: in.swiggy.dls.componentkit.basecrouton.ui.h
            @Override // java.lang.Runnable
            public final void run() {
                View view2 = view;
                view2.setVisibility(8);
                view2.setAlpha(1.0f);
                view2.setTranslationY(translationY);
                view2.setElevation(elevation);
            }
        }).start();
    }

    public static void b(View view) {
        view.animate().cancel();
        view.setVisibility(8);
        view.setAlpha(1.0f);
        view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final void c() {
        boolean z = this.f80222d;
        Function1 function1 = this.f80220a;
        Function1 function2 = this.b;
        View view = (View) (z ? function2.invoke(Boolean.TRUE) : function1.invoke(Boolean.TRUE));
        View view2 = (View) (this.f80222d ? function1.invoke(Boolean.FALSE) : function2.invoke(Boolean.FALSE));
        if (view != null) {
            view.animate().cancel();
            view.setAlpha(1.0f);
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setVisibility(0);
        }
        if (view2 != null) {
            b(view2);
        }
    }

    public /* synthetic */ j(kotlinx.coroutines.flow.g gVar, LifecycleCoroutineScope lifecycleCoroutineScope, Lifecycle lifecycle, Function1 function1) {
        this(gVar, lifecycleCoroutineScope, lifecycle, function1, i.f80219a);
    }
}
