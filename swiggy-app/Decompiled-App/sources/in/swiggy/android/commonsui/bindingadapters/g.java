package in.swiggy.android.commonsui.bindingadapters;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.i1;
import androidx.recyclerview.widget.v0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends kotlin.jvm.internal.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f32178a = 0;

    public static void l0(RecyclerView recyclerView, Runnable runnable) {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) recyclerView.getTag(-212);
        if (onGlobalLayoutListener != null) {
            try {
                recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            } catch (Exception unused) {
            }
            recyclerView.setTag(-212, null);
        }
        ViewTreeObserver.OnGlobalLayoutListener fVar = new f(0, recyclerView, runnable);
        recyclerView.setTag(-212, fVar);
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(fVar);
    }

    public static void m0(RecyclerView recyclerView, h hVar) {
        if (hVar == null || !hVar.a()) {
            p0(0, recyclerView, hVar);
        }
    }

    public static int n0(RecyclerView recyclerView) {
        androidx.databinding.q qVar;
        v0 adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return 0;
        }
        return (!(adapter instanceof in.swiggy.android.mvvm.recyclerview.adapter.c) || (qVar = ((in.swiggy.android.mvvm.recyclerview.adapter.c) adapter).f57895f) == null) ? adapter.e() : qVar.size();
    }

    public static void o0(RecyclerView recyclerView, h hVar) {
        if (recyclerView.getTag(-211) != null) {
            recyclerView.p0((i1) recyclerView.getTag(-211));
            recyclerView.setTag(-211, null);
        }
        if (hVar == null || hVar.a()) {
            return;
        }
        i1 dVar = new d(recyclerView, hVar);
        recyclerView.setTag(-211, dVar);
        recyclerView.l(dVar);
        l0(recyclerView, new a(recyclerView, 0));
    }

    public static void p0(int i2, RecyclerView recyclerView, h hVar) {
        if (recyclerView.getTag(-211) != null) {
            recyclerView.p0((i1) recyclerView.getTag(-211));
            recyclerView.setTag(-211, null);
        }
        if (hVar == null) {
            return;
        }
        i1 eVar = new e(i2, recyclerView, hVar);
        recyclerView.setTag(-211, eVar);
        recyclerView.l(eVar);
        l0(recyclerView, new b(0, recyclerView, eVar));
    }

    public static void q0(RecyclerView recyclerView, boolean z) {
        Object tag = recyclerView.getTag(-211);
        if (!((tag instanceof h) && ((h) tag).a()) && z) {
            recyclerView.post(new a(recyclerView, 1));
        }
    }

    public static void r0(RecyclerView recyclerView, boolean z) {
        in.swiggy.android.commonsui.rv.c cVar;
        if (z) {
            v0 adapter = recyclerView.getAdapter();
            if (adapter != null && (adapter instanceof in.swiggy.android.mxn_common.bindingadapters.e)) {
                in.swiggy.android.mxn_common.bindingadapters.e eVar = (in.swiggy.android.mxn_common.bindingadapters.e) adapter;
                in.swiggy.android.commonsui.rv.c cVar2 = eVar.f60127f;
                BusinessLine businessLine = eVar.f60128g;
                if (recyclerView.s) {
                    if (businessLine == BusinessLine.Dineout) {
                        if (cVar2 != null) {
                            Integer numValueOf = Integer.valueOf(eVar.y());
                            Integer numValueOf2 = Integer.valueOf(eVar.y());
                            in.swiggy.android.commonsui.rv.g gVar = cVar2.f32344a;
                            gVar.f32353e = numValueOf;
                            gVar.f32354f = numValueOf2;
                            gVar.f32352d.clear();
                        }
                    } else if (cVar2 != null) {
                        in.swiggy.android.commonsui.rv.g gVar2 = cVar2.f32344a;
                        gVar2.f32353e = null;
                        gVar2.f32354f = null;
                        gVar2.f32352d.clear();
                    }
                    if (cVar2 != null) {
                        cVar2.b(recyclerView, businessLine);
                    }
                }
            }
            if (adapter == null || !(adapter instanceof in.swiggy.android.mxn_common.common.a)) {
                return;
            }
            in.swiggy.android.mxn_common.common.a aVar = (in.swiggy.android.mxn_common.common.a) adapter;
            if (!recyclerView.s || (cVar = aVar.n) == null) {
                return;
            }
            cVar.b(recyclerView, null);
        }
    }

    public static void s0(RecyclerView recyclerView, in.swiggy.android.commoninterfaces.k kVar) {
        v0 adapter = recyclerView.getAdapter();
        if (adapter != null && (adapter instanceof in.swiggy.android.mxn_common.bindingadapters.e)) {
            kVar.getClass();
        }
        if (adapter != null && (adapter instanceof in.swiggy.android.mxn_common.common.a)) {
            ((in.swiggy.android.mxn_common.common.a) adapter).f60135m = kVar;
        }
        recyclerView.setTag(-205, kVar);
    }

    public static void t0(RecyclerView recyclerView, in.swiggy.android.apputils.interfaces.a aVar, boolean z) {
        if (z) {
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new f(4, recyclerView, aVar));
        }
    }

    public static final void u0(RecyclerView recyclerView, boolean z) {
        recyclerView.getClass();
        recyclerView.setHasFixedSize(z);
    }

    public static final void v0(RecyclerView recyclerView, b1 b1Var) {
        recyclerView.getClass();
        if (b1Var == null || recyclerView.getItemDecorationCount() != 0) {
            return;
        }
        recyclerView.h(b1Var);
    }

    public static void w0(View view, boolean z, float f2, boolean z2) {
        float f3 = f2;
        if (z2) {
            f3 = -f3;
        }
        if (view.getVisibility() == 0 && !z) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat2.setInterpolator(new in.swiggy.dls.componentkit.snackbar.helpers.a(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0.2d));
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(200L);
            animatorSet.start();
            animatorSet.addListener(new in.swiggy.android.apputils.animation.a(view, 4));
            return;
        }
        if (view.getVisibility() == 8 && z) {
            view.setVisibility(0);
            view.setTranslationY(f3);
            AnimatorSet animatorSet2 = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat4.setInterpolator(new in.swiggy.dls.componentkit.snackbar.helpers.a(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0.2d));
            animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            animatorSet2.setDuration(200L);
            animatorSet2.start();
            animatorSet2.addListener(new in.swiggy.android.apputils.animation.a(view, 5));
        }
    }
}
