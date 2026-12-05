package in.swiggy.android.widget.restaurant.card.compose;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.y2;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.BuyDealTncWidget;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.metadata.RoomDbEventMetadataTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import okhttp3.CertificatePinner;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class r1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77088a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f77089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f77090d;

    public /* synthetic */ r1(int i2, Object obj, Object obj2, Object obj3) {
        this.f77088a = i2;
        this.b = obj;
        this.f77089c = obj2;
        this.f77090d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fFloatValue;
        int i2 = this.f77088a;
        float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Object obj = this.f77090d;
        Object obj2 = this.f77089c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, Haptic.Weak);
                ((in.swiggy.android.widget.compose.kit.y) obj2).f69998a.invoke(new f1(((x1) obj).f77143c));
                return Unit.f87273a;
            case 1:
                androidx.compose.foundation.lazy.d0 d0Var = (androidx.compose.foundation.lazy.d0) obj2;
                List list = (List) obj;
                if (!((Boolean) ((y2) obj3).getValue()).booleanValue()) {
                    return null;
                }
                androidx.compose.foundation.lazy.u uVarI = d0Var.i();
                List list2 = uVarI.f4270k;
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list2) {
                    androidx.compose.foundation.lazy.v vVar = (androidx.compose.foundation.lazy.v) obj4;
                    int i3 = vVar.o;
                    if (i3 >= uVarI.f4271l && i3 + vVar.p <= uVarI.f4272m) {
                        arrayList.add(obj4);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    in.swiggy.android.widget.rig.compose.j1 j1Var = (in.swiggy.android.widget.rig.compose.j1) CollectionsKt.W(((androidx.compose.foundation.lazy.v) it.next()).f4273a, list);
                    if (j1Var != null) {
                        arrayList2.add(j1Var);
                    }
                }
                return new in.swiggy.android.widget.rig.compose.b1(arrayList2, d0Var.f3764j.a());
            case 2:
                in.swiggy.android.widget.rxcards.viewmodels.item.d dVar = (in.swiggy.android.widget.rxcards.viewmodels.item.d) obj3;
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) obj2;
                ObservableBoolean observableBoolean = dVar.O2;
                RestaurantEntity restaurantEntity = dVar.e1;
                String str = restaurantEntity.getData().mId;
                str.getClass();
                return new in.swiggy.android.rx.favorite.usecase.c(observableBoolean, str, dVar.Y1, dVar.W1, aVar, dVar.X1, dVar.Z1, new androidx.compose.foundation.lazy.layout.r1(dVar.P2, dVar.Q2, (in.swiggy.android.mvvm.services.k) obj), null, new in.swiggy.android.widget.menu.filter.badge.compose.b(12, dVar, aVar), restaurantEntity.getData().mName, 256);
            case 3:
                return Boolean.valueOf(!((Ref$BooleanRef) obj3).f87424a && ((Boolean) ((in.swiggy.android.widget.compose.kit.h) obj2).f69887l.invoke()).booleanValue() && ((in.swiggy.android.widget.unserviceable.restaurant.compose.factory.b) obj).f78963d.a());
            case 4:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.dls.componentkit.orderitemcard.models.k) obj).f81397m.invoke();
                return Unit.f87273a;
            case 5:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.dls.componentkit.orderitemcard.models.b) obj).f81370g.invoke();
                return Unit.f87273a;
            case 6:
                in.swiggy.dls.common_component_kit.model.f fVar = (in.swiggy.dls.common_component_kit.model.f) obj3;
                int i4 = BuyDealTncWidget.f82600c;
                fVar.f79637d = !fVar.f79637d;
                ((BuyDealTncWidget) obj2).l((in.swiggy.dls.common_component_kit.model.f) obj);
                Function1 function1 = fVar.f79638e;
                if (function1 == null) {
                    return null;
                }
                function1.invoke(Boolean.valueOf(fVar.f79637d));
                return Unit.f87273a;
            case 7:
                ((androidx.compose.ui.hapticfeedback.c) ((androidx.compose.ui.hapticfeedback.a) obj3)).a(3);
                ((androidx.compose.runtime.h1) obj).setValue(Boolean.TRUE);
                ((Function0) obj2).invoke();
                return Unit.f87273a;
            case 8:
                in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar2 = (in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a) obj3;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj2;
                u2 u2Var = (u2) obj;
                float f2 = aVar2.f82881a;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !in.swiggy.dls.do_component_kit.floatingProgressWidget.ui.e.c(h1Var)) {
                    float fI = ((f2 * 1000.0f) - u2Var.i()) / 1000.0f;
                    Float f3 = aVar2.f82892m;
                    int i5 = aVar2.b;
                    int i6 = aVar2.f82882c;
                    if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        float fC2 = kotlin.ranges.r.c(i5 / 100.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        float fC3 = kotlin.ranges.r.c(i6 / 100.0f, fC2, 1.0f);
                        if (f3 == null) {
                            fFloatValue = 0.0f;
                        } else {
                            Float f4 = f3.floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f3 : null;
                            if (f4 != null) {
                                fFloatValue = f4.floatValue();
                            } else {
                                fFloatValue = 0.0f;
                            }
                        }
                        if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fC = kotlin.ranges.r.c(fI / f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * fC3;
                        } else if (fI < fFloatValue) {
                            fC = (fI / fFloatValue) * fC2;
                        } else {
                            float f5 = f2 - fFloatValue;
                            if (f5 < 0.001f) {
                                f5 = 0.001f;
                            }
                            float f6 = fI - fFloatValue;
                            if (f6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                f6 = 0.0f;
                            }
                            fC = androidx.appcompat.widget.a1.a(fC3, fC2, kotlin.ranges.r.c(f6 / f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), fC2);
                        }
                    }
                }
                return Float.valueOf(fC);
            case 9:
                InstamartCartCroutonV2 instamartCartCroutonV2 = (InstamartCartCroutonV2) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                instamartCartCroutonV2.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.f83622f.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(1.0f);
                for (FrameLayout frameLayout2 : (List) obj) {
                    frameLayout2.getClass();
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(frameLayout2, 8, false);
                    instamartCartCroutonV2.n.remove(frameLayout2);
                    ViewParent parent = frameLayout2.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(frameLayout2);
                    }
                }
                return Unit.f87273a;
            case 10:
                in.swiggy.grouporder.k kVar = (in.swiggy.grouporder.k) obj3;
                String str2 = (String) obj2;
                Boolean bool = (Boolean) obj;
                in.swiggy.grouporder.analytics.a aVar3 = kVar.f84520i;
                in.swiggy.grouporder.m mVar = kVar.f84518g;
                String str3 = mVar.s;
                if (str3 == null) {
                    str3 = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                aVar3.e(str3, str2);
                if (Intrinsics.e(bool, Boolean.TRUE)) {
                    String str4 = mVar.s;
                    String str5 = str4 != null ? str4 : "";
                    in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.f84381a;
                    aVar4.d(aVar4.i("menu", "click-host-end-grp-cart-half-card", "go-back", "-", in.swiggy.grouporder.analytics.a.b(aVar3, str5), aVar3.c()));
                }
                kVar.L3();
                return Unit.f87273a;
            case 11:
                RoomDbEventMetadataTracker roomDbEventMetadataTracker = (RoomDbEventMetadataTracker) obj3;
                MetaStore metaStore = (MetaStore) obj;
                long jLongValue = ((Number) roomDbEventMetadataTracker.f85589d.invoke()).longValue();
                Iterator it2 = CollectionsKt.M((List) obj2, 500).iterator();
                while (it2.hasNext()) {
                    metaStore.metaDao(roomDbEventMetadataTracker.b).c(jLongValue, (List) it2.next());
                }
                return Unit.f87273a;
            default:
                return CertificatePinner.check$lambda$0((CertificatePinner) obj3, (List) obj2, (String) obj);
        }
    }
}
