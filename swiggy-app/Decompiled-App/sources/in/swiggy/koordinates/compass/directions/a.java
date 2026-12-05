package in.swiggy.koordinates.compass.directions;

import android.content.SharedPreferences;
import androidx.camera.core.streamsharing.h;
import androidx.work.impl.model.p;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.f;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.dls.componentkit.view.recycler.c;
import in.swiggy.koordinates.compass.directions.api.DirectionsDataOwner;
import in.swiggy.koordinates.compass.directions.api.b;
import in.swiggy.koordinates.compass.directions.dataSource.storage.d;
import in.swiggy.koordinates.compass.directions.dataSource.storage.g;
import in.swiggy.koordinates.compass.directions.dataSource.storage.j;
import in.swiggy.koordinates.core.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84884a;
    public final in.swiggy.koordinates.compass.directions.dataSource.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f84885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f84886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.imshoppinglist.databinding.f f84887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a0 f84888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f84889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f84890h;

    public a(int i2, in.swiggy.koordinates.compass.directions.dataSource.a aVar, h hVar, f fVar) {
        in.swiggy.android.imshoppinglist.databinding.f fVar2 = new in.swiggy.android.imshoppinglist.databinding.f(fVar, 29);
        a0 a0Var = new a0(new c(11), 19);
        this.f84884a = i2;
        this.b = aVar;
        this.f84885c = hVar;
        this.f84886d = fVar;
        this.f84887e = fVar2;
        this.f84888f = a0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(in.swiggy.koordinates.compass.directions.data.a aVar, ContinuationImpl continuationImpl) {
        DirectionsRepositoryImpl$fetchLocalData$1 directionsRepositoryImpl$fetchLocalData$1;
        j jVar;
        in.swiggy.koordinates.compass.directions.data.c cVar;
        in.swiggy.koordinates.compass.directions.data.a aVar2;
        if (continuationImpl instanceof DirectionsRepositoryImpl$fetchLocalData$1) {
            directionsRepositoryImpl$fetchLocalData$1 = (DirectionsRepositoryImpl$fetchLocalData$1) continuationImpl;
            int i2 = directionsRepositoryImpl$fetchLocalData$1.f84875d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                directionsRepositoryImpl$fetchLocalData$1.f84875d = i2 - Integer.MIN_VALUE;
            } else {
                directionsRepositoryImpl$fetchLocalData$1 = new DirectionsRepositoryImpl$fetchLocalData$1(this, continuationImpl);
            }
        } else {
            directionsRepositoryImpl$fetchLocalData$1 = new DirectionsRepositoryImpl$fetchLocalData$1(this, continuationImpl);
        }
        Object bVar = directionsRepositoryImpl$fetchLocalData$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = directionsRepositoryImpl$fetchLocalData$1.f84875d;
        int i4 = 10;
        in.swiggy.koordinates.compass.directions.data.c cVar2 = null;
        if (i3 == 0) {
            l.b(bVar);
            directionsRepositoryImpl$fetchLocalData$1.f84873a = aVar;
            directionsRepositoryImpl$fetchLocalData$1.f84875d = 1;
            h hVar = this.f84885c;
            in.swiggy.koordinates.compass.directions.dataSource.storage.a aVar3 = (in.swiggy.koordinates.compass.directions.dataSource.storage.a) hVar.b;
            String str = aVar.f84916a;
            in.swiggy.android.track.viewmodels.v3.directions.a aVar4 = (in.swiggy.android.track.viewmodels.v3.directions.a) aVar3;
            aVar4.getClass();
            String string = ((SharedPreferences) ((Lazy) aVar4.f67855a).getF87262a()).getString(str, null);
            if (string != null) {
                try {
                    r rVar = (r) hVar.f1918c;
                    rVar.getClass();
                    jVar = (j) rVar.b(string, j.Companion.serializer());
                } catch (Exception unused) {
                    jVar = null;
                }
            } else {
                jVar = null;
            }
            if (jVar != null) {
                bVar = hVar.e(aVar.f84919e, jVar);
                if (bVar != null) {
                    cVar = null;
                } else {
                    e eVar = aVar.b;
                    e eVar2 = aVar.f84917c;
                    List list = aVar.f84918d;
                    List list2 = jVar.f84936a;
                    ArrayList arrayList = new ArrayList(b0.q(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        g gVar = (g) it.next();
                        String str2 = gVar.f84933a;
                        List<d> list3 = gVar.b;
                        ArrayList arrayList2 = new ArrayList(b0.q(list3, i4));
                        for (d dVar : list3) {
                            arrayList2.add(new e(dVar.f84930a, dVar.b));
                            cVar2 = cVar2;
                            it = it;
                        }
                        arrayList.add(new in.swiggy.koordinates.compass.directions.api.e(str2, arrayList2));
                        i4 = 10;
                    }
                    cVar = cVar2;
                    bVar = new in.swiggy.koordinates.compass.directions.api.c(eVar, eVar2, list, arrayList, DirectionsDataOwner.LOCAL);
                }
            } else {
                cVar = null;
                bVar = new b("no_saved_data");
            }
            if (bVar == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar2 = aVar;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aVar2 = directionsRepositoryImpl$fetchLocalData$1.f84873a;
            l.b(bVar);
            cVar = null;
        }
        in.swiggy.koordinates.compass.directions.api.d dVar2 = (in.swiggy.koordinates.compass.directions.api.d) bVar;
        if (dVar2 instanceof in.swiggy.koordinates.compass.directions.api.c) {
            ArrayList arrayList3 = ((in.swiggy.koordinates.compass.directions.api.c) dVar2).f84896d;
            ArrayList<in.swiggy.koordinates.compass.directions.api.e> arrayList4 = new ArrayList();
            for (Object obj : arrayList3) {
                if (!((in.swiggy.koordinates.compass.directions.api.e) obj).b.isEmpty()) {
                    arrayList4.add(obj);
                }
            }
            ArrayList arrayList5 = new ArrayList(b0.q(arrayList4, 10));
            for (in.swiggy.koordinates.compass.directions.api.e eVar3 : arrayList4) {
                arrayList5.add(new in.swiggy.koordinates.compass.directions.api.e(eVar3.f84898a, this.f84888f.k(eVar3.b)));
            }
            in.swiggy.koordinates.compass.directions.data.c cVarD = arrayList5.isEmpty() ? cVar : d(aVar2, arrayList5, DirectionsDataOwner.LOCAL);
            if (cVarD != null) {
                this.f84889g = arrayList5;
                this.f84890h = aVar2.f84916a;
                return cVarD;
            }
        }
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x018f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0190  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(in.swiggy.koordinates.compass.directions.data.a aVar, ContinuationImpl continuationImpl) {
        DirectionsRepositoryImpl$fetchRemoteData$1 directionsRepositoryImpl$fetchRemoteData$1;
        List list;
        in.swiggy.koordinates.compass.directions.data.a aVar2;
        in.swiggy.koordinates.compass.directions.api.d dVar;
        in.swiggy.koordinates.compass.directions.api.c cVar;
        in.swiggy.koordinates.compass.directions.data.c cVarD;
        in.swiggy.koordinates.compass.directions.data.a aVar3 = aVar;
        if (continuationImpl instanceof DirectionsRepositoryImpl$fetchRemoteData$1) {
            directionsRepositoryImpl$fetchRemoteData$1 = (DirectionsRepositoryImpl$fetchRemoteData$1) continuationImpl;
            int i2 = directionsRepositoryImpl$fetchRemoteData$1.f84880f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                directionsRepositoryImpl$fetchRemoteData$1.f84880f = i2 - Integer.MIN_VALUE;
            } else {
                directionsRepositoryImpl$fetchRemoteData$1 = new DirectionsRepositoryImpl$fetchRemoteData$1(this, continuationImpl);
            }
        } else {
            directionsRepositoryImpl$fetchRemoteData$1 = new DirectionsRepositoryImpl$fetchRemoteData$1(this, continuationImpl);
        }
        Object objA = directionsRepositoryImpl$fetchRemoteData$1.f84878d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = directionsRepositoryImpl$fetchRemoteData$1.f84880f;
        if (i3 == 0) {
            l.b(objA);
            directionsRepositoryImpl$fetchRemoteData$1.f84876a = aVar3;
            directionsRepositoryImpl$fetchRemoteData$1.f84880f = 1;
            objA = this.b.a(aVar3, directionsRepositoryImpl$fetchRemoteData$1);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            aVar3 = directionsRepositoryImpl$fetchRemoteData$1.f84876a;
            l.b(objA);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = directionsRepositoryImpl$fetchRemoteData$1.f84877c;
            dVar = directionsRepositoryImpl$fetchRemoteData$1.b;
            aVar2 = directionsRepositoryImpl$fetchRemoteData$1.f84876a;
            l.b(objA);
        }
        cVar = (in.swiggy.koordinates.compass.directions.api.c) dVar;
        cVarD = d(aVar2, list, cVar.f84897e);
        if (cVarD != null) {
            return cVarD;
        }
        this.f84889g = list;
        this.f84890h = aVar2.f84916a;
        return new in.swiggy.koordinates.compass.directions.data.c(((in.swiggy.koordinates.compass.directions.api.e) CollectionsKt.U(list)).b, cVar.f84897e, androidx.compose.ui.unit.a.q("route_id", ((in.swiggy.koordinates.compass.directions.api.e) CollectionsKt.U(list)).f84898a));
        in.swiggy.koordinates.compass.directions.api.d dVar2 = (in.swiggy.koordinates.compass.directions.api.d) objA;
        if (dVar2 instanceof b) {
            return new in.swiggy.koordinates.compass.directions.data.b(((b) dVar2).f84893a);
        }
        if (!(dVar2 instanceof in.swiggy.koordinates.compass.directions.api.c)) {
            p.j();
            return null;
        }
        in.swiggy.koordinates.compass.directions.api.c cVar2 = (in.swiggy.koordinates.compass.directions.api.c) dVar2;
        ArrayList<in.swiggy.koordinates.compass.directions.api.e> arrayList = cVar2.f84896d;
        ArrayList<in.swiggy.koordinates.compass.directions.api.e> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((in.swiggy.koordinates.compass.directions.api.e) obj).b.isEmpty()) {
                arrayList2.add(obj);
            }
        }
        int i4 = 10;
        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
        for (in.swiggy.koordinates.compass.directions.api.e eVar : arrayList2) {
            arrayList3.add(new in.swiggy.koordinates.compass.directions.api.e(eVar.f84898a, this.f84888f.k(eVar.b)));
        }
        if (arrayList3.isEmpty()) {
            return new in.swiggy.koordinates.compass.directions.data.b("empty_routes");
        }
        String str = aVar3.f84916a;
        String str2 = aVar3.f84919e;
        directionsRepositoryImpl$fetchRemoteData$1.f84876a = aVar3;
        directionsRepositoryImpl$fetchRemoteData$1.b = cVar2;
        directionsRepositoryImpl$fetchRemoteData$1.f84877c = arrayList3;
        directionsRepositoryImpl$fetchRemoteData$1.f84880f = 2;
        h hVar = this.f84885c;
        hVar.getClass();
        ArrayList arrayList4 = new ArrayList(b0.q(arrayList, 10));
        for (in.swiggy.koordinates.compass.directions.api.e eVar2 : arrayList) {
            String str3 = eVar2.f84898a;
            List<e> list2 = eVar2.b;
            ArrayList arrayList5 = new ArrayList(b0.q(list2, i4));
            for (e eVar3 : list2) {
                arrayList5.add(new d(eVar3.f85061a, eVar3.b));
                str2 = str2;
                aVar3 = aVar3;
                dVar2 = dVar2;
            }
            arrayList4.add(new g(str3, arrayList5));
            aVar3 = aVar3;
            i4 = 10;
        }
        in.swiggy.koordinates.compass.directions.data.a aVar4 = aVar3;
        in.swiggy.koordinates.compass.directions.api.d dVar3 = dVar2;
        j jVar = new j(str, str2, arrayList4);
        r rVar = (r) hVar.f1918c;
        rVar.getClass();
        String strD = rVar.d(j.Companion.serializer(), jVar);
        in.swiggy.android.track.viewmodels.v3.directions.a aVar5 = (in.swiggy.android.track.viewmodels.v3.directions.a) ((in.swiggy.koordinates.compass.directions.dataSource.storage.a) hVar.b);
        aVar5.getClass();
        com.facebook.appevents.internal.e.P((SharedPreferences) ((Lazy) aVar5.f67855a).getF87262a(), str, strD);
        if (Unit.f87273a != coroutineSingletons) {
            list = arrayList3;
            aVar2 = aVar4;
            dVar = dVar3;
            cVar = (in.swiggy.koordinates.compass.directions.api.c) dVar;
            cVarD = d(aVar2, list, cVar.f84897e);
            if (cVarD != null) {
                return cVarD;
            }
            this.f84889g = list;
            this.f84890h = aVar2.f84916a;
            return new in.swiggy.koordinates.compass.directions.data.c(((in.swiggy.koordinates.compass.directions.api.e) CollectionsKt.U(list)).b, cVar.f84897e, androidx.compose.ui.unit.a.q("route_id", ((in.swiggy.koordinates.compass.directions.api.e) CollectionsKt.U(list)).f84898a));
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(in.swiggy.koordinates.compass.directions.data.a aVar, ContinuationImpl continuationImpl) {
        DirectionsRepositoryImpl$getDirections$1 directionsRepositoryImpl$getDirections$1;
        in.swiggy.koordinates.compass.directions.data.c cVarD;
        if (continuationImpl instanceof DirectionsRepositoryImpl$getDirections$1) {
            directionsRepositoryImpl$getDirections$1 = (DirectionsRepositoryImpl$getDirections$1) continuationImpl;
            int i2 = directionsRepositoryImpl$getDirections$1.f84883d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                directionsRepositoryImpl$getDirections$1.f84883d = i2 - Integer.MIN_VALUE;
            } else {
                directionsRepositoryImpl$getDirections$1 = new DirectionsRepositoryImpl$getDirections$1(this, continuationImpl);
            }
        } else {
            directionsRepositoryImpl$getDirections$1 = new DirectionsRepositoryImpl$getDirections$1(this, continuationImpl);
        }
        Object objA = directionsRepositoryImpl$getDirections$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = directionsRepositoryImpl$getDirections$1.f84883d;
        if (i3 == 0) {
            l.b(objA);
            if (Intrinsics.e(this.f84890h, aVar.f84916a)) {
                List list = this.f84889g;
                List list2 = list;
                cVarD = (list2 == null || list2.isEmpty()) ? null : d(aVar, list, DirectionsDataOwner.IN_MEMORY);
                if (cVarD != null) {
                    this.f84889g = null;
                    this.f84890h = null;
                }
                if (cVarD != null) {
                    return cVarD;
                }
                directionsRepositoryImpl$getDirections$1.f84881a = aVar;
                directionsRepositoryImpl$getDirections$1.f84883d = 1;
                objA = a(aVar, directionsRepositoryImpl$getDirections$1);
                if (objA != obj) {
                }
            }
            this.f84889g = null;
            this.f84890h = null;
            cVarD = null;
            if (cVarD != null) {
                return cVarD;
            }
            directionsRepositoryImpl$getDirections$1.f84881a = aVar;
            directionsRepositoryImpl$getDirections$1.f84883d = 1;
            objA = a(aVar, directionsRepositoryImpl$getDirections$1);
            if (objA != obj) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                l.b(objA);
                return objA;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        aVar = directionsRepositoryImpl$getDirections$1.f84881a;
        l.b(objA);
        in.swiggy.koordinates.compass.directions.data.d dVar = (in.swiggy.koordinates.compass.directions.data.d) objA;
        if (dVar != null) {
            return dVar;
        }
        directionsRepositoryImpl$getDirections$1.f84881a = null;
        directionsRepositoryImpl$getDirections$1.f84883d = 2;
        Object objB = b(aVar, directionsRepositoryImpl$getDirections$1);
        return objB == obj ? obj : objB;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x010b  */
    /* JADX WARN: Code duplicated, block: B:41:0x012b  */
    public final in.swiggy.koordinates.compass.directions.data.c d(in.swiggy.koordinates.compass.directions.data.a aVar, List list, DirectionsDataOwner directionsDataOwner) {
        in.swiggy.koordinates.compass.directions.data.c cVar;
        int i2;
        e eVar;
        int i3;
        int i4;
        double dB;
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((in.swiggy.koordinates.compass.directions.api.e) it.next()).b);
        }
        e eVar2 = aVar.b;
        Iterator it2 = arrayList.iterator();
        int i5 = 0;
        while (true) {
            if (!it2.hasNext()) {
                cVar = null;
                i2 = -1;
                break;
            }
            Object next = it2.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            List list3 = (List) next;
            f fVar = (f) this.f84887e.b;
            list3.getClass();
            Iterator it3 = list3.iterator();
            e eVar3 = null;
            int i7 = 0;
            int i8 = -1;
            cVar = null;
            double d2 = -1.0d;
            while (it3.hasNext()) {
                Object next2 = it3.next();
                int i9 = i7 + 1;
                if (i7 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                e eVar4 = (e) next2;
                Iterator it4 = it2;
                if (i7 < list3.size() - 1) {
                    e eVar5 = (e) list3.get(i9);
                    if (Intrinsics.e(eVar4, eVar5)) {
                        i3 = i9;
                        i4 = i5;
                    } else {
                        i3 = i9;
                        i4 = i5;
                        double dU = in.swiggy.android.imshoppinglist.databinding.f.U(eVar2.f85061a);
                        double dU2 = in.swiggy.android.imshoppinglist.databinding.f.U(eVar2.b);
                        double d3 = eVar4.f85061a;
                        double d4 = eVar4.b;
                        double dU3 = in.swiggy.android.imshoppinglist.databinding.f.U(d3);
                        double dU4 = in.swiggy.android.imshoppinglist.databinding.f.U(d4);
                        double d5 = eVar5.f85061a;
                        double d6 = eVar5.b;
                        double dU5 = in.swiggy.android.imshoppinglist.databinding.f.U(d5) - dU3;
                        double dU6 = in.swiggy.android.imshoppinglist.databinding.f.U(d6) - dU4;
                        double d7 = (((dU2 - dU4) * dU6) + ((dU - dU3) * dU5)) / ((dU6 * dU6) + (dU5 * dU5));
                        if (d7 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            if (d7 >= 1.0d) {
                                eVar4 = eVar5;
                            } else {
                                double d8 = eVar4.f85061a;
                                eVar4 = new e(((eVar5.f85061a - d8) * d7) + d8, ((d6 - d4) * d7) + d4);
                            }
                        }
                        dB = fVar.b(eVar2, eVar4);
                        if (d2 != -1.0d || dB < d2) {
                            d2 = dB;
                            eVar3 = eVar4;
                            i8 = i7;
                        }
                    }
                    dB = fVar.b(eVar2, eVar4);
                    if (d2 != -1.0d) {
                        d2 = dB;
                        eVar3 = eVar4;
                        i8 = i7;
                    }
                } else {
                    i3 = i9;
                    i4 = i5;
                    it3 = it3;
                }
                it3 = it3;
                i5 = i4;
                it2 = it4;
                i7 = i3;
            }
            Iterator it5 = it2;
            int i10 = i5;
            if (eVar3 == null) {
                eVar = null;
            } else {
                int size = list3.size();
                double d9 = -1.0d;
                int i11 = -1;
                while (i8 < size) {
                    double dB2 = fVar.b(eVar3, (e) list3.get(i8));
                    if (d9 == -1.0d || dB2 < d9) {
                        d9 = dB2;
                        i11 = i8;
                    }
                    i8++;
                }
                if (i11 == -1 || i11 >= list3.size()) {
                    eVar = null;
                } else {
                    eVar = (e) list3.get(i11);
                }
            }
            if (eVar != null && this.f84886d.b(eVar2, eVar) < this.f84884a) {
                i2 = i10;
                break;
            }
            i5 = i6;
            it2 = it5;
        }
        if (i2 == -1) {
            return cVar;
        }
        List list4 = (List) arrayList.get(i2);
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList2.remove(i2);
        arrayList2.add(0, list4);
        this.f84889g = list;
        this.f84890h = aVar.f84916a;
        return new in.swiggy.koordinates.compass.directions.data.c(list4, directionsDataOwner, androidx.compose.ui.unit.a.q("route_id", ((in.swiggy.koordinates.compass.directions.api.e) list.get(i2)).f84898a));
    }
}
