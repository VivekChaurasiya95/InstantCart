package in.swiggy.android.dash.timeline.list.viewModel;

import com.google.android.gms.maps.model.MarkerOptions;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.order.model.network.DashLocation;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41179a = 2;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f41181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f41182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f41183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f41184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f41185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f41186i;

    public /* synthetic */ t(in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a aVar, List list, in.swiggy.android.menu.category.h hVar, HashMap map, BusinessLine businessLine, String str, in.swiggy.android.docamerapaybill.fragments.a aVar2, in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar) {
        this.b = aVar;
        this.f41181d = list;
        this.f41183f = hVar;
        this.f41184g = map;
        this.f41185h = businessLine;
        this.f41186i = str;
        this.f41180c = aVar2;
        this.f41182e = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList;
        int i2 = this.f41179a;
        Object obj2 = this.f41182e;
        Object obj3 = this.f41180c;
        Object obj4 = this.f41186i;
        Object obj5 = this.f41185h;
        Object obj6 = this.f41184g;
        Object obj7 = this.f41183f;
        Object obj8 = this.f41181d;
        Object obj9 = this.b;
        switch (i2) {
            case 0:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj8;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) obj7;
                ArrayList arrayList2 = ((u) obj4).J;
                Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) obj6;
                MarkerOptions markerOptions = (MarkerOptions) obj3;
                Ref$ObjectRef ref$ObjectRef4 = (Ref$ObjectRef) obj5;
                MarkerOptions markerOptions2 = (MarkerOptions) obj2;
                MarkerOptions markerOptions3 = (MarkerOptions) obj;
                markerOptions3.getClass();
                Destination destination = (Destination) ((Ref$ObjectRef) obj9).f87429a;
                DashLocation location = destination != null ? destination.getLocation() : null;
                Destination destination2 = (Destination) ref$ObjectRef.f87429a;
                DashLocation location2 = destination2 != null ? destination2.getLocation() : null;
                DashLocation dashLocation = (DashLocation) ref$ObjectRef2.f87429a;
                float fMax = Math.max(location != null ? in.swiggy.android.discovery.viewmodels.l.p(dashLocation != null ? dashLocation.c() : null, location.c()) : -1.0f, location2 != null ? in.swiggy.android.discovery.viewmodels.l.p(dashLocation != null ? dashLocation.c() : null, location2.c()) : -1.0f);
                if (fMax < 50000.0f && fMax > -1.0f) {
                    arrayList2.add(markerOptions3);
                }
                if (ref$ObjectRef3.f87429a != null) {
                    arrayList2.add(markerOptions);
                }
                if (ref$ObjectRef4.f87429a != null && arrayList2.size() < 2) {
                    arrayList2.add(markerOptions2);
                }
                return Unit.f87273a;
            case 1:
                Destination destination3 = (Destination) obj7;
                Destination destination4 = (Destination) obj6;
                DashLocation dashLocation2 = (DashLocation) obj5;
                ArrayList arrayList3 = ((in.swiggy.android.dash.timeline.list.viewModel.component.k) obj4).f41067i;
                Ref$ObjectRef ref$ObjectRef5 = (Ref$ObjectRef) obj9;
                MarkerOptions markerOptions4 = (MarkerOptions) obj3;
                Ref$ObjectRef ref$ObjectRef6 = (Ref$ObjectRef) obj8;
                MarkerOptions markerOptions5 = (MarkerOptions) obj2;
                MarkerOptions markerOptions6 = (MarkerOptions) obj;
                markerOptions6.getClass();
                DashLocation location3 = destination3 != null ? destination3.getLocation() : null;
                DashLocation location4 = destination4 != null ? destination4.getLocation() : null;
                float fMax2 = Math.max(location3 != null ? in.swiggy.android.discovery.viewmodels.l.p(dashLocation2 != null ? dashLocation2.c() : null, location3.c()) : -1.0f, location4 != null ? in.swiggy.android.discovery.viewmodels.l.p(dashLocation2 != null ? dashLocation2.c() : null, location4.c()) : -1.0f);
                if (fMax2 < 50000.0f && fMax2 > -1.0f) {
                    arrayList3.add(markerOptions6);
                }
                if (ref$ObjectRef5.f87429a != null) {
                    arrayList3.add(markerOptions4);
                }
                if (ref$ObjectRef6.f87429a != null && arrayList3.size() < 2) {
                    arrayList3.add(markerOptions5);
                }
                return Unit.f87273a;
            default:
                String str = (String) obj4;
                in.swiggy.android.docamerapaybill.fragments.a aVar = (in.swiggy.android.docamerapaybill.fragments.a) obj3;
                in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) obj2;
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                listingCardEntity.getClass();
                in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a) obj9).f49578a.c(((List) obj8).size(), listingCardEntity, ((in.swiggy.android.menu.category.h) obj7).f55691f, (HashMap) obj6, (BusinessLine) obj5, null, null);
                if (aVarC != null) {
                    if (str != null && (!StringsKt.T(str))) {
                        in.swiggy.android.mxn.grid.basevm.d dVar2 = aVarC instanceof in.swiggy.android.mxn.grid.basevm.d ? (in.swiggy.android.mxn.grid.basevm.d) aVarC : null;
                        if (dVar2 != null && (arrayList = dVar2.I) != null) {
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj10 : arrayList) {
                                if (obj10 instanceof in.swiggy.android.widgetitem.dishfirst.kit.interfaces.a) {
                                    arrayList4.add(obj10);
                                }
                            }
                            Iterator it = arrayList4.iterator();
                            while (it.hasNext()) {
                                in.swiggy.android.widgetitem.dishfirst.o oVar = (in.swiggy.android.widgetitem.dishfirst.o) ((in.swiggy.android.widgetitem.dishfirst.kit.interfaces.a) it.next());
                                oVar.getClass();
                                oVar.K = str;
                            }
                        }
                    }
                    if (aVar != null) {
                        dVar.getClass();
                        listingCardEntity.setRelevance(dVar.getRelevance());
                    }
                }
                return aVarC;
        }
    }

    public /* synthetic */ t(Destination destination, Destination destination2, DashLocation dashLocation, in.swiggy.android.dash.timeline.list.viewModel.component.k kVar, Ref$ObjectRef ref$ObjectRef, MarkerOptions markerOptions, Ref$ObjectRef ref$ObjectRef2, MarkerOptions markerOptions2) {
        this.f41183f = destination;
        this.f41184g = destination2;
        this.f41185h = dashLocation;
        this.f41186i = kVar;
        this.b = ref$ObjectRef;
        this.f41180c = markerOptions;
        this.f41181d = ref$ObjectRef2;
        this.f41182e = markerOptions2;
    }

    public /* synthetic */ t(Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, u uVar, Ref$ObjectRef ref$ObjectRef4, MarkerOptions markerOptions, Ref$ObjectRef ref$ObjectRef5, MarkerOptions markerOptions2) {
        this.b = ref$ObjectRef;
        this.f41181d = ref$ObjectRef2;
        this.f41183f = ref$ObjectRef3;
        this.f41186i = uVar;
        this.f41184g = ref$ObjectRef4;
        this.f41180c = markerOptions;
        this.f41185h = ref$ObjectRef5;
        this.f41182e = markerOptions2;
    }
}
