package in.swiggy.address.searchLocation;

import android.content.SharedPreferences;
import android.location.Location;
import androidx.appcompat.view.f;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.compose.foundation.lazy.staggeredgrid.t;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import com.moengage.richnotification.internal.builder.e;
import in.swiggy.address.searchLocation.service.navigation.m;
import in.swiggy.address.searchLocation.sources.common.AddressType;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.address.searchLocation.sources.data.d;
import in.swiggy.address.searchLocation.sources.data.g;
import in.swiggy.address.searchLocation.sources.data.h;
import in.swiggy.address.searchLocation.sources.data.j;
import in.swiggy.android.addresskit.models.SearchLocationV3MetaData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ViewModel {
    public final q0 A;
    public final e0 B;
    public final MutableLiveData C;
    public final MutableLiveData D;
    public final q0 E;
    public final e0 F;
    public final j0 G;
    public final d0 H;
    public final e0 I;
    public final q0 J;
    public final q0 K;
    public final q0 L;
    public final e0 M;
    public u1 N;
    public u1 O;
    public IFeatureFlags P;
    public SearchLocationV3MetaData Q;
    public final Lazy R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f28475a;
    public final r1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.address.searchLocation.sources.searchAddress.b f28476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.address.searchLocation.service.shareAddress.a f28477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.address.searchLocation.service.deleteAddress.b f28478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.address.searchLocation.service.nuxService.a f28479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f28480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f28481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f28482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.location.v3.a f28483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f28484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f28485l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f f28486m;
    public final q0 n;
    public final e0 o;
    public final j0 p;
    public final d0 q;
    public final j0 r;
    public final d0 s;
    public final q0 t;
    public final e0 u;
    public final q0 v;
    public final e0 w;
    public final q0 x;
    public final e0 y;
    public u1 z;

    public c(t tVar, r1 r1Var, in.swiggy.address.searchLocation.sources.searchAddress.b bVar, in.swiggy.address.searchLocation.service.shareAddress.a aVar, in.swiggy.address.searchLocation.service.deleteAddress.b bVar2, in.swiggy.address.searchLocation.service.nuxService.a aVar2, dagger.a aVar3, dagger.a aVar4, in.swiggy.koordinates.compass.core.b bVar3, in.swiggy.android.mvvm.viewmodels.location.v3.a aVar5, in.swiggy.android.repositories.interfaces.a aVar6, in.swiggy.android.differentialapps.b bVar4, f fVar) {
        aVar3.getClass();
        aVar4.getClass();
        bVar3.getClass();
        aVar5.getClass();
        aVar6.getClass();
        bVar4.getClass();
        this.f28475a = tVar;
        this.b = r1Var;
        this.f28476c = bVar;
        this.f28477d = aVar;
        this.f28478e = bVar2;
        this.f28479f = aVar2;
        this.f28480g = aVar3;
        this.f28481h = aVar4;
        this.f28482i = bVar3;
        this.f28483j = aVar5;
        this.f28484k = aVar6;
        this.f28485l = bVar4;
        this.f28486m = fVar;
        in.swiggy.address.ui.addAddress.f fVar2 = in.swiggy.address.ui.addAddress.f.f28866a;
        q0 q0VarA = i.a(fVar2);
        this.n = q0VarA;
        this.o = i.d(q0VarA);
        j0 j0VarB = k.b(0, 0, null, 7);
        this.p = j0VarB;
        this.q = i.c(j0VarB);
        j0 j0VarB2 = k.b(0, 0, null, 7);
        this.r = j0VarB2;
        this.s = i.c(j0VarB2);
        Boolean bool = Boolean.FALSE;
        q0 q0VarA2 = i.a(bool);
        this.t = q0VarA2;
        this.u = i.d(q0VarA2);
        q0 q0VarA3 = i.a(EmptyList.f87280a);
        this.v = q0VarA3;
        this.w = i.d(q0VarA3);
        q0 q0VarA4 = i.a("");
        this.x = q0VarA4;
        this.y = i.d(q0VarA4);
        q0 q0VarA5 = i.a(null);
        this.A = q0VarA5;
        this.B = i.d(q0VarA5);
        MutableLiveData mutableLiveData = new MutableLiveData(fVar2);
        this.C = mutableLiveData;
        this.D = mutableLiveData;
        q0 q0VarA6 = i.a(bool);
        this.E = q0VarA6;
        this.F = i.d(q0VarA6);
        j0 j0VarB3 = k.b(0, 0, null, 7);
        this.G = j0VarB3;
        this.H = i.c(j0VarB3);
        this.I = aVar2.f28547m;
        q0 q0VarA7 = i.a(null);
        this.J = q0VarA7;
        this.K = q0VarA7;
        q0 q0VarA8 = i.a(new in.swiggy.address.searchLocation.sources.data.c(false, false, false));
        this.L = q0VarA8;
        this.M = i.d(q0VarA8);
        this.R = LazyKt.lazy(new e(this, 21));
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:113:0x02df  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:117:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:119:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0309  */
    /* JADX WARN: Code duplicated, block: B:127:0x030f  */
    /* JADX WARN: Code duplicated, block: B:129:0x032e  */
    /* JADX WARN: Code duplicated, block: B:130:0x033c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0340  */
    /* JADX WARN: Code duplicated, block: B:133:0x034e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object J3(c cVar, String str, ContinuationImpl continuationImpl) throws Throwable {
        SearchLocationV3ViewModel$searchForQuery$1 searchLocationV3ViewModel$searchForQuery$1;
        ArrayList arrayList;
        Ref$ObjectRef ref$ObjectRef;
        q0 q0Var;
        Throwable th;
        List list;
        boolean z;
        Ref$ObjectRef ref$ObjectRef2;
        d dVar;
        ArrayList arrayList2;
        Ref$ObjectRef ref$ObjectRef3;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        in.swiggy.address.searchLocation.sources.data.i iVar;
        in.swiggy.address.ui.addAddress.b bVar;
        in.swiggy.koordinates.core.e eVar;
        String str7;
        in.swiggy.address.searchLocation.sources.searchAddress.state.e eVar2;
        ArrayList arrayList3;
        q0 q0Var2 = cVar.K;
        e0 e0Var = cVar.o;
        f fVar = cVar.f28486m;
        t tVar = cVar.f28475a;
        in.swiggy.address.searchLocation.sources.searchAddress.b bVar2 = cVar.f28476c;
        if (continuationImpl instanceof SearchLocationV3ViewModel$searchForQuery$1) {
            searchLocationV3ViewModel$searchForQuery$1 = (SearchLocationV3ViewModel$searchForQuery$1) continuationImpl;
            int i2 = searchLocationV3ViewModel$searchForQuery$1.f28466j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchLocationV3ViewModel$searchForQuery$1.f28466j = i2 - Integer.MIN_VALUE;
            } else {
                searchLocationV3ViewModel$searchForQuery$1 = new SearchLocationV3ViewModel$searchForQuery$1(cVar, continuationImpl);
            }
        } else {
            searchLocationV3ViewModel$searchForQuery$1 = new SearchLocationV3ViewModel$searchForQuery$1(cVar, continuationImpl);
        }
        Object obj = searchLocationV3ViewModel$searchForQuery$1.f28464h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchLocationV3ViewModel$searchForQuery$1.f28466j;
        if (i3 == 0) {
            l.b(obj);
            arrayList = new ArrayList();
            Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
            ref$ObjectRef = new Ref$ObjectRef();
            SearchLocationV3MetaData searchLocationV3MetaData = cVar.Q;
            if (searchLocationV3MetaData == null || searchLocationV3MetaData.getFromPinPage()) {
                q0Var = q0Var2;
                th = null;
            } else {
                tVar.getClass();
                th = null;
                d dVar2 = new d("SAVED ADDRESSES");
                str.getClass();
                ArrayList arrayListX = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) tVar.b)).x(str);
                q0Var = q0Var2;
                ArrayList arrayList4 = new ArrayList(b0.q(arrayListX, 10));
                Iterator it = arrayListX.iterator();
                int i4 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        a0.p();
                        throw null;
                    }
                    Iterator it2 = it;
                    Address address = (Address) next;
                    ArrayList arrayList5 = arrayListX;
                    ItemBackground itemBackgroundO = in.swiggy.android.feature.egregiouscart.d.O(i4, arrayList5.size());
                    address.getClass();
                    arrayList4.add(tVar.g(address, itemBackgroundO));
                    arrayListX = arrayList5;
                    i4 = i5;
                    it = it2;
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(dVar2);
                    arrayList.addAll(arrayList4);
                }
            }
            bVar2.getClass();
            d dVar3 = new d("SEARCH RESULTS");
            SearchLocationV3MetaData searchLocationV3MetaData2 = cVar.Q;
            if (searchLocationV3MetaData2 == null || searchLocationV3MetaData2.getFromPinPage()) {
                list = EmptyList.f87280a;
            } else {
                r1 r1Var = cVar.b;
                r1Var.getClass();
                str.getClass();
                ArrayList arrayListY = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) r1Var.f4069c)).y(str);
                ArrayList arrayList6 = new ArrayList(b0.q(arrayListY, 10));
                Iterator it3 = arrayListY.iterator();
                int i6 = 0;
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        a0.p();
                        throw th;
                    }
                    ArrayList arrayList7 = arrayListY;
                    in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar3 = (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b) next2;
                    Iterator it4 = it3;
                    ItemBackground itemBackgroundO2 = in.swiggy.android.feature.egregiouscart.d.O(i6, arrayList7.size());
                    bVar3.getClass();
                    arrayList6.add(r1Var.l(bVar3, itemBackgroundO2, i6));
                    it3 = it4;
                    i6 = i7;
                    arrayListY = arrayList7;
                }
                list = arrayList6;
            }
            searchLocationV3ViewModel$searchForQuery$1.f28458a = arrayList;
            searchLocationV3ViewModel$searchForQuery$1.b = ref$ObjectRef4;
            searchLocationV3ViewModel$searchForQuery$1.f28459c = ref$ObjectRef;
            searchLocationV3ViewModel$searchForQuery$1.f28460d = arrayList;
            searchLocationV3ViewModel$searchForQuery$1.f28461e = dVar3;
            searchLocationV3ViewModel$searchForQuery$1.f28462f = list;
            searchLocationV3ViewModel$searchForQuery$1.f28463g = ref$ObjectRef4;
            z = true;
            searchLocationV3ViewModel$searchForQuery$1.f28466j = 1;
            Serializable serializableE = bVar2.e(str, searchLocationV3ViewModel$searchForQuery$1);
            if (serializableE == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$ObjectRef2 = ref$ObjectRef4;
            dVar = dVar3;
            arrayList2 = arrayList;
            obj = serializableE;
            ref$ObjectRef3 = ref$ObjectRef2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef3 = searchLocationV3ViewModel$searchForQuery$1.f28463g;
            list = (List) searchLocationV3ViewModel$searchForQuery$1.f28462f;
            dVar = searchLocationV3ViewModel$searchForQuery$1.f28461e;
            arrayList = searchLocationV3ViewModel$searchForQuery$1.f28460d;
            ref$ObjectRef = searchLocationV3ViewModel$searchForQuery$1.f28459c;
            ref$ObjectRef2 = searchLocationV3ViewModel$searchForQuery$1.b;
            arrayList2 = searchLocationV3ViewModel$searchForQuery$1.f28458a;
            l.b(obj);
            q0Var = q0Var2;
            z = true;
            th = null;
        }
        ref$ObjectRef3.f87429a = obj;
        List list2 = list;
        if (!list2.isEmpty() && !((Collection) ref$ObjectRef2.f87429a).isEmpty()) {
            arrayList.add(dVar);
            List list3 = (List) ref$ObjectRef2.f87429a;
            list.getClass();
            list3.getClass();
            ArrayList arrayListJ0 = CollectionsKt.j0(list3, list);
            ArrayList arrayList8 = new ArrayList();
            int i8 = 0;
            for (Object obj2 : arrayListJ0) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    a0.p();
                    throw th;
                }
                j jVar = (j) obj2;
                ItemBackground itemBackgroundO3 = in.swiggy.android.feature.egregiouscart.d.O(i8, arrayListJ0.size());
                boolean z2 = (itemBackgroundO3 == ItemBackground.TOP_ROUNDED || itemBackgroundO3 == ItemBackground.CENTER) ? z : false;
                if (jVar instanceof g) {
                    g gVar = (g) jVar;
                    in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar4 = gVar.f28575c;
                    String str8 = gVar.f28576d;
                    arrayList3 = arrayListJ0;
                    String str9 = gVar.f28577e;
                    Location location = gVar.f28578f;
                    int i10 = gVar.f28579g;
                    in.swiggy.android.dls.icon.compose.b bVar5 = gVar.f28580h;
                    bVar4.getClass();
                    str8.getClass();
                    str9.getClass();
                    bVar5.getClass();
                    itemBackgroundO3.getClass();
                    arrayList8.add(new g(bVar4, str8, str9, location, i10, bVar5, itemBackgroundO3, z2));
                } else {
                    arrayList3 = arrayListJ0;
                    if (jVar instanceof h) {
                        h hVar = (h) jVar;
                        in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar = hVar.f28583c;
                        String str10 = hVar.f28584d;
                        String str11 = hVar.f28585e;
                        in.swiggy.android.dls.icon.compose.b bVar6 = hVar.f28586f;
                        int i11 = hVar.f28587g;
                        aVar.getClass();
                        str10.getClass();
                        str11.getClass();
                        bVar6.getClass();
                        itemBackgroundO3.getClass();
                        arrayList8.add(new h(aVar, str10, str11, bVar6, i11, itemBackgroundO3, z2));
                    }
                }
                arrayListJ0 = arrayList3;
                i8 = i9;
                z = true;
            }
            arrayList.addAll(arrayList8);
        } else if (!list2.isEmpty()) {
            arrayList.add(dVar);
            arrayList.addAll(list2);
        } else if (!((Collection) ref$ObjectRef2.f87429a).isEmpty()) {
            arrayList.add(dVar);
            arrayList.addAll((Collection) ref$ObjectRef2.f87429a);
        }
        if (arrayList2.isEmpty()) {
            in.swiggy.address.searchLocation.sources.searchAddress.state.e eVar3 = (in.swiggy.address.searchLocation.sources.searchAddress.state.e) bVar2.f28617k.f87960a.getValue();
            List list4 = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
            eVar3.getClass();
            in.swiggy.address.searchLocation.sources.searchAddress.state.a aVar2 = in.swiggy.address.searchLocation.sources.searchAddress.state.a.f28620a;
            boolean zEquals = eVar3.equals(aVar2);
            in.swiggy.address.searchLocation.sources.searchAddress.state.d dVar4 = in.swiggy.address.searchLocation.sources.searchAddress.state.d.f28623a;
            in.swiggy.address.searchLocation.sources.searchAddress.state.c cVar2 = in.swiggy.address.searchLocation.sources.searchAddress.state.c.f28622a;
            in.swiggy.address.searchLocation.sources.searchAddress.state.b bVar7 = in.swiggy.address.searchLocation.sources.searchAddress.state.b.f28621a;
            String str12 = "android/static-assets/images/address/circle_empty_search_v2.png";
            if (zEquals || eVar3.equals(bVar7)) {
                str2 = str12;
            } else if (eVar3.equals(cVar2)) {
                str12 = "android/static-assets/images/address/circle_offline_v3.png";
                str2 = str12;
            } else {
                if (!eVar3.equals(dVar4)) {
                    p.j();
                    return th;
                }
                str2 = th;
            }
            if (eVar3.equals(aVar2)) {
                str4 = "We are unable to load search results";
            } else if (eVar3.equals(bVar7)) {
                str4 = "Uh, oh! We couldn’t find this location";
            } else {
                if (eVar3.equals(cVar2)) {
                    str4 = "Looks like you’re offline..";
                } else {
                    if (!eVar3.equals(dVar4)) {
                        p.j();
                        return th;
                    }
                    str3 = th;
                }
                if (eVar3.equals(aVar2)) {
                    str6 = "Try again after a few seconds";
                } else if (eVar3.equals(bVar7)) {
                    str6 = "Try searching for another\narea or landmark";
                } else {
                    if (eVar3.equals(cVar2)) {
                        str6 = "Please check your internet\nconnection and try again";
                    } else {
                        if (eVar3.equals(dVar4)) {
                            p.j();
                            return th;
                        }
                        str5 = th;
                    }
                    if (str2 != 0 || str3 == 0 || str5 == 0) {
                        iVar = th;
                    } else {
                        iVar = new in.swiggy.address.searchLocation.sources.data.i(str2, "Search Error", str3, str5, null, eVar3, 16);
                    }
                    ref$ObjectRef.f87429a = iVar;
                    if (iVar != 0) {
                        arrayList.add(iVar);
                        bVar = (in.swiggy.address.ui.addAddress.b) e0Var.f87960a.getValue();
                        eVar = (in.swiggy.koordinates.core.e) q0Var.getValue();
                        fVar.getClass();
                        bVar.getClass();
                        str7 = iVar.f28592e;
                        eVar2 = iVar.f28595h;
                        if (eVar2 instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.a) {
                            f.e0(fVar, "impression-api-failure", fVar.D(bVar, eVar), f.B(str7), 8);
                        } else if (eVar2 instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.c) {
                            f.e0(fVar, "impression-internet-failure", fVar.D(bVar, eVar), f.B(str7), 8);
                        }
                    }
                }
                str5 = str6;
                if (str2 != 0) {
                    iVar = th;
                } else {
                    iVar = th;
                }
                ref$ObjectRef.f87429a = iVar;
                if (iVar != 0) {
                    arrayList.add(iVar);
                    bVar = (in.swiggy.address.ui.addAddress.b) e0Var.f87960a.getValue();
                    eVar = (in.swiggy.koordinates.core.e) q0Var.getValue();
                    fVar.getClass();
                    bVar.getClass();
                    str7 = iVar.f28592e;
                    eVar2 = iVar.f28595h;
                    if (eVar2 instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.a) {
                        f.e0(fVar, "impression-api-failure", fVar.D(bVar, eVar), f.B(str7), 8);
                    } else if (eVar2 instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.c) {
                        f.e0(fVar, "impression-internet-failure", fVar.D(bVar, eVar), f.B(str7), 8);
                    }
                }
            }
            str3 = str4;
            if (eVar3.equals(aVar2)) {
                str6 = "Try again after a few seconds";
            } else if (eVar3.equals(bVar7)) {
                str6 = "Try searching for another\narea or landmark";
            } else {
                if (eVar3.equals(cVar2)) {
                    str6 = "Please check your internet\nconnection and try again";
                } else {
                    if (eVar3.equals(dVar4)) {
                        p.j();
                        return th;
                    }
                    str5 = th;
                }
                if (str2 != 0) {
                    iVar = th;
                } else {
                    iVar = th;
                }
                ref$ObjectRef.f87429a = iVar;
                if (iVar != 0) {
                    arrayList.add(iVar);
                    bVar = (in.swiggy.address.ui.addAddress.b) e0Var.f87960a.getValue();
                    eVar = (in.swiggy.koordinates.core.e) q0Var.getValue();
                    fVar.getClass();
                    bVar.getClass();
                    str7 = iVar.f28592e;
                    eVar2 = iVar.f28595h;
                    if (eVar2 instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.a) {
                        f.e0(fVar, "impression-api-failure", fVar.D(bVar, eVar), f.B(str7), 8);
                    } else if (eVar2 instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.c) {
                        f.e0(fVar, "impression-internet-failure", fVar.D(bVar, eVar), f.B(str7), 8);
                    }
                }
            }
            str5 = str6;
            if (str2 != 0) {
                iVar = th;
            } else {
                iVar = th;
            }
            ref$ObjectRef.f87429a = iVar;
            if (iVar != 0) {
                arrayList.add(iVar);
                bVar = (in.swiggy.address.ui.addAddress.b) e0Var.f87960a.getValue();
                eVar = (in.swiggy.koordinates.core.e) q0Var.getValue();
                fVar.getClass();
                bVar.getClass();
                str7 = iVar.f28592e;
                eVar2 = iVar.f28595h;
                if (eVar2 instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.a) {
                    f.e0(fVar, "impression-api-failure", fVar.D(bVar, eVar), f.B(str7), 8);
                } else if (eVar2 instanceof in.swiggy.address.searchLocation.sources.searchAddress.state.c) {
                    f.e0(fVar, "impression-internet-failure", fVar.D(bVar, eVar), f.B(str7), 8);
                }
            }
        }
        in.swiggy.address.ui.addAddress.b bVar8 = (in.swiggy.address.ui.addAddress.b) e0Var.f87960a.getValue();
        in.swiggy.koordinates.core.e eVar4 = (in.swiggy.koordinates.core.e) q0Var.getValue();
        String str13 = (String) cVar.y.f87960a.getValue();
        List list5 = (List) ref$ObjectRef2.f87429a;
        j jVar2 = (j) ref$ObjectRef.f87429a;
        fVar.getClass();
        bVar8.getClass();
        str13.getClass();
        list5.getClass();
        String strD = fVar.D(bVar8, eVar4);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i12 = 0;
        for (Object obj3 : list5) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                a0.p();
                throw th;
            }
            j jVar3 = (j) obj3;
            if (jVar3 instanceof h) {
                String strValueOf = String.valueOf(i13);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                z zVar = new z(linkedHashMap3);
                strValueOf.getClass();
            }
            i12 = i13;
        }
        if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.i) {
        }
        f.e0(fVar, "impression-search-results", strD, new z(linkedHashMap).toString(), 8);
        q0 q0Var3 = cVar.v;
        q0Var3.getClass();
        q0Var3.l(th, arrayList2);
        return Unit.f87273a;
    }

    public final BusinessLine K3() {
        BusinessLine businessLine;
        SearchLocationV3MetaData searchLocationV3MetaData = this.Q;
        return (searchLocationV3MetaData == null || (businessLine = searchLocationV3MetaData.getBusinessLine()) == null) ? BusinessLine.Food : businessLine;
    }

    public final in.swiggy.address.searchLocation.data.c L3() {
        return (in.swiggy.address.searchLocation.data.c) this.R.getF87262a();
    }

    public final MutableLiveData M3() {
        return this.D;
    }

    public final void N3(boolean z) {
        com.airbnb.lottie.compose.a.B(z, this.E, null);
    }

    public final void O3() {
        in.swiggy.address.searchLocation.sources.data.c cVar;
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.f28483j.f58131d).T();
        SearchLocationV3MetaData searchLocationV3MetaData = this.Q;
        boolean z = false;
        boolean z2 = searchLocationV3MetaData != null && searchLocationV3MetaData.getFromPinPage();
        if (zT) {
            boolean z3 = !z2;
            if (!z2 && L3().f28488a) {
                z = true;
            }
            cVar = new in.swiggy.address.searchLocation.sources.data.c(true, z3, z);
        } else {
            cVar = new in.swiggy.address.searchLocation.sources.data.c(true, false, false);
        }
        in.swiggy.address.ui.addAddress.b bVar = (in.swiggy.address.ui.addAddress.b) this.o.f87960a.getValue();
        in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) this.K.getValue();
        f fVar = this.f28486m;
        fVar.getClass();
        bVar.getClass();
        if (cVar.f28561c) {
            f.e0(fVar, "impression-request-address", fVar.D(bVar, eVar), null, 12);
        }
        q0 q0Var = this.L;
        q0Var.getClass();
        q0Var.l(null, cVar);
    }

    public final void P3(SearchLocationV3MetaData searchLocationV3MetaData) {
        String strName;
        BusinessLine businessLine;
        if (searchLocationV3MetaData == null) {
            R3(false);
            return;
        }
        this.Q = searchLocationV3MetaData;
        O3();
        u1 u1Var = this.N;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.N = n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new SearchLocationV3ViewModel$refreshGPSLocation$1(this, null), 2);
        SearchLocationV3MetaData searchLocationV3MetaData2 = this.Q;
        if (searchLocationV3MetaData2 != null && searchLocationV3MetaData2.getFromNux()) {
            T3(false);
            Object obj = this.f28480g.get();
            obj.getClass();
            SharedPreferences.Editor editorEdit = ((SharedPreferences) obj).edit();
            editorEdit.putBoolean("nuxLocationSetupInProgress", true);
            editorEdit.apply();
        }
        SearchLocationV3MetaData searchLocationV3MetaData3 = this.Q;
        if (searchLocationV3MetaData3 != null && searchLocationV3MetaData3.getAutoFocusSearchBar()) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLocationV3ViewModel$handleAutoFocus$1(this, null), 3);
        }
        n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLocationV3ViewModel$initializeServiceListener$1(this, null), 3);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLocationV3ViewModel$initializeServiceListener$2(this, null), 3);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLocationV3ViewModel$initializeServiceListener$3(this, null), 3);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLocationV3ViewModel$initializeServiceListener$4(this, null), 3);
        Q3();
        this.z = n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLocationV3ViewModel$listenToSearchQuery$1(this, null), 3);
        IFeatureFlags iFeatureFlags = this.P;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("enable_address_list_auto_refresh");
        if (value != null ? Boolean.parseBoolean(value) : true) {
            SearchLocationV3MetaData searchLocationV3MetaData4 = this.Q;
            if (searchLocationV3MetaData4 != null ? searchLocationV3MetaData4.getFromNux() : false) {
                u1 u1Var2 = this.O;
                if (u1Var2 != null) {
                    u1Var2.e(null);
                }
                this.O = n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLocationV3ViewModel$listenToAddressUpdates$1(this, null), 3);
            }
        }
        String prefillQuery = searchLocationV3MetaData.getPrefillQuery();
        if (prefillQuery != null) {
            if (StringsKt.T(prefillQuery)) {
                prefillQuery = null;
            }
            if (prefillQuery != null) {
                q0 q0Var = this.x;
                q0Var.getClass();
                q0Var.l(null, prefillQuery);
            }
        }
        HashMap map = new HashMap();
        SearchLocationV3MetaData searchLocationV3MetaData5 = this.Q;
        String str = "respective-bl-home-page";
        if (searchLocationV3MetaData5 != null) {
            if (searchLocationV3MetaData5.getFromNux()) {
                str = "nux";
            } else if (searchLocationV3MetaData5.getFromPinPage()) {
                str = "search_location";
            }
        }
        map.put("source", str);
        SearchLocationV3MetaData searchLocationV3MetaData6 = this.Q;
        if (searchLocationV3MetaData6 == null || (businessLine = searchLocationV3MetaData6.getBusinessLine()) == null || (strName = businessLine.name()) == null) {
            strName = "Invalid";
        }
        map.put("business-line", strName);
        in.swiggy.address.ui.addAddress.b bVar = (in.swiggy.address.ui.addAddress.b) this.o.f87960a.getValue();
        in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) this.K.getValue();
        f fVar = this.f28486m;
        fVar.getClass();
        bVar.getClass();
        String strD = fVar.D(bVar, eVar);
        String strE = fVar.E();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) fVar.f371e;
        aVar.a(aVar.s("address-view-screen", "sorting-screenview", strD, 9999, strE, map));
    }

    public final void Q3() {
        ArrayList arrayListH;
        ArrayList arrayListM;
        in.swiggy.address.searchLocation.sources.data.i iVar;
        ArrayList arrayList = new ArrayList();
        SearchLocationV3MetaData searchLocationV3MetaData = this.Q;
        if (searchLocationV3MetaData != null && !searchLocationV3MetaData.getFromPinPage()) {
            t tVar = this.f28475a;
            tVar.getClass();
            d dVar = new d("SAVED ADDRESSES");
            boolean z = false;
            if (tVar.f4233a) {
                arrayListH = tVar.h();
            } else {
                ArrayList arrayListI = tVar.i();
                if (arrayListI.size() > 4) {
                    List listW0 = CollectionsKt.w0(arrayListI, 4);
                    ArrayList arrayList2 = new ArrayList(b0.q(listW0, 10));
                    int i2 = 0;
                    for (Object obj : listW0) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            a0.p();
                            throw null;
                        }
                        arrayList2.add(tVar.g((Address) obj, in.swiggy.android.feature.egregiouscart.d.O(i2, arrayListI.size())));
                        i2 = i3;
                    }
                    arrayListH = CollectionsKt.k0(new in.swiggy.address.searchLocation.sources.data.k(AddressType.SAVED), arrayList2);
                } else {
                    arrayListH = tVar.h();
                }
            }
            if (!arrayListH.isEmpty()) {
                arrayList.add(dVar);
                arrayList.addAll(arrayListH);
            }
            r1 r1Var = this.b;
            r1Var.getClass();
            d dVar2 = new d("RECENTLY SEARCHED");
            if (r1Var.b) {
                arrayListM = r1Var.m();
            } else {
                LinkedList linkedListE = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) r1Var.f4069c)).E();
                if (linkedListE.size() > 4) {
                    List listW1 = CollectionsKt.w0(linkedListE, 4);
                    ArrayList arrayList3 = new ArrayList(b0.q(listW1, 10));
                    int i4 = 0;
                    for (Object obj2 : listW1) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar = (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b) obj2;
                        ItemBackground itemBackgroundO = in.swiggy.android.feature.egregiouscart.d.O(i4, linkedListE.size());
                        bVar.getClass();
                        arrayList3.add(r1Var.l(bVar, itemBackgroundO, i4));
                        i4 = i5;
                    }
                    arrayListM = CollectionsKt.k0(new in.swiggy.address.searchLocation.sources.data.k(AddressType.SAVED_SEARCH), arrayList3);
                } else {
                    arrayListM = r1Var.m();
                }
            }
            if (!arrayListM.isEmpty()) {
                arrayList.add(dVar2);
                arrayList.addAll(arrayListM);
            }
            if (!arrayList.isEmpty()) {
                iVar = null;
            } else if (((in.swiggy.android.repositories.saveablecontexts.f) this.f28484k).T()) {
                List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                iVar = new in.swiggy.address.searchLocation.sources.data.i("android/static-assets/images/address/circle_add_address_v2.png", "Add New Address", "You don’t have any saved addresses", "Add a new address and\ncontinue ordering", null, null, 48);
            } else {
                SearchLocationV3MetaData searchLocationV3MetaData2 = this.Q;
                if (searchLocationV3MetaData2 != null && searchLocationV3MetaData2.getFromNux()) {
                    z = true;
                }
                List list2 = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                this.f28485l.getClass();
                iVar = new in.swiggy.address.searchLocation.sources.data.i("android/static-assets/images/address/circle_logged_out_v2.png", "Click to login", "Looks like you’re logged out", "Please log in to see\nsaved addresses", !z ? new in.swiggy.address.searchLocation.sources.data.b() : null, null, 32);
            }
            if (iVar != null) {
                arrayList.add(iVar);
            }
        }
        q0 q0Var = this.v;
        q0Var.getClass();
        q0Var.l(null, arrayList);
    }

    public final void R3(boolean z) {
        if (z) {
            in.swiggy.address.ui.addAddress.b bVar = (in.swiggy.address.ui.addAddress.b) this.o.f87960a.getValue();
            in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) this.K.getValue();
            f fVar = this.f28486m;
            fVar.getClass();
            bVar.getClass();
            f.c0(fVar, "click-back-button", fVar.D(bVar, eVar), null, 12);
        }
        Z3(in.swiggy.address.searchLocation.service.navigation.c.f28515a);
    }

    public final void S3() {
        SearchLocationV3MetaData searchLocationV3MetaData = this.Q;
        if (searchLocationV3MetaData != null && searchLocationV3MetaData.getFromPinPage()) {
            Z3(new in.swiggy.address.searchLocation.service.navigation.k(null, null, null, true));
            return;
        }
        SearchLocationV3MetaData searchLocationV3MetaData2 = this.Q;
        if (searchLocationV3MetaData2 == null || !searchLocationV3MetaData2.getFromNux()) {
            Z3(new in.swiggy.address.searchLocation.service.navigation.h(true, null, null, null));
            return;
        }
        this.f28479f.b(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), in.swiggy.android.commons.utils.f.b().w2());
    }

    public final void T3(boolean z) {
        if (z) {
            in.swiggy.address.ui.addAddress.b bVar = (in.swiggy.address.ui.addAddress.b) this.o.f87960a.getValue();
            in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) this.K.getValue();
            f fVar = this.f28486m;
            fVar.getClass();
            bVar.getClass();
            f.c0(fVar, "click-location-button", fVar.D(bVar, eVar), null, 12);
        }
        this.C.setValue(in.swiggy.address.ui.addAddress.d.f28864a);
    }

    public final void U3() {
        O3();
        u1 u1Var = this.z;
        if (u1Var != null) {
            u1Var.e(null);
        }
        q0 q0Var = this.x;
        q0Var.getClass();
        q0Var.l(null, "");
        Q3();
        this.z = n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLocationV3ViewModel$listenToSearchQuery$1(this, null), 3);
    }

    public final void V3() {
        this.C.setValue(in.swiggy.address.ui.addAddress.c.f28863a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r1.s() != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W3() {
        in.swiggy.address.searchLocation.service.nuxService.a aVar = this.f28479f;
        u1 u1Var = aVar.f28542h;
        if (u1Var != null) {
            u1Var.e(null);
        }
        SearchLocationV3MetaData searchLocationV3MetaData = this.Q;
        dagger.a aVar2 = this.f28480g;
        if (searchLocationV3MetaData != null && searchLocationV3MetaData.getFromNux()) {
            in.swiggy.android.mvvm.viewmodels.location.v3.a aVar3 = (in.swiggy.android.mvvm.viewmodels.location.v3.a) aVar.f28536a.get();
            if (aVar3.f58130c.getString("deferred_deeplink", null) == null) {
                io.reactivex.processors.a aVar4 = aVar3.f58139l;
                if (aVar4 == null) {
                    Intrinsics.l("deeplinkProcessor");
                    throw null;
                }
            }
            Object obj = aVar2.get();
            obj.getClass();
            SharedPreferences.Editor editorEdit = ((SharedPreferences) obj).edit();
            editorEdit.remove("nuxLocationSetupInProgress");
            editorEdit.apply();
            aVar.a(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f28482i).f85010f.getValue()).f84864a, ViewModelKt.getViewModelScope(this));
            return;
        }
        SearchLocationV3MetaData searchLocationV3MetaData2 = this.Q;
        in.swiggy.address.searchLocation.service.navigation.d dVar = in.swiggy.address.searchLocation.service.navigation.d.f28516a;
        if (searchLocationV3MetaData2 == null || !searchLocationV3MetaData2.getFromNux()) {
            Z3(dVar);
            return;
        }
        Object obj2 = aVar2.get();
        obj2.getClass();
        SharedPreferences.Editor editorEdit2 = ((SharedPreferences) obj2).edit();
        editorEdit2.remove("nuxLocationSetupInProgress");
        editorEdit2.apply();
        if (((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) this.f28481h.get())).K()) {
            Z3(in.swiggy.address.searchLocation.service.navigation.g.f28519a);
        } else {
            Z3(dVar);
        }
    }

    public final void X3(in.swiggy.address.searchLocation.service.navigation.l lVar) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLocationV3ViewModel$setActionState$1(this, lVar, null), 3);
    }

    public final void Y3(boolean z) {
        com.airbnb.lottie.compose.a.B(z, this.t, null);
    }

    public final void Z3(m mVar) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLocationV3ViewModel$setNavigationState$1(this, mVar, null), 3);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        u1 u1Var = this.f28478e.f28503i;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.f28477d.f28556f;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        u1 u1Var3 = this.f28476c.n;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        super.onCleared();
    }
}
