package in.swiggy.android.compose.screen.host;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class qa implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35476a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35479e;

    public /* synthetic */ qa(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.f35476a = i2;
        this.f35477c = obj;
        this.f35478d = obj2;
        this.f35479e = obj3;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer numValueOf;
        int iIntValue;
        int i2 = this.f35476a;
        boolean zBooleanValue = false;
        zBooleanValue = false;
        char c2 = 1;
        Boolean boolValueOf = null;
        boolean z = this.b;
        Object obj = this.f35479e;
        Object obj2 = this.f35478d;
        Object obj3 = this.f35477c;
        switch (i2) {
            case 0:
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj;
                Float f2 = z ? (Float) ((androidx.compose.runtime.h1) obj3).getValue() : (Float) ((androidx.compose.runtime.h1) obj2).getValue();
                if (f2 != null) {
                    float fFloatValue = f2.floatValue();
                    Float f3 = (Float) h1Var.getValue();
                    if (f3 != null) {
                        boolValueOf = Boolean.valueOf(fFloatValue <= f3.floatValue());
                    }
                    if (boolValueOf != null) {
                        zBooleanValue = boolValueOf.booleanValue();
                    }
                }
                return Boolean.valueOf(zBooleanValue);
            case 1:
                in.swiggy.android.feature.home.c cVar = (in.swiggy.android.feature.home.c) obj3;
                in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.f) obj2;
                BusinessLine businessLine = (BusinessLine) obj;
                cVar.getClass();
                businessLine.getClass();
                MutableLiveData mutableLiveData = cVar.f49030f;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.d(fVar, businessLine, z)));
                }
                return Unit.f87273a;
            case 2:
                ((in.swiggy.android.dls.compose.filterchip.model.d) obj3).f44276e.invoke(Boolean.valueOf(!z));
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj2, (Haptic) obj);
                return Unit.f87273a;
            case 3:
                androidx.compose.animation.core.n0 n0Var = (androidx.compose.animation.core.n0) obj3;
                Function0 function0 = (Function0) obj2;
                Function0 function1 = (Function0) obj;
                if (!z) {
                    function1.invoke();
                } else if (((Boolean) ((androidx.compose.runtime.w2) n0Var.f2600d).getValue()).booleanValue()) {
                    function0.invoke();
                    n0Var.x(Boolean.FALSE);
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.instamart.discovery.landing.compose.screen.x1 x1Var = (in.swiggy.android.instamart.discovery.landing.compose.screen.x1) obj3;
                List list = (List) obj;
                boolean zA = ((androidx.compose.foundation.lazy.grid.y) obj2).f3886h.a();
                if (x1Var instanceof in.swiggy.android.instamart.discovery.landing.compose.screen.u1) {
                    return "error";
                }
                if (z) {
                    return "pull_refresh";
                }
                if (x1Var instanceof in.swiggy.android.instamart.discovery.landing.compose.screen.v1) {
                    return "shimmer";
                }
                if (zA) {
                    return "scrolling";
                }
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.pagination.compose.h) {
                            return "pagination";
                        }
                    }
                }
                return (!(x1Var instanceof in.swiggy.android.instamart.discovery.landing.compose.screen.w1) || list.isEmpty()) ? "launch" : FirebaseAnalytics.Param.CONTENT;
            default:
                final CroutonView croutonView = (CroutonView) obj3;
                final in.swiggy.dls.componentkit.basecrouton.models.h hVar = (in.swiggy.dls.componentkit.basecrouton.models.h) obj2;
                FrameLayout frameLayout = (FrameLayout) obj;
                int i3 = CroutonView.f80181i;
                if (!croutonView.o(hVar)) {
                    return Unit.f87273a;
                }
                int width = frameLayout.getWidth();
                Integer numValueOf2 = Integer.valueOf(width);
                if (width <= 0) {
                    numValueOf2 = null;
                }
                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : croutonView.getResources().getDisplayMetrics().widthPixels;
                Float f4 = hVar.f80028d;
                String str = hVar.b;
                in.swiggy.android.dls.imageloading.a aVar = hVar.f80027c;
                if (f4 == null) {
                    numValueOf = null;
                } else {
                    if (f4.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f4 = null;
                    }
                    if (f4 != null) {
                        numValueOf = Integer.valueOf(kotlin.math.c.b(iIntValue2 / f4.floatValue()));
                    } else {
                        numValueOf = null;
                    }
                }
                if (numValueOf != null) {
                    int iIntValue3 = numValueOf.intValue();
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    if (layoutParams == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        return null;
                    }
                    androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
                    ((ViewGroup.MarginLayoutParams) eVar).height = iIntValue3;
                    frameLayout.setLayoutParams(eVar);
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    int height = frameLayout.getHeight();
                    Integer numValueOf3 = height > 0 ? Integer.valueOf(height) : null;
                    iIntValue = numValueOf3 != null ? numValueOf3.intValue() : iIntValue2 / 2;
                }
                if (z) {
                    aVar.b.R(aVar.f45171a.b(iIntValue, iIntValue2, str), new in.swiggy.android.track.views.c(croutonView, hVar, croutonView.f80185e.f80499d));
                } else {
                    com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(croutonView.getContext(), str);
                    final int i4 = zBooleanValue ? 1 : 0;
                    d0VarK.b(new com.airbnb.lottie.z() { // from class: in.swiggy.dls.componentkit.basecrouton.ui.e
                        @Override // com.airbnb.lottie.z
                        public final void onResult(Object obj4) throws JSONException {
                            int i5 = i4;
                            in.swiggy.dls.componentkit.basecrouton.models.h hVar2 = hVar;
                            CroutonView croutonView2 = croutonView;
                            switch (i5) {
                                case 0:
                                    com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj4;
                                    boolean z2 = croutonView2.f80183c;
                                    in.swiggy.dls.componentkit.databinding.h hVar3 = croutonView2.f80185e;
                                    if (z2 && croutonView2.o(hVar2)) {
                                        hVar3.f80500e.setComposition(jVar);
                                        hVar3.f80500e.j();
                                        if (croutonView2.o(hVar2)) {
                                            in.swiggy.android.foodcartcommons.services.c.a0(hVar3.f80498c, hVar2.f80031g);
                                            in.swiggy.android.foodcartcommons.services.c.Z(hVar3.f80498c, true);
                                        }
                                        hVar2.f80032h.invoke();
                                        break;
                                    }
                                    break;
                                default:
                                    int i6 = CroutonView.f80181i;
                                    if (croutonView2.o(hVar2)) {
                                        croutonView2.n();
                                    }
                                    break;
                            }
                        }
                    });
                    final char c3 = c2 == true ? 1 : 0;
                    d0VarK.a(new com.airbnb.lottie.z() { // from class: in.swiggy.dls.componentkit.basecrouton.ui.e
                        @Override // com.airbnb.lottie.z
                        public final void onResult(Object obj4) throws JSONException {
                            int i5 = c3;
                            in.swiggy.dls.componentkit.basecrouton.models.h hVar2 = hVar;
                            CroutonView croutonView2 = croutonView;
                            switch (i5) {
                                case 0:
                                    com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj4;
                                    boolean z2 = croutonView2.f80183c;
                                    in.swiggy.dls.componentkit.databinding.h hVar3 = croutonView2.f80185e;
                                    if (z2 && croutonView2.o(hVar2)) {
                                        hVar3.f80500e.setComposition(jVar);
                                        hVar3.f80500e.j();
                                        if (croutonView2.o(hVar2)) {
                                            in.swiggy.android.foodcartcommons.services.c.a0(hVar3.f80498c, hVar2.f80031g);
                                            in.swiggy.android.foodcartcommons.services.c.Z(hVar3.f80498c, true);
                                        }
                                        hVar2.f80032h.invoke();
                                        break;
                                    }
                                    break;
                                default:
                                    int i6 = CroutonView.f80181i;
                                    if (croutonView2.o(hVar2)) {
                                        croutonView2.n();
                                    }
                                    break;
                            }
                        }
                    });
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ qa(Object obj, boolean z, Object obj2, Object obj3, int i2) {
        this.f35476a = i2;
        this.f35477c = obj;
        this.b = z;
        this.f35478d = obj2;
        this.f35479e = obj3;
    }

    public /* synthetic */ qa(boolean z, Object obj, Object obj2, Object obj3, int i2) {
        this.f35476a = i2;
        this.b = z;
        this.f35477c = obj;
        this.f35478d = obj2;
        this.f35479e = obj3;
    }
}
