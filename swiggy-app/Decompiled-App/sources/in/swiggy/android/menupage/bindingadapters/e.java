package in.swiggy.android.menupage.bindingadapters;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import com.facebook.internal.x;
import com.google.mlkit.common.MlKitException;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.tejas.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.u;
import pl.bclogic.pulsator4droid.library.PulsatorLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f56197a = new WeakHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l0(RecyclerView recyclerView, HashMap map, boolean z) {
        recyclerView.getClass();
        map.getClass();
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), z ? 1 : 0, false));
        Object tag = recyclerView.getTag(-201);
        Collection collection = tag instanceof Collection ? (Collection) tag : null;
        Object tag2 = recyclerView.getTag(-202);
        in.swiggy.android.mvvm.recyclerview.adapter.d dVar = tag2 instanceof in.swiggy.android.mvvm.recyclerview.adapter.d ? (in.swiggy.android.mvvm.recyclerview.adapter.d) tag2 : null;
        recyclerView.getTag(-203);
        Context context = recyclerView.getContext();
        context.getClass();
        Activity activityQ = com.facebook.appevents.internal.e.q(context);
        in.swiggy.android.menupage.c cVar = new in.swiggy.android.menupage.c(map, collection, activityQ instanceof in.swiggy.android.commonsui.interfaces.a ? ((in.swiggy.android.commonsui.interfaces.a) activityQ).D() : null);
        u.e0(recyclerView, null);
        if (dVar != null) {
            cVar.f56204j = dVar;
        }
        recyclerView.setAdapter(cVar);
        u.d0(recyclerView, cVar, collection);
    }

    public static final void m0(RecyclerView recyclerView, ArrayList arrayList) {
        recyclerView.getClass();
        v0 adapter = recyclerView.getAdapter();
        in.swiggy.android.menupage.c cVar = adapter instanceof in.swiggy.android.menupage.c ? (in.swiggy.android.menupage.c) adapter : null;
        if (cVar != null) {
            cVar.x(arrayList);
        }
        recyclerView.setTag(-201, arrayList);
    }

    public static final void n0(CardView cardView, boolean z, boolean z2, boolean z3, int i2, float f2, boolean z4) {
        cardView.getClass();
        WeakHashMap weakHashMap = f56197a;
        try {
            if (!z) {
                weakHashMap.remove(cardView);
                return;
            }
            boolean z5 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79017f;
            boolean z6 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79018g;
            float f3 = z2 ? -f2 : 0.0f;
            d dVar = new d(f3, i2);
            d dVar2 = (d) weakHashMap.get(cardView);
            if (!z5 && !Intrinsics.e(dVar2, dVar)) {
                weakHashMap.put(cardView, dVar);
                if (dVar2 != null) {
                    if (dVar2.f56196a != f3) {
                        cardView.animate().cancel();
                        if (z4) {
                            cardView.setTranslationY(f3);
                        } else {
                            cardView.animate().translationY(f3).setStartDelay(0L).setDuration(200L).setInterpolator(new DecelerateInterpolator()).start();
                        }
                    }
                    if (dVar2.b != i2) {
                        cardView.getLayoutParams().width = cardView.getResources().getDimensionPixelSize(i2);
                        cardView.requestLayout();
                        return;
                    }
                    return;
                }
                if (cardView.getTranslationY() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    if (z2) {
                        cardView.setTranslationY(cardView.getResources().getDimensionPixelSize(g.dimen_0dp));
                    } else {
                        cardView.setTranslationY(cardView.getResources().getDimensionPixelSize(g.dimen_80dp));
                    }
                }
                if (!z3) {
                    if (!z2) {
                        cardView.animate().cancel();
                    }
                    if (z4) {
                        cardView.animate().cancel();
                        cardView.setTranslationY(f3);
                    } else {
                        cardView.animate().translationY(f3).setStartDelay(100L).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
                    }
                    cardView.getLayoutParams().width = cardView.getResources().getDimensionPixelSize(i2);
                    cardView.requestLayout();
                    cardView.setCardBackgroundColor(cardView.getContext().getColor(f.blackGrape100));
                    return;
                }
                if (!z2) {
                    cardView.animate().cancel();
                }
                if (z4) {
                    cardView.animate().cancel();
                    cardView.setTranslationY(f3);
                } else {
                    cardView.animate().translationY(f3).setStartDelay(100L).setDuration(600L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
                }
                int dimensionPixelSize = cardView.getResources().getDimensionPixelSize(i2);
                int dimensionPixelSize2 = cardView.getResources().getDimensionPixelSize(in.swiggy.android.menupage.g.menu_fab_height);
                ValueAnimator valueAnimator = new ValueAnimator();
                valueAnimator.addUpdateListener(new c(cardView, dimensionPixelSize, dimensionPixelSize2));
                valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimator.setDuration(400L);
                valueAnimator.setFloatValues(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                valueAnimator.setStartDelay(1800L);
                valueAnimator.start();
            }
            if (z && z5 && z6) {
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79017f = false;
            }
        } catch (Exception e2) {
            w.e("MenuPageBindingAdapters", e2.toString());
        }
    }

    public static final void o0(RecyclerView recyclerView, boolean z) {
        recyclerView.getClass();
        if (z) {
            in.swiggy.android.commonsui.utils.itemanimators.a aVar = new in.swiggy.android.commonsui.utils.itemanimators.a(0);
            aVar.f11381c = 200L;
            aVar.f11382d = 200L;
            aVar.f11384f = 200L;
            aVar.f11383e = 200L;
            recyclerView.setItemAnimator(aVar);
        }
    }

    public static final void p0(View view, boolean z) {
        view.getClass();
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, 10.0f, -10.0f, 10.0f, -10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.performHapticFeedback(1);
            objectAnimatorOfFloat.setDuration(400L);
            objectAnimatorOfFloat.start();
        }
    }

    public static final void q0(View view, boolean z) {
        view.getClass();
        if (z) {
            view.setAlpha(1.0f);
            h.g(view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 16)).setDuration(280L);
        } else if (view.getVisibility() == 0) {
            h.g(view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).scaleX(0.2f).scaleY(0.2f)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 17)).setDuration(240L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    public static final void r0(PulsatorLayout pulsatorLayout, boolean z, boolean z2, boolean z3, boolean z4) {
        int dimensionPixelSize;
        int i2;
        int i3;
        pulsatorLayout.getClass();
        if (z && z4) {
            if (!z2 || !z3) {
                if (z2 || z3) {
                    dimensionPixelSize = pulsatorLayout.getContext().getResources().getDimensionPixelSize(g.dimen_48dp);
                } else {
                    i2 = 0;
                }
                pulsatorLayout.setTranslationY(i2);
                pulsatorLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                pulsatorLayout.c();
                ViewPropertyAnimator viewPropertyAnimatorAlpha = pulsatorLayout.animate().alpha(1.0f);
                if (!z2 || z3) {
                    i3 = 800;
                } else {
                    i3 = MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
                }
                viewPropertyAnimatorAlpha.setStartDelay(i3).setDuration(300L).start();
                x.L(new androidx.work.impl.utils.g(pulsatorLayout, 12), 1700L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
            }
            dimensionPixelSize = pulsatorLayout.getContext().getResources().getDimensionPixelSize(g.dimen_96dp);
            i2 = -dimensionPixelSize;
            pulsatorLayout.setTranslationY(i2);
            pulsatorLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            pulsatorLayout.c();
            ViewPropertyAnimator viewPropertyAnimatorAlpha2 = pulsatorLayout.animate().alpha(1.0f);
            if (z2) {
                i3 = 800;
            } else {
                i3 = 800;
            }
            viewPropertyAnimatorAlpha2.setStartDelay(i3).setDuration(300L).start();
            x.L(new androidx.work.impl.utils.g(pulsatorLayout, 12), 1700L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
        }
    }

    public static final void s0(View view, boolean z, boolean z2, boolean z3) {
        int i2;
        int dimensionPixelSize;
        view.getClass();
        int i3 = 0;
        if (z) {
            if (z2 && z3) {
                dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(g.dimen_96dp);
            } else {
                if (z2 || z3) {
                    dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(g.dimen_48dp);
                }
                i2 = 200;
            }
            i3 = -dimensionPixelSize;
            i2 = 200;
        } else {
            i2 = 260;
        }
        if (view.getVisibility() == 0) {
            view.animate().translationY(i3).setInterpolator(new DecelerateInterpolator()).setStartDelay(0L).setDuration(i2).getClass();
        } else {
            view.setTranslationY(i3);
            view.setVisibility(8);
        }
        if (view.getVisibility() != 0) {
            view.animate().translationY(i3).setInterpolator(new DecelerateInterpolator()).setStartDelay(0L).setDuration(i2);
        }
    }

    public static final void t0(View view, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        int dimensionPixelSize;
        int i2;
        int dimensionPixelSize2;
        view.getClass();
        int i3 = 260;
        if (z6) {
            dimensionPixelSize = -view.getContext().getResources().getDimensionPixelSize(g.dimen_84dp);
        } else if (z4) {
            dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.menupage.g.dimen_108dp);
            i3 = r.ERROR_CODE_BAD_REQUEST;
        } else {
            int i4 = 0;
            if (z) {
                if (z2) {
                    if (z3) {
                        dimensionPixelSize2 = view.getContext().getResources().getDimensionPixelSize(g.dimen_98dp);
                    } else {
                        dimensionPixelSize2 = z8 ? view.getContext().getResources().getDimensionPixelSize(g.dimen_133dp) : view.getContext().getResources().getDimensionPixelSize(g.dimen_88dp);
                    }
                    i4 = -dimensionPixelSize2;
                }
                if (z7) {
                    Resources resources = view.getContext().getResources();
                    if (z8) {
                        i2 = g.dimen_170dp;
                    } else {
                        i2 = z3 ? g.dimen_135dp : g.dimen_125dp;
                    }
                    i4 = -resources.getDimensionPixelSize(i2);
                }
                dimensionPixelSize = z5 ? -view.getContext().getResources().getDimensionPixelSize(g.dimen_88dp) : i4;
                i3 = 200;
            } else {
                dimensionPixelSize = 0;
            }
        }
        float f2 = dimensionPixelSize;
        if (z6) {
            view.animate().cancel();
            view.setTranslationY(f2);
        } else if (view.getVisibility() != 0) {
            view.animate().cancel();
            view.setTranslationY(f2);
        } else if (Math.abs(view.getTranslationY() - f2) > 0.5f) {
            view.animate().cancel();
            view.animate().translationY(f2).setInterpolator(new DecelerateInterpolator()).setStartDelay(0L).setDuration(i3);
        }
    }

    public static final void u0(View view, boolean z, boolean z2, boolean z3, Function0 function0) {
        view.getClass();
        if (z2 && view.getVisibility() == 0) {
            view.animate().translationY(view.getContext().getResources().getDimensionPixelSize(g.dimen_100dp)).setInterpolator(new DecelerateInterpolator()).setStartDelay(0L).setDuration(250L).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 20));
            return;
        }
        view.animate().cancel();
        if (!z) {
            if (z || view.getVisibility() != 0) {
                return;
            }
            if (z3) {
                view.setVisibility(8);
            }
            h.g(view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(view.getContext().getResources().getDimensionPixelSize(g.dimen_48dp))).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 21)).setDuration(240L);
            return;
        }
        if (view.getVisibility() != 0 || view.getTranslationY() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || view.getAlpha() != 1.0f) {
            h.g(view.animate().alpha(1.0f).setStartDelay(view.getVisibility() != 0 ? 60L : 0L).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).setListener(new in.swiggy.android.menu.adapter.c(1, view, new Ref$BooleanRef(), function0)).setDuration(220L);
        } else if (function0 != null) {
            function0.invoke();
        }
    }
}
