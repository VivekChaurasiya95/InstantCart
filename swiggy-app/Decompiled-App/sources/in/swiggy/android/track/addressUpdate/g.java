package in.swiggy.android.track.addressUpdate;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.z2;
import in.swiggy.address.ui.editaddressV2.n;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.swiggylynx.plugin.decx_chat.OrderType;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66181a;
    public final /* synthetic */ TrackAddressHalfCardFragment b;

    public /* synthetic */ g(TrackAddressHalfCardFragment trackAddressHalfCardFragment, int i2) {
        this.f66181a = i2;
        this.b = trackAddressHalfCardFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AppType appTypeA;
        AppType appTypeA2;
        int i2 = this.f66181a;
        final int i3 = 4;
        final TrackAddressHalfCardFragment trackAddressHalfCardFragment = this.b;
        final int i4 = 2;
        final int i5 = 0;
        final int i6 = 1;
        switch (i2) {
            case 0:
                boolean z = false;
                in.swiggy.android.commonapp.navigator.a aVar = trackAddressHalfCardFragment.X;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                in.swiggy.android.mxn_common.helpers.b bVar = TrackAddressHalfCardFragment.A0;
                if ((iIntValue & 3) != 2) {
                    z = true;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, z)) {
                    kotlin.reflect.k[] kVarArr = TrackAddressHalfCardFragment.C0;
                    OrderType orderType = (OrderType) aVar.getValue(trackAddressHalfCardFragment, kVarArr[4]);
                    BusinessLine businessLine = (orderType != null ? j.f66208a[orderType.ordinal()] : -1) == 1 ? BusinessLine.Instamart : null;
                    if (((OrderType) aVar.getValue(trackAddressHalfCardFragment, kVarArr[4])) == OrderType.Toing) {
                        appTypeA = AppType.Toing;
                    } else {
                        in.swiggy.android.commons.utils.a aVar2 = trackAddressHalfCardFragment.c0;
                        if (aVar2 == null) {
                            Intrinsics.l("appBuildDetails");
                            throw null;
                        }
                        appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar2).a();
                    }
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(businessLine, appTypeA, null, 28), androidx.compose.runtime.internal.g.d(1882243645, new g(trackAddressHalfCardFragment, 1), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                boolean z2 = false;
                in.swiggy.android.commonapp.navigator.a aVar3 = trackAddressHalfCardFragment.X;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                in.swiggy.android.mxn_common.helpers.b bVar2 = TrackAddressHalfCardFragment.A0;
                if ((iIntValue2 & 3) != 2) {
                    z2 = true;
                }
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, z2)) {
                    z2 z2Var = s.f37745a;
                    kotlin.reflect.k[] kVarArr2 = TrackAddressHalfCardFragment.C0;
                    OrderType orderType2 = (OrderType) aVar3.getValue(trackAddressHalfCardFragment, kVarArr2[4]);
                    BusinessLine businessLine2 = (orderType2 != null ? j.f66208a[orderType2.ordinal()] : -1) == 1 ? BusinessLine.Instamart : null;
                    if (((OrderType) aVar3.getValue(trackAddressHalfCardFragment, kVarArr2[4])) == OrderType.Toing) {
                        appTypeA2 = AppType.Toing;
                    } else {
                        in.swiggy.android.commons.utils.a aVar4 = trackAddressHalfCardFragment.c0;
                        if (aVar4 == null) {
                            Intrinsics.l("appBuildDetails");
                            throw null;
                        }
                        appTypeA2 = ((in.swiggy.android.dependencyconfig.d) aVar4).a();
                    }
                    androidx.compose.runtime.j.a(z2Var.a(in.swiggy.android.apputils.c.k(12, appTypeA2, businessLine2)), androidx.compose.runtime.internal.g.d(-1476008195, new g(trackAddressHalfCardFragment, i4), i0Var2), i0Var2, 56);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                in.swiggy.android.mxn_common.helpers.b bVar3 = TrackAddressHalfCardFragment.A0;
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    h1 h1VarD = t.d(trackAddressHalfCardFragment.v1().t, i0Var3, 0);
                    h1 h1VarO = coil3.network.g.O(trackAddressHalfCardFragment.v1().u, in.swiggy.android.composer.feature.poac.ui.event.c.f38125a, i0Var3, 0);
                    h1 h1VarD2 = t.d(trackAddressHalfCardFragment.v1().w, i0Var3, 0);
                    final int i7 = 3;
                    Float f2 = (Float) trackAddressHalfCardFragment.R.getValue(trackAddressHalfCardFragment, TrackAddressHalfCardFragment.C0[3]);
                    float fFloatValue = f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    String str = (String) trackAddressHalfCardFragment.v1().x.getF87262a();
                    String str2 = trackAddressHalfCardFragment.v1().y;
                    String str3 = (String) trackAddressHalfCardFragment.v1().A.getF87262a();
                    int i8 = trackAddressHalfCardFragment.v1().z;
                    boolean zI = i0Var3.i(trackAddressHalfCardFragment);
                    Object objU = i0Var3.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new Function1() { // from class: in.swiggy.android.track.addressUpdate.i
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                int i9 = i5;
                                TrackAddressHalfCardFragment trackAddressHalfCardFragment2 = trackAddressHalfCardFragment;
                                String str4 = (String) obj3;
                                switch (i9) {
                                    case 0:
                                        in.swiggy.android.mxn_common.helpers.b bVar4 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().q.setValue(new in.swiggy.android.commons.utils.l(new c(str4)));
                                        break;
                                    default:
                                        in.swiggy.android.mxn_common.helpers.b bVar5 = TrackAddressHalfCardFragment.A0;
                                        l lVarV1 = trackAddressHalfCardFragment2.v1();
                                        if (str4 != null) {
                                            in.swiggy.android.analytics.interfaces.a aVarT3 = lVarV1.T3();
                                            aVarT3.d(aVarT3.g(lVarV1.f66213f, "click-saved-address", lVarV1.f66214g, str4));
                                            lVarV1.W3(str4, LocationHalfCardAction.SELECTED_SAVED_ADDRESS);
                                        } else {
                                            lVarV1.getClass();
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var3.t0(objU);
                    }
                    Function1 function1 = (Function1) objU;
                    boolean zI2 = i0Var3.i(trackAddressHalfCardFragment);
                    Object objU2 = i0Var3.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new Function0() { // from class: in.swiggy.android.track.addressUpdate.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                List list;
                                List list2;
                                in.swiggy.android.composer.feature.addressHalfCard.data.a aVar5;
                                int i9 = i6;
                                TrackAddressHalfCardFragment trackAddressHalfCardFragment2 = trackAddressHalfCardFragment;
                                switch (i9) {
                                    case 0:
                                        in.swiggy.android.mxn_common.helpers.b bVar4 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().u.setValue(in.swiggy.android.composer.feature.poac.ui.event.c.f38125a);
                                        return Unit.f87273a;
                                    case 1:
                                        if (trackAddressHalfCardFragment2.Z == null) {
                                            Intrinsics.l("navigator");
                                            throw null;
                                        }
                                        Address addressU1 = trackAddressHalfCardFragment2.u1();
                                        in.swiggy.android.utils.c.l(trackAddressHalfCardFragment2, new AddressTwoStepScreen1Configuration(false, false, false, "track", null, null, 880), 146, addressU1 != null ? addressU1.t1() : null, BusinessLine.Food);
                                        l lVarV1 = trackAddressHalfCardFragment2.v1();
                                        Address addressU2 = trackAddressHalfCardFragment2.u1();
                                        String id = addressU2 != null ? addressU2.getId() : null;
                                        p0 p0Var = lVarV1.t.f87960a;
                                        Collection collection = (Collection) p0Var.getValue();
                                        String str4 = "click-half-card-no-deliverable-address-add-a-new-address";
                                        if (collection != null && !collection.isEmpty() && ((list = (List) p0Var.getValue()) == null || list.size() != 1 || (list2 = (List) p0Var.getValue()) == null || (aVar5 = (in.swiggy.android.composer.feature.addressHalfCard.data.a) CollectionsKt.U(list2)) == null || !aVar5.f37793c)) {
                                            str4 = "click-new-address";
                                        }
                                        String str5 = str4;
                                        in.swiggy.android.analytics.interfaces.a aVarT3 = lVarV1.T3();
                                        String str6 = lVarV1.f66213f;
                                        String str7 = lVarV1.f66214g;
                                        if (str7 == null) {
                                            str7 = "";
                                        }
                                        aVarT3.d(aVarT3.q(str6, str5, str7, id, l.S3(id, null, null)));
                                        return Unit.f87273a;
                                    case 2:
                                        in.swiggy.android.mxn_common.helpers.b bVar5 = TrackAddressHalfCardFragment.A0;
                                        l lVarV2 = trackAddressHalfCardFragment2.v1();
                                        if (!((List) lVarV2.t.f87960a.getValue()).isEmpty()) {
                                            in.swiggy.android.analytics.interfaces.a aVarT4 = lVarV2.T3();
                                            String str8 = lVarV2.f66213f;
                                            String str9 = lVarV2.f66214g;
                                            Address address = lVarV2.f66215h;
                                            lVarV2.T3().d(aVarT4.f(9999, str8, "edit-address-half-card-dismiss", str9, l.S3(address != null ? address.getId() : null, null, null)));
                                        }
                                        trackAddressHalfCardFragment2.dismissAllowingStateLoss();
                                        return Unit.f87273a;
                                    case 3:
                                        in.swiggy.android.mxn_common.helpers.b bVar6 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().V3();
                                        return Unit.f87273a;
                                    default:
                                        in.swiggy.android.mxn_common.helpers.b bVar7 = TrackAddressHalfCardFragment.A0;
                                        if (!trackAddressHalfCardFragment2.p0) {
                                            trackAddressHalfCardFragment2.p0 = true;
                                            Function1 function2 = trackAddressHalfCardFragment2.W;
                                            if (function2 != null) {
                                                function2.invoke(Boolean.TRUE);
                                            }
                                        }
                                        Function0 function0 = trackAddressHalfCardFragment2.U;
                                        if (function0 != null) {
                                            function0.invoke();
                                        }
                                        trackAddressHalfCardFragment2.dismissAllowingStateLoss();
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var3.t0(objU2);
                    }
                    Function0 function0 = (Function0) objU2;
                    boolean zI3 = i0Var3.i(trackAddressHalfCardFragment);
                    Object objU3 = i0Var3.U();
                    if (zI3 || objU3 == w0Var) {
                        objU3 = new Function0() { // from class: in.swiggy.android.track.addressUpdate.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                List list;
                                List list2;
                                in.swiggy.android.composer.feature.addressHalfCard.data.a aVar5;
                                int i9 = i4;
                                TrackAddressHalfCardFragment trackAddressHalfCardFragment2 = trackAddressHalfCardFragment;
                                switch (i9) {
                                    case 0:
                                        in.swiggy.android.mxn_common.helpers.b bVar4 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().u.setValue(in.swiggy.android.composer.feature.poac.ui.event.c.f38125a);
                                        return Unit.f87273a;
                                    case 1:
                                        if (trackAddressHalfCardFragment2.Z == null) {
                                            Intrinsics.l("navigator");
                                            throw null;
                                        }
                                        Address addressU1 = trackAddressHalfCardFragment2.u1();
                                        in.swiggy.android.utils.c.l(trackAddressHalfCardFragment2, new AddressTwoStepScreen1Configuration(false, false, false, "track", null, null, 880), 146, addressU1 != null ? addressU1.t1() : null, BusinessLine.Food);
                                        l lVarV1 = trackAddressHalfCardFragment2.v1();
                                        Address addressU2 = trackAddressHalfCardFragment2.u1();
                                        String id = addressU2 != null ? addressU2.getId() : null;
                                        p0 p0Var = lVarV1.t.f87960a;
                                        Collection collection = (Collection) p0Var.getValue();
                                        String str4 = "click-half-card-no-deliverable-address-add-a-new-address";
                                        if (collection != null && !collection.isEmpty() && ((list = (List) p0Var.getValue()) == null || list.size() != 1 || (list2 = (List) p0Var.getValue()) == null || (aVar5 = (in.swiggy.android.composer.feature.addressHalfCard.data.a) CollectionsKt.U(list2)) == null || !aVar5.f37793c)) {
                                            str4 = "click-new-address";
                                        }
                                        String str5 = str4;
                                        in.swiggy.android.analytics.interfaces.a aVarT3 = lVarV1.T3();
                                        String str6 = lVarV1.f66213f;
                                        String str7 = lVarV1.f66214g;
                                        if (str7 == null) {
                                            str7 = "";
                                        }
                                        aVarT3.d(aVarT3.q(str6, str5, str7, id, l.S3(id, null, null)));
                                        return Unit.f87273a;
                                    case 2:
                                        in.swiggy.android.mxn_common.helpers.b bVar5 = TrackAddressHalfCardFragment.A0;
                                        l lVarV2 = trackAddressHalfCardFragment2.v1();
                                        if (!((List) lVarV2.t.f87960a.getValue()).isEmpty()) {
                                            in.swiggy.android.analytics.interfaces.a aVarT4 = lVarV2.T3();
                                            String str8 = lVarV2.f66213f;
                                            String str9 = lVarV2.f66214g;
                                            Address address = lVarV2.f66215h;
                                            lVarV2.T3().d(aVarT4.f(9999, str8, "edit-address-half-card-dismiss", str9, l.S3(address != null ? address.getId() : null, null, null)));
                                        }
                                        trackAddressHalfCardFragment2.dismissAllowingStateLoss();
                                        return Unit.f87273a;
                                    case 3:
                                        in.swiggy.android.mxn_common.helpers.b bVar6 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().V3();
                                        return Unit.f87273a;
                                    default:
                                        in.swiggy.android.mxn_common.helpers.b bVar7 = TrackAddressHalfCardFragment.A0;
                                        if (!trackAddressHalfCardFragment2.p0) {
                                            trackAddressHalfCardFragment2.p0 = true;
                                            Function1 function2 = trackAddressHalfCardFragment2.W;
                                            if (function2 != null) {
                                                function2.invoke(Boolean.TRUE);
                                            }
                                        }
                                        Function0 function3 = trackAddressHalfCardFragment2.U;
                                        if (function3 != null) {
                                            function3.invoke();
                                        }
                                        trackAddressHalfCardFragment2.dismissAllowingStateLoss();
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var3.t0(objU3);
                    }
                    Function0 function2 = (Function0) objU3;
                    boolean zI4 = i0Var3.i(trackAddressHalfCardFragment);
                    Object objU4 = i0Var3.U();
                    if (zI4 || objU4 == w0Var) {
                        objU4 = new Function0() { // from class: in.swiggy.android.track.addressUpdate.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                List list;
                                List list2;
                                in.swiggy.android.composer.feature.addressHalfCard.data.a aVar5;
                                int i9 = i7;
                                TrackAddressHalfCardFragment trackAddressHalfCardFragment2 = trackAddressHalfCardFragment;
                                switch (i9) {
                                    case 0:
                                        in.swiggy.android.mxn_common.helpers.b bVar4 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().u.setValue(in.swiggy.android.composer.feature.poac.ui.event.c.f38125a);
                                        return Unit.f87273a;
                                    case 1:
                                        if (trackAddressHalfCardFragment2.Z == null) {
                                            Intrinsics.l("navigator");
                                            throw null;
                                        }
                                        Address addressU1 = trackAddressHalfCardFragment2.u1();
                                        in.swiggy.android.utils.c.l(trackAddressHalfCardFragment2, new AddressTwoStepScreen1Configuration(false, false, false, "track", null, null, 880), 146, addressU1 != null ? addressU1.t1() : null, BusinessLine.Food);
                                        l lVarV1 = trackAddressHalfCardFragment2.v1();
                                        Address addressU2 = trackAddressHalfCardFragment2.u1();
                                        String id = addressU2 != null ? addressU2.getId() : null;
                                        p0 p0Var = lVarV1.t.f87960a;
                                        Collection collection = (Collection) p0Var.getValue();
                                        String str4 = "click-half-card-no-deliverable-address-add-a-new-address";
                                        if (collection != null && !collection.isEmpty() && ((list = (List) p0Var.getValue()) == null || list.size() != 1 || (list2 = (List) p0Var.getValue()) == null || (aVar5 = (in.swiggy.android.composer.feature.addressHalfCard.data.a) CollectionsKt.U(list2)) == null || !aVar5.f37793c)) {
                                            str4 = "click-new-address";
                                        }
                                        String str5 = str4;
                                        in.swiggy.android.analytics.interfaces.a aVarT3 = lVarV1.T3();
                                        String str6 = lVarV1.f66213f;
                                        String str7 = lVarV1.f66214g;
                                        if (str7 == null) {
                                            str7 = "";
                                        }
                                        aVarT3.d(aVarT3.q(str6, str5, str7, id, l.S3(id, null, null)));
                                        return Unit.f87273a;
                                    case 2:
                                        in.swiggy.android.mxn_common.helpers.b bVar5 = TrackAddressHalfCardFragment.A0;
                                        l lVarV2 = trackAddressHalfCardFragment2.v1();
                                        if (!((List) lVarV2.t.f87960a.getValue()).isEmpty()) {
                                            in.swiggy.android.analytics.interfaces.a aVarT4 = lVarV2.T3();
                                            String str8 = lVarV2.f66213f;
                                            String str9 = lVarV2.f66214g;
                                            Address address = lVarV2.f66215h;
                                            lVarV2.T3().d(aVarT4.f(9999, str8, "edit-address-half-card-dismiss", str9, l.S3(address != null ? address.getId() : null, null, null)));
                                        }
                                        trackAddressHalfCardFragment2.dismissAllowingStateLoss();
                                        return Unit.f87273a;
                                    case 3:
                                        in.swiggy.android.mxn_common.helpers.b bVar6 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().V3();
                                        return Unit.f87273a;
                                    default:
                                        in.swiggy.android.mxn_common.helpers.b bVar7 = TrackAddressHalfCardFragment.A0;
                                        if (!trackAddressHalfCardFragment2.p0) {
                                            trackAddressHalfCardFragment2.p0 = true;
                                            Function1 function3 = trackAddressHalfCardFragment2.W;
                                            if (function3 != null) {
                                                function3.invoke(Boolean.TRUE);
                                            }
                                        }
                                        Function0 function4 = trackAddressHalfCardFragment2.U;
                                        if (function4 != null) {
                                            function4.invoke();
                                        }
                                        trackAddressHalfCardFragment2.dismissAllowingStateLoss();
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var3.t0(objU4);
                    }
                    Function0 function3 = (Function0) objU4;
                    boolean zI5 = i0Var3.i(trackAddressHalfCardFragment);
                    Object objU5 = i0Var3.U();
                    if (zI5 || objU5 == w0Var) {
                        objU5 = new Function0() { // from class: in.swiggy.android.track.addressUpdate.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                List list;
                                List list2;
                                in.swiggy.android.composer.feature.addressHalfCard.data.a aVar5;
                                int i9 = i3;
                                TrackAddressHalfCardFragment trackAddressHalfCardFragment2 = trackAddressHalfCardFragment;
                                switch (i9) {
                                    case 0:
                                        in.swiggy.android.mxn_common.helpers.b bVar4 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().u.setValue(in.swiggy.android.composer.feature.poac.ui.event.c.f38125a);
                                        return Unit.f87273a;
                                    case 1:
                                        if (trackAddressHalfCardFragment2.Z == null) {
                                            Intrinsics.l("navigator");
                                            throw null;
                                        }
                                        Address addressU1 = trackAddressHalfCardFragment2.u1();
                                        in.swiggy.android.utils.c.l(trackAddressHalfCardFragment2, new AddressTwoStepScreen1Configuration(false, false, false, "track", null, null, 880), 146, addressU1 != null ? addressU1.t1() : null, BusinessLine.Food);
                                        l lVarV1 = trackAddressHalfCardFragment2.v1();
                                        Address addressU2 = trackAddressHalfCardFragment2.u1();
                                        String id = addressU2 != null ? addressU2.getId() : null;
                                        p0 p0Var = lVarV1.t.f87960a;
                                        Collection collection = (Collection) p0Var.getValue();
                                        String str4 = "click-half-card-no-deliverable-address-add-a-new-address";
                                        if (collection != null && !collection.isEmpty() && ((list = (List) p0Var.getValue()) == null || list.size() != 1 || (list2 = (List) p0Var.getValue()) == null || (aVar5 = (in.swiggy.android.composer.feature.addressHalfCard.data.a) CollectionsKt.U(list2)) == null || !aVar5.f37793c)) {
                                            str4 = "click-new-address";
                                        }
                                        String str5 = str4;
                                        in.swiggy.android.analytics.interfaces.a aVarT3 = lVarV1.T3();
                                        String str6 = lVarV1.f66213f;
                                        String str7 = lVarV1.f66214g;
                                        if (str7 == null) {
                                            str7 = "";
                                        }
                                        aVarT3.d(aVarT3.q(str6, str5, str7, id, l.S3(id, null, null)));
                                        return Unit.f87273a;
                                    case 2:
                                        in.swiggy.android.mxn_common.helpers.b bVar5 = TrackAddressHalfCardFragment.A0;
                                        l lVarV2 = trackAddressHalfCardFragment2.v1();
                                        if (!((List) lVarV2.t.f87960a.getValue()).isEmpty()) {
                                            in.swiggy.android.analytics.interfaces.a aVarT4 = lVarV2.T3();
                                            String str8 = lVarV2.f66213f;
                                            String str9 = lVarV2.f66214g;
                                            Address address = lVarV2.f66215h;
                                            lVarV2.T3().d(aVarT4.f(9999, str8, "edit-address-half-card-dismiss", str9, l.S3(address != null ? address.getId() : null, null, null)));
                                        }
                                        trackAddressHalfCardFragment2.dismissAllowingStateLoss();
                                        return Unit.f87273a;
                                    case 3:
                                        in.swiggy.android.mxn_common.helpers.b bVar6 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().V3();
                                        return Unit.f87273a;
                                    default:
                                        in.swiggy.android.mxn_common.helpers.b bVar7 = TrackAddressHalfCardFragment.A0;
                                        if (!trackAddressHalfCardFragment2.p0) {
                                            trackAddressHalfCardFragment2.p0 = true;
                                            Function1 function4 = trackAddressHalfCardFragment2.W;
                                            if (function4 != null) {
                                                function4.invoke(Boolean.TRUE);
                                            }
                                        }
                                        Function0 function5 = trackAddressHalfCardFragment2.U;
                                        if (function5 != null) {
                                            function5.invoke();
                                        }
                                        trackAddressHalfCardFragment2.dismissAllowingStateLoss();
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var3.t0(objU5);
                    }
                    Function0 function4 = (Function0) objU5;
                    boolean zI6 = i0Var3.i(trackAddressHalfCardFragment);
                    Object objU6 = i0Var3.U();
                    if (zI6 || objU6 == w0Var) {
                        final int i9 = 1;
                        objU6 = new Function1() { // from class: in.swiggy.android.track.addressUpdate.i
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                int i10 = i9;
                                TrackAddressHalfCardFragment trackAddressHalfCardFragment2 = trackAddressHalfCardFragment;
                                String str4 = (String) obj3;
                                switch (i10) {
                                    case 0:
                                        in.swiggy.android.mxn_common.helpers.b bVar4 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().q.setValue(new in.swiggy.android.commons.utils.l(new c(str4)));
                                        break;
                                    default:
                                        in.swiggy.android.mxn_common.helpers.b bVar5 = TrackAddressHalfCardFragment.A0;
                                        l lVarV1 = trackAddressHalfCardFragment2.v1();
                                        if (str4 != null) {
                                            in.swiggy.android.analytics.interfaces.a aVarT3 = lVarV1.T3();
                                            aVarT3.d(aVarT3.g(lVarV1.f66213f, "click-saved-address", lVarV1.f66214g, str4));
                                            lVarV1.W3(str4, LocationHalfCardAction.SELECTED_SAVED_ADDRESS);
                                        } else {
                                            lVarV1.getClass();
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var3.t0(objU6);
                    }
                    Function1 function5 = (Function1) objU6;
                    boolean zI7 = i0Var3.i(trackAddressHalfCardFragment);
                    Object objU7 = i0Var3.U();
                    if (zI7 || objU7 == w0Var) {
                        final int i10 = 0;
                        objU7 = new Function0() { // from class: in.swiggy.android.track.addressUpdate.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                List list;
                                List list2;
                                in.swiggy.android.composer.feature.addressHalfCard.data.a aVar5;
                                int i11 = i10;
                                TrackAddressHalfCardFragment trackAddressHalfCardFragment2 = trackAddressHalfCardFragment;
                                switch (i11) {
                                    case 0:
                                        in.swiggy.android.mxn_common.helpers.b bVar4 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().u.setValue(in.swiggy.android.composer.feature.poac.ui.event.c.f38125a);
                                        return Unit.f87273a;
                                    case 1:
                                        if (trackAddressHalfCardFragment2.Z == null) {
                                            Intrinsics.l("navigator");
                                            throw null;
                                        }
                                        Address addressU1 = trackAddressHalfCardFragment2.u1();
                                        in.swiggy.android.utils.c.l(trackAddressHalfCardFragment2, new AddressTwoStepScreen1Configuration(false, false, false, "track", null, null, 880), 146, addressU1 != null ? addressU1.t1() : null, BusinessLine.Food);
                                        l lVarV1 = trackAddressHalfCardFragment2.v1();
                                        Address addressU2 = trackAddressHalfCardFragment2.u1();
                                        String id = addressU2 != null ? addressU2.getId() : null;
                                        p0 p0Var = lVarV1.t.f87960a;
                                        Collection collection = (Collection) p0Var.getValue();
                                        String str4 = "click-half-card-no-deliverable-address-add-a-new-address";
                                        if (collection != null && !collection.isEmpty() && ((list = (List) p0Var.getValue()) == null || list.size() != 1 || (list2 = (List) p0Var.getValue()) == null || (aVar5 = (in.swiggy.android.composer.feature.addressHalfCard.data.a) CollectionsKt.U(list2)) == null || !aVar5.f37793c)) {
                                            str4 = "click-new-address";
                                        }
                                        String str5 = str4;
                                        in.swiggy.android.analytics.interfaces.a aVarT3 = lVarV1.T3();
                                        String str6 = lVarV1.f66213f;
                                        String str7 = lVarV1.f66214g;
                                        if (str7 == null) {
                                            str7 = "";
                                        }
                                        aVarT3.d(aVarT3.q(str6, str5, str7, id, l.S3(id, null, null)));
                                        return Unit.f87273a;
                                    case 2:
                                        in.swiggy.android.mxn_common.helpers.b bVar5 = TrackAddressHalfCardFragment.A0;
                                        l lVarV2 = trackAddressHalfCardFragment2.v1();
                                        if (!((List) lVarV2.t.f87960a.getValue()).isEmpty()) {
                                            in.swiggy.android.analytics.interfaces.a aVarT4 = lVarV2.T3();
                                            String str8 = lVarV2.f66213f;
                                            String str9 = lVarV2.f66214g;
                                            Address address = lVarV2.f66215h;
                                            lVarV2.T3().d(aVarT4.f(9999, str8, "edit-address-half-card-dismiss", str9, l.S3(address != null ? address.getId() : null, null, null)));
                                        }
                                        trackAddressHalfCardFragment2.dismissAllowingStateLoss();
                                        return Unit.f87273a;
                                    case 3:
                                        in.swiggy.android.mxn_common.helpers.b bVar6 = TrackAddressHalfCardFragment.A0;
                                        trackAddressHalfCardFragment2.v1().V3();
                                        return Unit.f87273a;
                                    default:
                                        in.swiggy.android.mxn_common.helpers.b bVar7 = TrackAddressHalfCardFragment.A0;
                                        if (!trackAddressHalfCardFragment2.p0) {
                                            trackAddressHalfCardFragment2.p0 = true;
                                            Function1 function6 = trackAddressHalfCardFragment2.W;
                                            if (function6 != null) {
                                                function6.invoke(Boolean.TRUE);
                                            }
                                        }
                                        Function0 function7 = trackAddressHalfCardFragment2.U;
                                        if (function7 != null) {
                                            function7.invoke();
                                        }
                                        trackAddressHalfCardFragment2.dismissAllowingStateLoss();
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var3.t0(objU7);
                    }
                    n.e(h1VarO, h1VarD, h1VarD2, function1, function0, function2, function3, function4, str3, str, str2, function5, (Function0) objU7, Float.valueOf(fFloatValue), Integer.valueOf(i8), i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
        }
    }
}
