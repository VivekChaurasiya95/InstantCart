package in.swiggy.android.commonsui.utils.itemanimators;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.f1;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.commonapp.databinding.p5;
import in.swiggy.android.discovery.fragment.HabitFormationOnboardingFragment;
import in.swiggy.android.discovery.fragment.t;
import in.swiggy.android.discovery.fragment.u;
import in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment;
import in.swiggy.android.imPdp.views.IMPdpChildLayout;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralMediaCta;
import in.swiggy.android.track.v4.service.l;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32620a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f32621c;

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f32620a = i2;
        this.f32621c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f1 f1VarC;
        f1 f1VarC2;
        Float f2;
        in.swiggy.android.mxn.feature.habitforming.b bVar;
        int i2 = this.f32620a;
        Object obj = this.b;
        Object obj2 = this.f32621c;
        switch (i2) {
            case 0:
                a aVar = (a) obj2;
                ArrayList<h> arrayList = (ArrayList) obj;
                for (h hVar : arrayList) {
                    ArrayList arrayList2 = aVar.r;
                    w1 w1Var = hVar.f32640a;
                    View view = w1Var == null ? null : w1Var.f11577a;
                    w1 w1Var2 = hVar.b;
                    View view2 = w1Var2 != null ? w1Var2.f11577a : null;
                    if (view != null) {
                        switch (aVar.t) {
                            case 0:
                                f1VarC2 = x0.c(w1Var.f11577a);
                                f1VarC2.c(aVar.f11384f);
                                f1VarC2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                float f3 = hVar.f32643e - hVar.f32641c;
                                View view3 = (View) f1VarC2.f9906a.get();
                                if (view3 != null) {
                                    view3.animate().translationX(f3);
                                }
                                f1VarC2.g(hVar.f32644f - hVar.f32642d);
                                f1VarC2.d(null);
                                break;
                            default:
                                f1VarC2 = x0.c(w1Var.f11577a);
                                f1VarC2.c(aVar.f11384f);
                                f1VarC2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                f1VarC2.d(null);
                                break;
                        }
                        arrayList2.add(hVar.f32640a);
                        f1VarC2.e(new f(aVar, hVar, f1VarC2, w1Var));
                        f1VarC2.f();
                    }
                    if (view2 != null) {
                        switch (aVar.t) {
                            case 0:
                                f1VarC = x0.c(w1Var2.f11577a);
                                View view4 = (View) f1VarC.f9906a.get();
                                if (view4 != null) {
                                    view4.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                }
                                f1VarC.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                f1VarC.c(aVar.f11384f);
                                f1VarC.a(1.0f);
                                f1VarC.d(null);
                                break;
                            default:
                                f1VarC = x0.c(w1Var2.f11577a);
                                f1VarC.c(aVar.f11384f);
                                f1VarC.a(1.0f);
                                f1VarC.d(null);
                                break;
                        }
                        f1 f1Var = f1VarC;
                        arrayList2.add(hVar.b);
                        f1Var.e(new g(aVar, hVar, f1Var, w1Var2, view2));
                        f1Var.f();
                    }
                }
                arrayList.clear();
                aVar.n.remove(arrayList);
                break;
            case 1:
                HabitFormationOnboardingFragment habitFormationOnboardingFragment = (HabitFormationOnboardingFragment) obj2;
                try {
                    p5 p5Var = habitFormationOnboardingFragment.P;
                    p5Var.getClass();
                    View view5 = p5Var.f10142e;
                    View view6 = p5Var.y;
                    ImageView imageView = p5Var.z;
                    in.swiggy.android.mxn.feature.habitforming.c cVar = habitFormationOnboardingFragment.O;
                    if (cVar != null && (bVar = cVar.b) != null) {
                        bVar.Y3();
                    }
                    in.swiggy.android.mxn.feature.habitforming.c cVar2 = habitFormationOnboardingFragment.O;
                    float height = (cVar2 == null || (f2 = cVar2.f58891c) == null) ? imageView.getHeight() / 2.0f : (imageView.getHeight() / 2.0f) + f2.floatValue();
                    int[] iArr = new int[2];
                    view5.getLocationOnScreen(iArr);
                    float height2 = height - ((view5.getHeight() / 2.0f) + iArr[1]);
                    imageView.setTranslationY(height2);
                    p5Var.x.c(new t(habitFormationOnboardingFragment, p5Var, height2));
                    view6.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view6.animate().alpha(0.8f).setDuration(400L).start();
                    imageView.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(400L).setInterpolator(new androidx.interpolator.view.animation.b()).withEndAction(new com.google.android.material.snackbar.g(p5Var, 6)).start();
                    view6.setOnClickListener(new u(habitFormationOnboardingFragment, height2, 0));
                    p5Var.w.setOnClickListener(new u(habitFormationOnboardingFragment, height2, 1));
                } catch (Exception unused) {
                    habitFormationOnboardingFragment.dismissAllowingStateLoss();
                    return;
                }
                break;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj2;
                IMPdpChildLayout iMPdpChildLayoutC = in.swiggy.android.imPdp.i.c(recyclerView);
                if (iMPdpChildLayoutC != null && IMPdpChildLayout.s(recyclerView)) {
                    iMPdpChildLayoutC.v(IMPdpChildLayout.u(recyclerView));
                    break;
                }
                break;
            case 3:
                ((GiftCardCustomizationHybridFragment) obj2).startPostponedEnterTransition();
                break;
            case 4:
                in.swiggy.android.mxn.grid.helpers.a aVar2 = (in.swiggy.android.mxn.grid.helpers.a) obj;
                Handler handler = aVar2.f59389c;
                handler.removeCallbacksAndMessages(null);
                if (aVar2.f59391e) {
                    if (!aVar2.f59392f) {
                        ((Function0) obj2).invoke();
                    }
                    handler.postDelayed(this, aVar2.f59395i);
                }
                break;
            case 5:
                ReferralMediaCta referralMediaCta = (ReferralMediaCta) obj2;
                referralMediaCta.getType();
                referralMediaCta.getValue();
                break;
            case 6:
                if (((l) obj).p()) {
                    ((FrameLayout) obj2).setVisibility(4);
                    break;
                }
                break;
            case 7:
                if (((View) obj).isAttachedToWindow()) {
                    Animator animator = (Animator) obj2;
                    animator.getClass();
                    ((ObjectAnimator) animator).start();
                }
                break;
            case 8:
                ((io.reactivex.internal.operators.flowable.g) obj2).f86597a.onNext(obj);
                break;
            default:
                ((m) obj2).E((a1) obj, Unit.f87273a);
                break;
        }
    }

    public /* synthetic */ c(Object obj, Object obj2, boolean z, int i2) {
        this.f32620a = i2;
        this.b = obj;
        this.f32621c = obj2;
    }
}
