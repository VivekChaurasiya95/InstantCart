package in.swiggy.address.formV2.ui;

import android.content.res.Resources;
import androidx.compose.animation.core.j0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28245a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f28250g;

    public /* synthetic */ f(h1 h1Var, e1 e1Var, Function0 function0, Function2 function2, Function1 function1, Function0 function3, int i2) {
        this.f28245a = 4;
        this.b = h1Var;
        this.f28249f = e1Var;
        this.f28247d = function0;
        this.f28248e = function2;
        this.f28246c = function1;
        this.f28250g = function3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.mvvm.base.a aVarB;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVarA;
        int i2 = this.f28245a;
        Object obj3 = this.f28250g;
        Object obj4 = this.f28248e;
        Object obj5 = this.f28247d;
        Object obj6 = this.f28246c;
        Object obj7 = this.b;
        Object obj8 = this.f28249f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                h.b((androidx.compose.ui.q) obj7, (in.swiggy.address.formV2.statemanagers.c) obj8, (Function1) obj6, (Function1) obj5, (Function1) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.address.formV2.ui.common.e.c((androidx.compose.ui.q) obj7, (in.swiggy.address.formV2.statemanagers.common.a) obj8, (in.swiggy.android.dls.compose.inputfield.model.p) obj3, (Function1) obj6, (Function1) obj5, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.b.i((androidx.compose.ui.q) obj7, (androidx.compose.ui.q) obj8, (VoiceRecordingState) obj5, (in.swiggy.address.formV2.statemanagers.common.e0) obj4, (String) obj3, (Function1) obj6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.print.composable.q.c((in.swiggy.android.compose.instamart.print.viewmodel.a) obj7, (in.swiggy.android.commons.utils.a) obj8, (Function0) obj4, (Function0) obj3, (Function1) obj6, (Function1) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.c((h1) obj7, (e1) obj8, (Function0) obj5, (Function2) obj4, (Function1) obj6, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.v((h1) obj8, (androidx.compose.ui.q) obj7, (h1) obj6, (h1) obj5, (String) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.shoppingList.ui.b.f((androidx.compose.ui.q) obj7, (List) obj8, (Function2) obj4, (Function1) obj6, (Function1) obj5, (in.swiggy.android.composer.feature.shoppingList.data.a) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(3505));
                return Unit.f87273a;
            case 7:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj7;
                in.swiggy.android.composer.feature.shoppingList.data.c cVar = (in.swiggy.android.composer.feature.shoppingList.data.c) obj8;
                Resources resources = (Resources) obj6;
                in.swiggy.android.composer.feature.shoppingList.data.a aVar = (in.swiggy.android.composer.feature.shoppingList.data.a) obj5;
                y2 y2Var = (y2) obj4;
                androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarW = n2.w(nVar, fVar, 2);
                    long j2 = androidx.compose.ui.graphics.a0.f7014j;
                    com.google.android.gms.dynamite.f.c0(i0Var).getClass();
                    androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarW, j2, androidx.compose.foundation.shape.g.b(24.0f));
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                    com.google.android.gms.dynamite.f.c0(i0Var).getClass();
                    com.google.android.gms.dynamite.f.c0(i0Var).getClass();
                    androidx.compose.ui.q qVarE = androidx.compose.ui.draw.n.e(qVarO, 10.0f, androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3), false, 0L, 0L, 28);
                    int size = snapshotStateList.size();
                    boolean zI = i0Var.i(cVar);
                    Object objU = i0Var.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new in.swiggy.android.composer.feature.shoppingList.ui.e(cVar, 1);
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.composer.feature.shoppingList.ui.b.a(qVarE, size, null, (Function0) objU, i0Var, 0, 4);
                    Object objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new l0(22, y2Var, snapshotStateList);
                        i0Var.t0(objU2);
                    }
                    in.swiggy.android.composer.feature.shoppingList.ui.b.b(snapshotStateList, (Function1) objU2, i0Var, 54);
                    r1 r1Var = new r1(1.0f, true);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, r1Var);
                    Object objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new in.swiggy.android.commonsui.ui.view.quickfilter.d(snapshotStateList, 25);
                        i0Var.t0(objU3);
                    }
                    Function2 function6 = (Function2) objU3;
                    Object objU4 = i0Var.U();
                    if (objU4 == w0Var) {
                        objU4 = new in.swiggy.android.commonsui.ui.arch.c(snapshotStateList, 18);
                        i0Var.t0(objU4);
                    }
                    Function1 function7 = (Function1) objU4;
                    boolean zI2 = i0Var.i(resources) | i0Var.i(cVar);
                    Object objU5 = i0Var.U();
                    if (zI2 || objU5 == w0Var) {
                        objU5 = new androidx.compose.foundation.i(23, y2Var, resources, cVar);
                        i0Var.t0(objU5);
                    }
                    in.swiggy.android.composer.feature.shoppingList.ui.b.f(qVarM, snapshotStateList, function6, function7, (Function1) objU5, aVar, i0Var, 3504);
                    androidx.compose.ui.q qVarE2 = androidx.compose.ui.draw.n.e(n2.e(nVar, 1.0f), 10.0f, null, false, 0L, 0L, 30);
                    long j3 = androidx.compose.ui.graphics.a0.f7009e;
                    com.google.android.gms.dynamite.f.c0(i0Var).getClass();
                    com.google.android.gms.dynamite.f.c0(i0Var).getClass();
                    androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(qVarE2, j3, androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12));
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.ui.q qVarK = z2.k(androidx.compose.foundation.layout.k.k(qVarD3, 16.0f));
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarK);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
                    in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
                    in.swiggy.android.dls.compose.superbutton.f fVar2 = ((Number) y2Var.getValue()).intValue() > 0 ? in.swiggy.android.dls.compose.superbutton.e.f44492a : in.swiggy.android.dls.compose.superbutton.d.f44487a;
                    ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                    String string = resources.getString(in.swiggy.android.composer.d.lets_build_cart);
                    string.getClass();
                    boolean zI3 = i0Var.i(jVar) | i0Var.i(cVar) | i0Var.i(aVar);
                    Object objU6 = i0Var.U();
                    if (zI3 || objU6 == w0Var) {
                        j0 j0Var = new j0(jVar, snapshotStateList, cVar, aVar, 20);
                        i0Var.t0(j0Var);
                        objU6 = j0Var;
                    }
                    in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, fVar2, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, string, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU6, 1792), in.swiggy.android.composer.utils.a.d(nVar, "shopping_list_lets_build_cart"), null, null, null, null, i0Var, 0, 60);
                    i0Var.s(true);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 8:
                ArrayList arrayList = (ArrayList) obj7;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj8;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) obj6;
                Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) obj5;
                Ref$ObjectRef ref$ObjectRef4 = (Ref$ObjectRef) obj4;
                AddressFragment addressFragment = (AddressFragment) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i3 = AddressFragment.C0;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.dodineoutwidgets.di.a.a(CollectionsKt.E0(arrayList), (in.swiggy.android.composer.feature.manageAddress.state.f) ref$ObjectRef.f87429a, (in.swiggy.android.composer.feature.manageAddress.state.e) ref$ObjectRef2.f87429a, (in.swiggy.android.composer.feature.manageAddress.state.g) ref$ObjectRef3.f87429a, (in.swiggy.android.composer.feature.manageAddress.state.a) ref$ObjectRef4.f87429a, coil3.network.g.N(((in.swiggy.android.mvvm.viewmodels.account.i) addressFragment.u1()).c1, i0Var2), coil3.network.g.N(((in.swiggy.android.mvvm.viewmodels.account.i) addressFragment.u1()).g1, i0Var2), coil3.network.g.N(((in.swiggy.android.mvvm.viewmodels.account.i) addressFragment.u1()).T, i0Var2), coil3.network.g.N(((in.swiggy.android.mvvm.viewmodels.account.i) addressFragment.u1()).x1, i0Var2), new in.swiggy.android.composer.feature.manageAddress.state.d(in.swiggy.android.commonapp.g.empty_search_address, in.swiggy.android.commonapp.m.empty_search_address_title, in.swiggy.android.commonapp.m.empty_search_address_description), coil3.network.g.O(((in.swiggy.android.mvvm.viewmodels.account.i) addressFragment.u1()).A1, Boolean.FALSE, i0Var2, 48), i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 9:
                RestaurantEntity restaurantEntity = (RestaurantEntity) obj7;
                in.swiggy.android.menupage.factories.f fVar3 = (in.swiggy.android.menupage.factories.f) obj8;
                in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) obj6;
                List list = (List) obj5;
                HashMap map = (HashMap) obj4;
                BusinessLine businessLine = (BusinessLine) obj3;
                int iIntValue3 = ((Integer) obj).intValue();
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                listingCardEntity.getClass();
                if (restaurantEntity != null) {
                    fVar3.f56265e.getClass();
                    if (listingCardEntity instanceof MenuItemEntity) {
                        ((MenuItemEntity) listingCardEntity).getData().setRestaurant(restaurantEntity.getData());
                    }
                }
                in.swiggy.android.menupage.factories.providers.a aVar2 = fVar3.b;
                AnalyticsData analyticsData = eVar.getAnalyticsData();
                String context = analyticsData != null ? analyticsData.getContext() : null;
                in.swiggy.android.tejas.feature.menu.nestedCategory.model.c cVarE = eVar.b().e();
                ListingCardEntity listingCardEntityB = aVar2.b(listingCardEntity, context, (cVarE == null || (bVarA = cVarE.a()) == null) ? null : bVarA.f(), iIntValue3);
                if (listingCardEntityB == null || (aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(fVar3.f56266f, list.size(), listingCardEntityB, list, map, businessLine, null, null, 96)) == null) {
                    return null;
                }
                return aVarB;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.t.h((in.swiggy.android.widget.grid.dish.first.compose.kit.m) obj8, (androidx.compose.ui.q) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ f(androidx.compose.ui.q qVar, androidx.compose.ui.q qVar2, VoiceRecordingState voiceRecordingState, in.swiggy.address.formV2.statemanagers.common.e0 e0Var, String str, Function1 function1, int i2) {
        this.f28245a = 2;
        this.b = qVar;
        this.f28249f = qVar2;
        this.f28247d = voiceRecordingState;
        this.f28248e = e0Var;
        this.f28250g = str;
        this.f28246c = function1;
    }

    public /* synthetic */ f(androidx.compose.ui.q qVar, in.swiggy.address.formV2.statemanagers.c cVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, int i2) {
        this.f28245a = 0;
        this.b = qVar;
        this.f28249f = cVar;
        this.f28246c = function1;
        this.f28247d = function2;
        this.f28248e = function3;
        this.f28250g = function4;
    }

    public /* synthetic */ f(androidx.compose.ui.q qVar, in.swiggy.address.formV2.statemanagers.common.a aVar, in.swiggy.android.dls.compose.inputfield.model.p pVar, Function1 function1, Function1 function2, Function1 function3, int i2) {
        this.f28245a = 1;
        this.b = qVar;
        this.f28249f = aVar;
        this.f28250g = pVar;
        this.f28246c = function1;
        this.f28247d = function2;
        this.f28248e = function3;
    }

    public /* synthetic */ f(androidx.compose.ui.q qVar, List list, Function2 function2, Function1 function1, Function1 function3, in.swiggy.android.composer.feature.shoppingList.data.a aVar, int i2) {
        this.f28245a = 6;
        this.b = qVar;
        this.f28249f = list;
        this.f28248e = function2;
        this.f28246c = function1;
        this.f28247d = function3;
        this.f28250g = aVar;
    }

    public /* synthetic */ f(in.swiggy.android.compose.instamart.print.viewmodel.a aVar, in.swiggy.android.commons.utils.a aVar2, Function0 function0, Function0 function1, Function1 function2, Function1 function3, int i2) {
        this.f28245a = 3;
        this.b = aVar;
        this.f28249f = aVar2;
        this.f28248e = function0;
        this.f28250g = function1;
        this.f28246c = function2;
        this.f28247d = function3;
    }

    public /* synthetic */ f(Object obj, androidx.compose.ui.q qVar, Object obj2, Object obj3, Object obj4, Function0 function0, int i2, int i3) {
        this.f28245a = i3;
        this.f28249f = obj;
        this.b = qVar;
        this.f28246c = obj2;
        this.f28247d = obj3;
        this.f28248e = obj4;
        this.f28250g = function0;
    }

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i2) {
        this.f28245a = i2;
        this.b = obj;
        this.f28249f = obj2;
        this.f28246c = obj3;
        this.f28247d = obj4;
        this.f28248e = obj5;
        this.f28250g = obj6;
    }
}
