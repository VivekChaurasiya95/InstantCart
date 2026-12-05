package in.swiggy.address.searchLocation.ui;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.compose.foundation.lazy.staggeredgrid.t;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.addresskit.models.SearchLocationV3MetaData;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.serialization.json.w;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28774a;
    public final /* synthetic */ in.swiggy.address.searchLocation.actionHandler.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.searchLocation.sources.data.j f28775c;

    public /* synthetic */ h(in.swiggy.address.searchLocation.actionHandler.a aVar, in.swiggy.address.searchLocation.sources.data.j jVar, int i2) {
        this.f28774a = i2;
        this.b = aVar;
        this.f28775c = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0153  */
    /* JADX WARN: Code duplicated, block: B:19:0x015f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0162  */
    /* JADX WARN: Code duplicated, block: B:27:0x0172  */
    /* JADX WARN: Code duplicated, block: B:29:0x0176  */
    /* JADX WARN: Code duplicated, block: B:30:0x0178  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Address address;
        Object obj;
        Address addressF;
        String strL;
        String str;
        int i2 = this.f28774a;
        in.swiggy.address.searchLocation.sources.data.j jVar = this.f28775c;
        in.swiggy.address.searchLocation.actionHandler.a aVar = this.b;
        switch (i2) {
            case 0:
                String str2 = ((in.swiggy.address.searchLocation.sources.data.f) jVar).f28565c;
                in.swiggy.address.searchLocation.c cVar = aVar.f28472a;
                t tVar = cVar.f28475a;
                if (str2 == null) {
                    cVar.W3();
                } else {
                    Address addressF2 = tVar.f(str2);
                    if (addressF2 != null) {
                        androidx.appcompat.view.f fVar = cVar.f28486m;
                        in.swiggy.address.ui.addAddress.b bVar = (in.swiggy.address.ui.addAddress.b) cVar.o.f87960a.getValue();
                        in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) cVar.K.getValue();
                        BusinessLine businessLineK3 = cVar.K3();
                        fVar.getClass();
                        bVar.getClass();
                        businessLineK3.getClass();
                        Map mapQ = in.swiggy.address.searchLocation.analytics.a.f28473a[businessLineK3.ordinal()] == 1 ? androidx.compose.ui.unit.a.q("bl", "IM") : p0.c();
                        String strD = fVar.D(bVar, eVar);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        com.moengage.core.internal.utils.f fVar2 = new com.moengage.core.internal.utils.f(8);
                        in.swiggy.android.feature.logout.a.S(fVar2, "id", addressF2.getId());
                        in.swiggy.android.feature.logout.a.R(fVar2, "lat", Double.valueOf(addressF2.getLatitude()));
                        in.swiggy.android.feature.logout.a.R(fVar2, "lng", Double.valueOf(addressF2.getLongitude()));
                        in.swiggy.android.feature.logout.a.R(fVar2, "ars", addressF2.getSortScore());
                        in.swiggy.android.feature.logout.a.R(fVar2, "rank", com.facebook.appevents.codeless.i.o(addressF2, (in.swiggy.koordinates.compass.core.b) fVar.f369c, (in.swiggy.android.repositories.saveablecontexts.g) fVar.f370d));
                        fVar.a0("click-address-select", strD, new z(linkedHashMap).toString(), mapQ);
                        in.swiggy.android.repositories.saveablecontexts.f fVar3 = (in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) tVar.b);
                        Address addressN = fVar3.n(str2);
                        fVar3.g0(addressN);
                        in.swiggy.koordinates.compass.impl.c cVar2 = (in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) tVar.f4234c);
                        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar2.f85010f.getValue()).b;
                        in.swiggy.koordinates.compass.core.dataModels.l lVar = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar : null;
                        String str3 = lVar != null ? lVar.f84868a : null;
                        if (str3 != null) {
                            List listP = fVar3.p();
                            listP.getClass();
                            Iterator it = listP.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object next = it.next();
                                    if (Intrinsics.e(((Address) next).getId(), str3)) {
                                        obj = next;
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            address = (Address) obj;
                        } else {
                            address = null;
                        }
                        in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar2.f85010f.getValue()).f84864a;
                        cVar2.g(new in.swiggy.koordinates.core.e(addressN.getLatitude(), addressN.getLongitude()), str2);
                        in.swiggy.address.searchLocation.service.nuxService.a aVar2 = (in.swiggy.address.searchLocation.service.nuxService.a) tVar.f4236e;
                        double d2 = eVar2.f85061a;
                        double d3 = eVar2.b;
                        in.swiggy.android.mvvm.viewmodels.location.v3.a aVar3 = (in.swiggy.android.mvvm.viewmodels.location.v3.a) aVar2.f28536a.get();
                        aVar3.getClass();
                        in.swiggy.android.apputils.n.c("location-search", address, addressN, new in.swiggy.koordinates.core.e(d2, d3), aVar3.f58137j, aVar3.f58136i, aVar3.f58133f, "address-list");
                        SearchLocationV3MetaData searchLocationV3MetaData = cVar.Q;
                        if (searchLocationV3MetaData != null) {
                            ((in.swiggy.android.mvvm.viewmodels.location.v3.a) cVar.f28479f.f28536a.get()).f58135h.f47632c = searchLocationV3MetaData.isDormantNudgeFlow();
                        }
                        cVar.W3();
                    }
                }
                break;
            case 1:
                String str4 = ((in.swiggy.address.searchLocation.sources.data.f) jVar).f28565c;
                in.swiggy.address.searchLocation.c cVar3 = aVar.f28472a;
                q0 q0Var = cVar3.K;
                e0 e0Var = cVar3.o;
                androidx.appcompat.view.f fVar4 = cVar3.f28486m;
                if (str4 != null && (addressF = cVar3.f28475a.f(str4)) != null) {
                    in.swiggy.address.ui.addAddress.b bVar2 = (in.swiggy.address.ui.addAddress.b) e0Var.f87960a.getValue();
                    in.swiggy.koordinates.core.e eVar3 = (in.swiggy.koordinates.core.e) q0Var.getValue();
                    fVar4.getClass();
                    bVar2.getClass();
                    androidx.appcompat.view.f.c0(fVar4, "click-menu-button", fVar4.D(bVar2, eVar3), androidx.appcompat.view.f.z(addressF), 8);
                    in.swiggy.address.ui.addAddress.b bVar3 = (in.swiggy.address.ui.addAddress.b) e0Var.f87960a.getValue();
                    in.swiggy.koordinates.core.e eVar4 = (in.swiggy.koordinates.core.e) q0Var.getValue();
                    bVar3.getClass();
                    androidx.appcompat.view.f.e0(fVar4, "impression-overflow-menu", fVar4.D(bVar3, eVar4), androidx.appcompat.view.f.z(addressF), 8);
                }
                break;
            case 2:
                String str5 = ((in.swiggy.address.searchLocation.sources.data.f) jVar).f28565c;
                in.swiggy.address.searchLocation.c cVar4 = aVar.f28472a;
                if (str5 == null) {
                    cVar4.getClass();
                } else {
                    Address addressF3 = cVar4.f28475a.f(str5);
                    if (addressF3 != null) {
                        androidx.appcompat.view.f fVar5 = cVar4.f28486m;
                        in.swiggy.address.ui.addAddress.b bVar4 = (in.swiggy.address.ui.addAddress.b) cVar4.o.f87960a.getValue();
                        in.swiggy.koordinates.core.e eVar5 = (in.swiggy.koordinates.core.e) cVar4.K.getValue();
                        fVar5.getClass();
                        bVar4.getClass();
                        androidx.appcompat.view.f.c0(fVar5, "click-overflow-menu-edit", fVar5.D(bVar4, eVar5), androidx.appcompat.view.f.z(addressF3), 8);
                        cVar4.Z3(new in.swiggy.address.searchLocation.service.navigation.b(kotlin.jvm.internal.m.t().c(addressF3)));
                    }
                }
                break;
            case 3:
                String str6 = ((in.swiggy.address.searchLocation.sources.data.f) jVar).f28565c;
                in.swiggy.address.searchLocation.c cVar5 = aVar.f28472a;
                if (str6 == null) {
                    cVar5.getClass();
                } else {
                    Address addressF4 = cVar5.f28475a.f(str6);
                    if (addressF4 != null) {
                        androidx.appcompat.view.f fVar6 = cVar5.f28486m;
                        in.swiggy.address.ui.addAddress.b bVar5 = (in.swiggy.address.ui.addAddress.b) cVar5.o.f87960a.getValue();
                        in.swiggy.koordinates.core.e eVar6 = (in.swiggy.koordinates.core.e) cVar5.K.getValue();
                        fVar6.getClass();
                        bVar5.getClass();
                        androidx.appcompat.view.f.c0(fVar6, "click-overflow-menu-share", fVar6.D(bVar5, eVar6), androidx.appcompat.view.f.z(addressF4), 8);
                        cVar5.Y3(true);
                        in.swiggy.address.searchLocation.service.shareAddress.a aVar4 = cVar5.f28477d;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(cVar5);
                        kotlinx.coroutines.scheduling.e eVar7 = o0.f88175a;
                        aVar4.b(addressF4, viewModelScope, kotlinx.coroutines.scheduling.d.f88225a);
                    }
                }
                break;
            case 4:
                String str7 = ((in.swiggy.address.searchLocation.sources.data.f) jVar).f28565c;
                in.swiggy.address.searchLocation.c cVar6 = aVar.f28472a;
                if (str7 == null) {
                    cVar6.getClass();
                } else {
                    Address addressF5 = cVar6.f28475a.f(str7);
                    if (addressF5 != null) {
                        androidx.appcompat.view.f fVar7 = cVar6.f28486m;
                        in.swiggy.address.ui.addAddress.b bVar6 = (in.swiggy.address.ui.addAddress.b) cVar6.o.f87960a.getValue();
                        in.swiggy.koordinates.core.e eVar8 = (in.swiggy.koordinates.core.e) cVar6.K.getValue();
                        fVar7.getClass();
                        bVar6.getClass();
                        androidx.appcompat.view.f.c0(fVar7, "click-overflow-menu-delete", fVar7.D(bVar6, eVar8), androidx.appcompat.view.f.z(addressF5), 8);
                        in.swiggy.address.searchLocation.service.deleteAddress.b bVar7 = cVar6.f28478e;
                        d0 viewModelScope2 = ViewModelKt.getViewModelScope(cVar6);
                        bVar7.getClass();
                        viewModelScope2.getClass();
                        ((in.swiggy.address.utils.c) bVar7.f28500f).getClass();
                        bVar7.b(new in.swiggy.address.searchLocation.service.deleteAddress.state.e(addressF5, addressF5.x(), " | ".concat(addressF5.J()), new in.swiggy.address.searchLocation.service.deleteAddress.state.a(addressF5), new in.swiggy.address.searchLocation.service.deleteAddress.state.b(addressF5)), viewModelScope2);
                    }
                }
                break;
            case 5:
                in.swiggy.address.searchLocation.sources.data.g gVar = (in.swiggy.address.searchLocation.sources.data.g) jVar;
                in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar8 = gVar.f28575c;
                int i3 = gVar.f28579g;
                aVar.getClass();
                bVar8.getClass();
                in.swiggy.address.searchLocation.c cVar7 = aVar.f28472a;
                cVar7.getClass();
                androidx.appcompat.view.f fVar8 = cVar7.f28486m;
                in.swiggy.address.ui.addAddress.b bVar9 = (in.swiggy.address.ui.addAddress.b) cVar7.o.f87960a.getValue();
                in.swiggy.koordinates.core.e eVar9 = (in.swiggy.koordinates.core.e) cVar7.K.getValue();
                fVar8.getClass();
                bVar9.getClass();
                String strD2 = fVar8.D(bVar9, eVar9);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                com.moengage.core.internal.utils.f fVar9 = new com.moengage.core.internal.utils.f(8);
                w wVar = w.INSTANCE;
                fVar9.f("id", wVar);
                in.swiggy.android.feature.logout.a.R(fVar9, "lat", Double.valueOf(bVar8.g()));
                in.swiggy.android.feature.logout.a.R(fVar9, "lng", Double.valueOf(bVar8.h()));
                fVar9.f("ars", wVar);
                in.swiggy.android.feature.logout.a.R(fVar9, "rank", Integer.valueOf(i3 + 1));
                fVar8.a0("click-search-select", strD2, com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap2), androidx.compose.ui.unit.a.q("searchbar_search", String.valueOf(0)));
                r1 r1Var = cVar7.b;
                r1Var.getClass();
                in.swiggy.koordinates.core.e eVar10 = new in.swiggy.koordinates.core.e(bVar8.g(), bVar8.h());
                String strD3 = bVar8.d();
                if (strD3 == null) {
                    strD3 = bVar8.k();
                    if (strD3 != null || StringsKt.T(strD3)) {
                        strD3 = null;
                    }
                    if (strD3 == null) {
                        strL = bVar8.l();
                        if (strL != null || StringsKt.T(strL)) {
                            str = null;
                        } else {
                            str = strL;
                        }
                        if (str == null) {
                            strD3 = "";
                        } else {
                            strD3 = str;
                        }
                    }
                } else {
                    if (StringsKt.T(strD3)) {
                        strD3 = null;
                    }
                    if (strD3 == null) {
                        strD3 = bVar8.k();
                        if (strD3 != null) {
                            strD3 = null;
                        } else {
                            strD3 = null;
                        }
                        if (strD3 == null) {
                            strL = bVar8.l();
                            if (strL != null) {
                                str = null;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                strD3 = "";
                            } else {
                                strD3 = str;
                            }
                        }
                    }
                }
                String strE = bVar8.e();
                if (strE == null) {
                    strE = "";
                }
                String strC = bVar8.c();
                if (strC == null) {
                    strC = "";
                }
                String area = bVar8.getArea();
                ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) r1Var.f4070d)).h(eVar10, new in.swiggy.koordinates.compass.core.dataModels.k(strD3, strE, strC, area != null ? area : ""));
                cVar7.Z3(in.swiggy.address.searchLocation.service.navigation.d.f28516a);
                break;
            default:
                in.swiggy.address.searchLocation.sources.data.h hVar = (in.swiggy.address.searchLocation.sources.data.h) jVar;
                in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar5 = hVar.f28583c;
                int i4 = hVar.f28587g;
                aVar.getClass();
                aVar5.getClass();
                in.swiggy.address.searchLocation.c cVar8 = aVar.f28472a;
                cVar8.getClass();
                androidx.appcompat.view.f fVar10 = cVar8.f28486m;
                in.swiggy.address.ui.addAddress.b bVar10 = (in.swiggy.address.ui.addAddress.b) cVar8.o.f87960a.getValue();
                in.swiggy.koordinates.core.e eVar11 = (in.swiggy.koordinates.core.e) cVar8.K.getValue();
                fVar10.getClass();
                bVar10.getClass();
                String strD4 = fVar10.D(bVar10, eVar11);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                kotlinx.serialization.json.d0 d0VarC = kotlinx.serialization.json.m.c(aVar5.getPlaceId());
                d0VarC.getClass();
                kotlinx.serialization.json.d0 d0VarB = kotlinx.serialization.json.m.b(Integer.valueOf(i4 + 1));
                d0VarB.getClass();
                fVar10.a0("click-search-select", strD4, com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap3), androidx.compose.ui.unit.a.q("searchbar_search", String.valueOf(1)));
                SearchLocationV3MetaData searchLocationV3MetaData2 = cVar8.Q;
                if (searchLocationV3MetaData2 != null) {
                    in.swiggy.address.searchLocation.sources.searchAddress.b bVar11 = cVar8.f28476c;
                    String str8 = (String) cVar8.y.f87960a.getValue();
                    d0 viewModelScope3 = ViewModelKt.getViewModelScope(cVar8);
                    kotlinx.coroutines.scheduling.e eVar12 = o0.f88175a;
                    bVar11.d(aVar5, str8, searchLocationV3MetaData2, viewModelScope3, kotlinx.coroutines.scheduling.d.f88225a);
                }
                break;
        }
        return Unit.f87273a;
    }
}
