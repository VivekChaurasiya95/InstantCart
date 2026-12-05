package in.swiggy.android.feature.dineout.loyalty;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.activities.j;
import in.swiggy.android.commonapp.h;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.mndutils.m;
import in.swiggy.android.mndutils.model.i;
import in.swiggy.android.mvvm.home.viewmodel.c0;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f48545a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f48546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f48547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0 f48548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f48549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f48550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f48551h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AnimatorSet f48552i;

    public g(View view, int i2, m mVar, e eVar, c0 c0Var, j jVar) {
        c0Var.getClass();
        this.f48545a = view;
        this.b = i2;
        this.f48546c = mVar;
        this.f48547d = eVar;
        this.f48548e = c0Var;
        this.f48549f = jVar;
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.f48550g = mutableLiveData;
        this.f48551h = mutableLiveData;
    }

    public final void a() {
        AnimatorSet animatorSet = this.f48552i;
        if (animatorSet != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.f48552i = null;
    }

    public final void b() {
        a();
        View view = (View) CollectionsKt.firstOrNull(CollectionsKt.S((ArrayList) this.f48546c.f57184c));
        float translationY = view != null ? view.getTranslationY() : 0.0f;
        View view2 = this.f48545a;
        if (view2 != null && view2.getVisibility() == 0) {
            float f2 = -view2.getHeight();
            if (view2.getTranslationY() == f2) {
                view2.setVisibility(8);
            } else {
                view2.animate().translationY(f2).setDuration(200L).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(view2, 23)).start();
            }
        }
        ArrayList arrayListC = c(translationY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 200L);
        this.f48550g.setValue(Boolean.FALSE);
        this.f48549f.invoke(Boolean.TRUE);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayListC);
        this.f48552i = animatorSet;
        animatorSet.addListener(new f(this, 0));
        animatorSet.start();
    }

    public final ArrayList c(float f2, float f3, long j2) {
        ArrayList<View> arrayListS = CollectionsKt.S((ArrayList) this.f48546c.f57184c);
        ArrayList arrayList = new ArrayList();
        for (View view : arrayListS) {
            ObjectAnimator objectAnimatorOfFloat = null;
            if (view != null && view.getTranslationY() != f3) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f2, f3);
                objectAnimatorOfFloat.setDuration(j2);
            }
            if (objectAnimatorOfFloat != null) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        return arrayList;
    }

    public final MutableLiveData d() {
        return this.f48551h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e() {
        Boolean bool = (Boolean) this.f48551h.getValue();
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void f() {
        a();
        m mVar = this.f48546c;
        ArrayList arrayList = (ArrayList) mVar.f57184c;
        arrayList.clear();
        f0.v(arrayList, new View[]{null});
        mVar.b = null;
        this.f48545a = null;
    }

    public final void g(boolean z, boolean z2) {
        View view;
        View view2;
        View view3;
        View view4;
        Context context;
        Resources resources;
        c0 c0Var = this.f48548e;
        boolean z3 = c0Var.X3().T.b;
        e eVar = this.f48547d;
        i iVar = eVar.f48543a;
        m mVar = this.f48546c;
        View view5 = (View) mVar.b;
        if (iVar == null) {
            if (view5 != null) {
                androidx.work.impl.utils.a.f(view5, false);
            }
        } else if (view5 != null) {
            androidx.work.impl.utils.a.q(view5, false);
        }
        AnimatorSet animatorSet = this.f48552i;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        j jVar = this.f48549f;
        MutableLiveData mutableLiveData = this.f48550g;
        if (z3 || !(z2 || z)) {
            View view6 = this.f48545a;
            if (view6 != null) {
                view6.setVisibility(8);
                view6.setTranslationY(-view6.getHeight());
            }
            for (View view7 : CollectionsKt.S((ArrayList) mVar.f57184c)) {
                if (view7 != null) {
                    view7.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
            }
            c0Var.t.f(true);
            mutableLiveData.setValue(Boolean.FALSE);
            jVar.invoke(Boolean.TRUE);
            return;
        }
        if (iVar == null || !z) {
            b();
            return;
        }
        i iVar2 = eVar.f48543a;
        if (iVar2 != null) {
            int i2 = iVar2.b;
            if (!iVar2.f57216i) {
                b();
                return;
            }
            a();
            float f2 = i2;
            float dimensionPixelSize = ((iVar2.f57210c + f2) - this.b) + ((!c0Var.C.b || (view4 = this.f48545a) == null || (context = view4.getContext()) == null || (resources = context.getResources()) == null) ? 0 : resources.getDimensionPixelSize(in.swiggy.android.commonapp.f.dls_ck_dimen_8dp));
            View view8 = this.f48545a;
            DLSLottieAnimationView dLSLottieAnimationView = view8 != null ? (DLSLottieAnimationView) view8.findViewById(h.thin_strip_lottie) : null;
            if (dLSLottieAnimationView != null) {
                ViewGroup.LayoutParams layoutParams = dLSLottieAnimationView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                } else {
                    layoutParams.height = i2;
                    dLSLottieAnimationView.setLayoutParams(layoutParams);
                }
            }
            View view9 = this.f48545a;
            if ((!Intrinsics.c(view9 != null ? Float.valueOf(view9.getTranslationY()) : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) || (view2 = this.f48545a) == null || view2.getVisibility() != 0 || ((view3 = this.f48545a) != null && view3.getHeight() == 0)) && (view = this.f48545a) != null && (view.getTranslationY() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || view.getVisibility() != 0 || view.getHeight() <= 0)) {
                if (view.getVisibility() != 0) {
                    view.setVisibility(0);
                    view.setTranslationY(-f2);
                    view.post(new com.swiggy.android.dw.renderer.view.utils.video.a(view, 24));
                } else {
                    view.post(new in.swiggy.android.instamart.b(view, i2, 3));
                }
                view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).withEndAction(new androidx.camera.camera2.internal.i(0)).start();
            }
            ArrayList arrayListC = c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dimensionPixelSize, 300L);
            mutableLiveData.setValue(Boolean.TRUE);
            jVar.invoke(Boolean.FALSE);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayListC);
            this.f48552i = animatorSet2;
            animatorSet2.addListener(new f(this, 1));
            animatorSet2.start();
        }
    }
}
