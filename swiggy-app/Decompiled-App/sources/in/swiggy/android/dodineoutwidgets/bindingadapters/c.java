package in.swiggy.android.dodineoutwidgets.bindingadapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.shape.l;
import in.swiggy.android.dodineoutwidgets.databinding.k;
import in.swiggy.android.dodineoutwidgets.databinding.m;
import in.swiggy.android.dodineoutwidgets.databinding.p;
import in.swiggy.android.dodineoutwidgets.databinding.s;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    public static final void a(View view, h hVar, boolean z) {
        int iL;
        ViewGroup.LayoutParams layoutParams;
        int iIntValue;
        if (hVar == null) {
            return;
        }
        String str = hVar.f46919c;
        CornerRadius cornerRadius = hVar.f46920d;
        boolean z2 = true;
        boolean z3 = false;
        if (!StringsKt.T(str) || cornerRadius != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (in.swiggy.android.dlsutils.e.i(str)) {
                Context context = view.getContext();
                context.getClass();
                iL = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dlsutils.e.f(str, "button_background_primary"));
            } else {
                iL = l(str);
            }
            gradientDrawable.setColor(iL);
            if (cornerRadius != null) {
                float f2 = view.getResources().getDisplayMetrics().density;
                gradientDrawable.setCornerRadii(new float[]{cornerRadius.getTopLeft() * f2, cornerRadius.getTopLeft() * f2, cornerRadius.getTopRight() * f2, cornerRadius.getTopRight() * f2, cornerRadius.getBottomRight() * f2, cornerRadius.getBottomRight() * f2, cornerRadius.getBottomLeft() * f2, cornerRadius.getBottomLeft() * f2});
            }
            view.setBackground(gradientDrawable);
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.g gVar = hVar.f46921e;
        if (gVar != null) {
            view.setPadding(gVar.f46915a, gVar.b, gVar.f46916c, gVar.f46917d);
        }
        if (!z || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        int i2 = hVar.f46918a;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null && layoutParams.width != (iIntValue = numValueOf.intValue())) {
            layoutParams.width = iIntValue;
            z3 = true;
        }
        int i3 = hVar.b;
        Integer numValueOf2 = i3 > 0 ? Integer.valueOf(i3) : null;
        if (numValueOf2 != null) {
            int iIntValue2 = numValueOf2.intValue();
            if (layoutParams.height != iIntValue2) {
                layoutParams.height = iIntValue2;
            } else {
                z2 = z3;
            }
            z3 = z2;
        }
        if (z3) {
            view.setLayoutParams(layoutParams);
        }
    }

    public static final void b(View view, Integer num, Integer num2) {
        ViewGroup.LayoutParams layoutParams;
        view.getClass();
        if (num.intValue() <= 0) {
            num = null;
        }
        if (num2.intValue() <= 0) {
            num2 = null;
        }
        if ((num == null && num2 == null) || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        int iIntValue = num != null ? num.intValue() : layoutParams.width;
        int iIntValue2 = num2 != null ? num2.intValue() : layoutParams.height;
        if (layoutParams.width == iIntValue && layoutParams.height == iIntValue2) {
            return;
        }
        layoutParams.width = iIntValue;
        layoutParams.height = iIntValue2;
        view.setLayoutParams(layoutParams);
    }

    public static final void c(View view, Integer num) {
        view.getClass();
        if (num.intValue() < 0) {
            num = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams == null || marginLayoutParams.topMargin == iIntValue) {
                return;
            }
            marginLayoutParams.topMargin = iIntValue;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static final void d(View view, o oVar) {
        view.getClass();
        if (oVar == null) {
            return;
        }
        m(view, new DineoutRestaurantCollectionBindingAdaptersKt$bindDineoutLuxeOneShotImpression$1(0, oVar, o.class, "onImpression", "onImpression()V", 0));
    }

    public static final void e(LinearLayout linearLayout, ArrayList arrayList) {
        linearLayout.getClass();
        linearLayout.removeAllViews();
        List list = arrayList == null ? EmptyList.f87280a : arrayList;
        int iK = linearLayout.getResources().getDisplayMetrics().widthPixels - k(linearLayout, 60);
        if (iK < 1) {
            iK = 1;
        }
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.a aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.a) obj;
            m mVar = (m) androidx.databinding.h.d(LayoutInflater.from(linearLayout.getContext()), in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_collection_card_item, linearLayout, false, null);
            mVar.Z(aVar);
            View view = mVar.f10142e;
            mVar.j();
            int i4 = aVar.f46890e.f46918a;
            Integer numValueOf = Integer.valueOf(i4);
            if (i4 <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : iK;
            int i5 = aVar.f46890e.b;
            Integer numValueOf2 = i5 > 0 ? Integer.valueOf(i5) : null;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iIntValue, numValueOf2 != null ? numValueOf2.intValue() : k(linearLayout, 376));
            layoutParams.setMarginEnd(i2 != a0.i(list) ? k(linearLayout, aVar.f46891f) : 0);
            layoutParams.topMargin = k(linearLayout, 0);
            layoutParams.bottomMargin = k(linearLayout, 0);
            view.setLayoutParams(layoutParams);
            linearLayout.addView(view);
            m(view, new DineoutRestaurantCollectionBindingAdaptersKt$bindDineoutRestaurantCollectionCards$1$4(0, aVar, in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.a.class, "onImpression", "onImpression()V", 0));
            i2 = i3;
        }
    }

    public static final void f(LinearLayout linearLayout, ArrayList arrayList, Integer num) {
        View view;
        linearLayout.getClass();
        linearLayout.removeAllViews();
        List list = arrayList;
        if (arrayList == null) {
            list = EmptyList.f87280a;
        }
        if (num.intValue() <= 0) {
            num = null;
        }
        int iK = k(linearLayout, num != null ? num.intValue() : 20);
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.f fVar = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.f) obj;
            if (fVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.e) {
                s sVar = (s) androidx.databinding.h.d(LayoutInflater.from(linearLayout.getContext()), in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_small_flat_tile, linearLayout, false, null);
                in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.e eVar = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.e) fVar;
                sVar.Z(eVar.f46913a);
                sVar.j();
                view = sVar.f10142e;
                view.getClass();
                a(view, eVar.b, false);
            } else if (fVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.c) {
                p pVar = (p) androidx.databinding.h.d(LayoutInflater.from(linearLayout.getContext()), in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_horizontal_tile, linearLayout, false, null);
                in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.c cVar = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.c) fVar;
                pVar.a0(cVar.f46908a);
                pVar.Z(cVar.b);
                pVar.j();
                view = pVar.f10142e;
            } else {
                if (!(fVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.d)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                k kVar = (k) androidx.databinding.h.d(LayoutInflater.from(linearLayout.getContext()), in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_big_tile, linearLayout, false, null);
                in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.d dVar = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.d) fVar;
                kVar.c0(dVar.f46910a);
                kVar.a0(dVar.b);
                kVar.Z(dVar.f46911c);
                kVar.j();
                view = kVar.f10142e;
            }
            view.getClass();
            h hVarS0 = fVar.S0();
            int i4 = hVarS0.f46918a;
            Integer numValueOf = Integer.valueOf(i4);
            if (i4 <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
            int i5 = hVarS0.b;
            Integer numValueOf2 = Integer.valueOf(i5);
            if (i5 <= 0) {
                numValueOf2 = null;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iIntValue, numValueOf2 != null ? numValueOf2.intValue() : -2);
            layoutParams.bottomMargin = i2 == a0.i(list) ? 0 : iK;
            view.setLayoutParams(layoutParams);
            linearLayout.addView(view);
            m(view, new DineoutRestaurantCollectionBindingAdaptersKt$bindDineoutRestaurantCollectionItems$1$4(0, fVar, in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.f.class, "onImpression", "onImpression()V", 0));
            i2 = i3;
        }
    }

    public static final void g(LottieAnimationView lottieAnimationView, t tVar) {
        androidx.browser.customtabs.d dVar;
        lottieAnimationView.getClass();
        Object tag = lottieAnimationView.getTag(-998899);
        d dVar2 = tag instanceof d ? (d) tag : null;
        if (dVar2 == null || dVar2.b != tVar) {
            if (dVar2 != null && (dVar = dVar2.f46539c) != null && dVar.b) {
                dVar.b = false;
                ((ObservableBoolean) dVar.f896c).y3((androidx.databinding.b) dVar.f899f);
                ((DineoutRestaurantSmallTileBindingAdaptersKt$bindDineoutSmallTileFav$stateBinding$2) ((Function0) dVar.f898e)).invoke();
            }
            in.swiggy.dls.componentkit.util.b bVar = dVar2 != null ? dVar2.f46538a : new in.swiggy.dls.componentkit.util.b(lottieAnimationView);
            if ((tVar != null ? tVar.f47007g : null) == null) {
                lottieAnimationView.setVisibility(8);
                lottieAnimationView.setTag(-998899, new d(bVar, tVar, null));
                return;
            }
            lottieAnimationView.setVisibility(0);
            ObservableBoolean observableBoolean = tVar.f47006f;
            in.swiggy.android.dls.c cVar = new in.swiggy.android.dls.c(observableBoolean.b, tVar.f47005e, new in.swiggy.android.dochatbot.viewmodels.f(16), new in.swiggy.android.discovery.utils.cache.c(2));
            bVar.f(lottieAnimationView.getElevation(), cVar);
            in.swiggy.android.dls.span.d dVar3 = new in.swiggy.android.dls.span.d(5, bVar, cVar);
            androidx.browser.customtabs.d dVar4 = new androidx.browser.customtabs.d(observableBoolean, dVar3, new DineoutRestaurantSmallTileBindingAdaptersKt$bindDineoutSmallTileFav$stateBinding$2(0, bVar, in.swiggy.dls.componentkit.util.b.class, "cancelAnimationForRebind", "cancelAnimationForRebind()V", 0));
            lottieAnimationView.setTag(-998899, new d(bVar, tVar, dVar4));
            if (dVar4.b) {
                return;
            }
            dVar4.b = true;
            dVar3.invoke(Boolean.valueOf(observableBoolean.b));
            observableBoolean.z((androidx.databinding.b) dVar4.f899f);
        }
    }

    public static final void h(MaterialCardView materialCardView, CornerRadius cornerRadius) {
        materialCardView.getClass();
        float f2 = materialCardView.getResources().getDisplayMetrics().density;
        com.google.android.material.shape.m mVarE = materialCardView.getShapeAppearanceModel().e();
        float bottomLeft = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        mVarE.h((cornerRadius != null ? cornerRadius.getTopLeft() : 0.0f) * f2);
        mVarE.j((cornerRadius != null ? cornerRadius.getTopRight() : 0.0f) * f2, 0);
        mVarE.f((cornerRadius != null ? cornerRadius.getBottomRight() : 0.0f) * f2);
        if (cornerRadius != null) {
            bottomLeft = cornerRadius.getBottomLeft();
        }
        mVarE.d(f2 * bottomLeft);
        materialCardView.setShapeAppearanceModel(mVarE.a());
    }

    public static final void i(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams;
        view.getClass();
        if (i2 <= 0 || i3 <= 0 || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        if (layoutParams.width == i2 && layoutParams.height == i3) {
            return;
        }
        layoutParams.width = i2;
        layoutParams.height = i3;
        view.setLayoutParams(layoutParams);
    }

    public static final com.google.android.material.shape.o j(float f2) {
        l lVar = new l();
        l lVar2 = new l();
        l lVar3 = new l();
        l lVar4 = new l();
        com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(f2);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(f2);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.o oVar = new com.google.android.material.shape.o();
        oVar.f22339a = lVar;
        oVar.b = lVar2;
        oVar.f22340c = lVar3;
        oVar.f22341d = lVar4;
        oVar.f22342e = aVar;
        oVar.f22343f = aVar2;
        oVar.f22344g = aVar4;
        oVar.f22345h = aVar3;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = eVar3;
        oVar.f22349l = eVar4;
        return oVar;
    }

    public static final int k(View view, int i2) {
        return (int) (i2 * view.getResources().getDisplayMetrics().density);
    }

    public static final int l(String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = Integer.valueOf(Color.parseColor(str));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = 0;
        }
        return ((Number) failure).intValue();
    }

    public static final void m(View view, Function0 function0) {
        b bVar = new b(view, function0);
        view.addOnAttachStateChangeListener(bVar);
        if (view.isAttachedToWindow()) {
            bVar.b();
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            ViewTreeObserver viewTreeObserver2 = null;
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(bVar);
                viewTreeObserver.addOnScrollChangedListener(bVar);
                viewTreeObserver2 = viewTreeObserver;
            }
            bVar.f46536c = viewTreeObserver2;
        }
        view.post(new in.swiggy.android.commonsui.swipeslider.e(bVar, 14));
    }
}
