package in.swiggy.android.imPdp.giftcard;

import android.animation.ValueAnimator;
import android.transition.Transition;
import android.view.animation.PathInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.appsflyer.internal.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GiftCardCustomizationHybridFragment f52762a;

    public i(GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment) {
        this.f52762a = giftCardCustomizationHybridFragment;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
        transition.getClass();
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.getClass();
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
        transition.getClass();
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
        transition.getClass();
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        transition.getClass();
        transition.removeListener(this);
        FragmentActivity activity = this.f52762a.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            q0 q0Var = in.swiggy.android.compose.screen.host.transition.b.f35664a;
            float f2 = appCompatActivity.getResources().getDisplayMetrics().density * 22.0f;
            final String strG = androidx.compose.ui.unit.a.g();
            in.swiggy.android.compose.screen.host.transition.a aVar = new in.swiggy.android.compose.screen.host.transition.a(strG);
            Float fValueOf = Float.valueOf(f2);
            q0 q0Var2 = aVar.f35662f;
            q0Var2.getClass();
            q0Var2.l(null, fValueOf);
            Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            q0 q0Var3 = aVar.b;
            q0Var3.getClass();
            q0Var3.l(null, fValueOf2);
            Float fValueOf3 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            q0 q0Var4 = aVar.f35660d;
            q0Var4.getClass();
            q0Var4.l(null, fValueOf3);
            q0 q0Var5 = in.swiggy.android.compose.screen.host.transition.b.f35664a;
            q0Var5.getClass();
            q0Var5.l(null, aVar);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            valueAnimatorOfFloat.setDuration(350L);
            valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.25f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.25f, 1.0f));
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.imPdp.giftcard.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) k.f(valueAnimator)).floatValue();
                    float fC = r.c((fFloatValue - 0.08f) / 0.92f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    q0 q0Var6 = in.swiggy.android.compose.screen.host.transition.b.f35664a;
                    float fC2 = r.c((fFloatValue - 0.25f) / 0.75f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    in.swiggy.android.compose.screen.host.transition.a aVar2 = (in.swiggy.android.compose.screen.host.transition.a) in.swiggy.android.compose.screen.host.transition.b.f35664a.getValue();
                    if (aVar2 != null && Intrinsics.e(aVar2.f35658a, strG)) {
                        q0 q0Var7 = aVar2.b;
                        Float fValueOf4 = Float.valueOf(fC);
                        q0Var7.getClass();
                        q0Var7.l(null, fValueOf4);
                        q0 q0Var8 = aVar2.f35660d;
                        Float fValueOf5 = Float.valueOf(fC2);
                        q0Var8.getClass();
                        q0Var8.l(null, fValueOf5);
                    }
                }
            });
            valueAnimatorOfFloat.addListener(new androidx.appcompat.widget.c(strG, 16));
            valueAnimatorOfFloat.start();
        }
    }
}
