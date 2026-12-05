package in.swiggy.koordinates.compass.directions.dataSource;

import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.dls.dodigitalmenu.databinding.f;
import in.swiggy.koordinates.compass.directions.api.DirectionsDataOwner;
import in.swiggy.koordinates.compass.directions.api.b;
import in.swiggy.koordinates.compass.directions.api.d;
import in.swiggy.koordinates.compass.directions.api.models.swiggy.c;
import in.swiggy.koordinates.compass.directions.api.models.swiggy.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f84928a;

    public a(f fVar) {
        this.f84928a = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(in.swiggy.koordinates.compass.directions.data.a aVar, ContinuationImpl continuationImpl) {
        DirectionsRemoteDataSourceImpl$getDirections$1 directionsRemoteDataSourceImpl$getDirections$1;
        if (continuationImpl instanceof DirectionsRemoteDataSourceImpl$getDirections$1) {
            directionsRemoteDataSourceImpl$getDirections$1 = (DirectionsRemoteDataSourceImpl$getDirections$1) continuationImpl;
            int i2 = directionsRemoteDataSourceImpl$getDirections$1.f84924c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                directionsRemoteDataSourceImpl$getDirections$1.f84924c = i2 - Integer.MIN_VALUE;
            } else {
                directionsRemoteDataSourceImpl$getDirections$1 = new DirectionsRemoteDataSourceImpl$getDirections$1(this, continuationImpl);
            }
        } else {
            directionsRemoteDataSourceImpl$getDirections$1 = new DirectionsRemoteDataSourceImpl$getDirections$1(this, continuationImpl);
        }
        Object objB = directionsRemoteDataSourceImpl$getDirections$1.f84923a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = directionsRemoteDataSourceImpl$getDirections$1.f84924c;
        if (i3 == 0) {
            l.b(objB);
            aVar.getClass();
            in.swiggy.koordinates.compass.directions.api.a aVar2 = new in.swiggy.koordinates.compass.directions.api.a(aVar.b, aVar.f84917c, aVar.f84918d);
            directionsRemoteDataSourceImpl$getDirections$1.f84924c = 1;
            objB = b(aVar2, directionsRemoteDataSourceImpl$getDirections$1);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objB);
        }
        return (d) objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(in.swiggy.koordinates.compass.directions.api.a aVar, ContinuationImpl continuationImpl) {
        DirectionsRemoteDataSourceImpl$getSwiggyApiResponse$1 directionsRemoteDataSourceImpl$getSwiggyApiResponse$1;
        Object obj;
        in.swiggy.koordinates.compass.directions.api.a aVar2;
        List list;
        int i2;
        int iCharAt;
        if (continuationImpl instanceof DirectionsRemoteDataSourceImpl$getSwiggyApiResponse$1) {
            directionsRemoteDataSourceImpl$getSwiggyApiResponse$1 = (DirectionsRemoteDataSourceImpl$getSwiggyApiResponse$1) continuationImpl;
            int i3 = directionsRemoteDataSourceImpl$getSwiggyApiResponse$1.f84927d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                directionsRemoteDataSourceImpl$getSwiggyApiResponse$1.f84927d = i3 - Integer.MIN_VALUE;
            } else {
                directionsRemoteDataSourceImpl$getSwiggyApiResponse$1 = new DirectionsRemoteDataSourceImpl$getSwiggyApiResponse$1(this, continuationImpl);
            }
        } else {
            directionsRemoteDataSourceImpl$getSwiggyApiResponse$1 = new DirectionsRemoteDataSourceImpl$getSwiggyApiResponse$1(this, continuationImpl);
        }
        Object objA = directionsRemoteDataSourceImpl$getSwiggyApiResponse$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = directionsRemoteDataSourceImpl$getSwiggyApiResponse$1.f84927d;
        Object obj2 = null;
        int i5 = 1;
        if (i4 == 0) {
            l.b(objA);
            aVar.getClass();
            in.swiggy.koordinates.core.e eVar = aVar.f84891a;
            c cVar = new c(new in.swiggy.koordinates.compass.directions.api.models.swiggy.f(eVar.f85061a, eVar.b));
            in.swiggy.koordinates.core.e eVar2 = aVar.b;
            c cVar2 = new c(new in.swiggy.koordinates.compass.directions.api.models.swiggy.f(eVar2.f85061a, eVar2.b));
            List<in.swiggy.koordinates.core.e> list2 = aVar.f84892c;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            for (in.swiggy.koordinates.core.e eVar3 : list2) {
                arrayList.add(new c(new in.swiggy.koordinates.compass.directions.api.models.swiggy.f(eVar3.f85061a, eVar3.b)));
                obj2 = obj2;
            }
            obj = obj2;
            in.swiggy.koordinates.compass.directions.api.models.swiggy.l lVar = new in.swiggy.koordinates.compass.directions.api.models.swiggy.l(cVar, cVar2, arrayList);
            directionsRemoteDataSourceImpl$getSwiggyApiResponse$1.f84925a = aVar;
            directionsRemoteDataSourceImpl$getSwiggyApiResponse$1.f84927d = 1;
            objA = ((in.swiggy.android.track.viewmodels.v3.directions.a) this.f84928a.f83356a).a(lVar, directionsRemoteDataSourceImpl$getSwiggyApiResponse$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar2 = aVar;
        } else {
            if (i4 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aVar2 = directionsRemoteDataSourceImpl$getSwiggyApiResponse$1.f84925a;
            l.b(objA);
            obj = null;
        }
        in.swiggy.koordinates.compass.directions.api.models.c cVar3 = (in.swiggy.koordinates.compass.directions.api.models.c) objA;
        if (cVar3 instanceof in.swiggy.koordinates.compass.directions.api.models.a) {
            return new b(((in.swiggy.koordinates.compass.directions.api.models.a) cVar3).f84899a);
        }
        if (!(cVar3 instanceof in.swiggy.koordinates.compass.directions.api.models.b)) {
            p.j();
            return obj;
        }
        List list3 = ((in.swiggy.koordinates.compass.directions.api.models.b) cVar3).f84900a.f84913a;
        if (list3.isEmpty()) {
            return new b("empty_routes");
        }
        aVar2.getClass();
        in.swiggy.koordinates.core.e eVar4 = aVar2.f84891a;
        in.swiggy.koordinates.core.e eVar5 = aVar2.b;
        List list4 = aVar2.f84892c;
        List list5 = list3;
        ArrayList arrayList2 = new ArrayList(b0.q(list5, 10));
        Iterator it = list5.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            String str = iVar.f84906a;
            String str2 = iVar.b.f84915a;
            str2.getClass();
            if (StringsKt.T(str2)) {
                list = EmptyList.f87280a;
            } else {
                ArrayList arrayList3 = new ArrayList();
                int length = str2.length();
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i6 < length) {
                    int i9 = i5;
                    int i10 = 0;
                    while (true) {
                        i2 = i6 + 1;
                        int iCharAt2 = str2.charAt(i6) - '@';
                        i9 += iCharAt2 << i10;
                        i10 += 5;
                        if (iCharAt2 < 31) {
                            break;
                        }
                        i6 = i2;
                    }
                    int i11 = ((i9 & 1) != 0 ? ~(i9 >> 1) : i9 >> 1) + i7;
                    int i12 = i5;
                    int i13 = 0;
                    do {
                        int i14 = i2;
                        i2 = i14 + 1;
                        iCharAt = str2.charAt(i14) - '@';
                        i12 += iCharAt << i13;
                        i13 += 5;
                    } while (iCharAt >= 31);
                    i8 += (i12 & 1) != 0 ? ~(i12 >> 1) : i12 >> 1;
                    arrayList3.add(new in.swiggy.koordinates.core.e(((double) i11) * 1.0E-5d, ((double) i8) * 1.0E-5d));
                    it = it;
                    str2 = str2;
                    i7 = i11;
                    i6 = i2;
                    i5 = 1;
                }
                list = arrayList3;
            }
            Iterator it2 = it;
            arrayList2.add(new in.swiggy.koordinates.compass.directions.api.e(str, list));
            it = it2;
            i5 = 1;
        }
        return new in.swiggy.koordinates.compass.directions.api.c(eVar4, eVar5, list4, arrayList2, DirectionsDataOwner.SWIGGY_API);
    }
}
