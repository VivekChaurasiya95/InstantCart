package in.swiggy.koordinates.addressDefaulting.impl;

import com.moengage.core.internal.repository.e;
import in.swiggy.koordinates.addressDefaulting.models.GpsOffReason;
import in.swiggy.koordinates.addressDefaulting.models.LastKnownLocationType;
import in.swiggy.koordinates.addressDefaulting.models.f;
import in.swiggy.koordinates.addressDefaulting.models.g;
import in.swiggy.koordinates.addressDefaulting.models.h;
import in.swiggy.koordinates.addressDefaulting.models.i;
import in.swiggy.koordinates.addressDefaulting.models.j;
import in.swiggy.koordinates.addressDefaulting.models.l;
import in.swiggy.koordinates.addressDefaulting.models.m;
import in.swiggy.koordinates.addressDefaulting.models.o;
import in.swiggy.koordinates.addressDefaulting.models.p;
import in.swiggy.koordinates.core.AddressAnnotations;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.koordinates.addressDefaulting.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f84778a;
    public final in.swiggy.koordinates.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.koordinates.addressDefaulting.models.a f84779c;

    public b(e eVar, in.swiggy.koordinates.core.b bVar, in.swiggy.koordinates.addressDefaulting.models.a aVar) {
        this.f84778a = eVar;
        this.b = bVar;
        this.f84779c = aVar;
    }

    @Override // in.swiggy.koordinates.addressDefaulting.a
    public final i a(List list, in.swiggy.koordinates.core.e eVar, double d2) {
        list.getClass();
        if (list.isEmpty()) {
            return new h(eVar, p.f84812f);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        in.swiggy.koordinates.addressDefaulting.models.a aVar = this.f84779c;
        double d3 = aVar.b + d2;
        double d4 = aVar.f84782a + d2;
        for (in.swiggy.koordinates.core.a aVar2 : CollectionsKt.s0(new androidx.camera.core.internal.compat.workaround.a(new in.swiggy.android.widget.text.info.widget.compose.b(7, this, eVar, this.b), 5), list)) {
            double dC = this.f84778a.c(aVar2.d(), eVar);
            if (dC < d4) {
                arrayList.add(aVar2);
            }
            if (dC < d3) {
                arrayList2.add(aVar2);
            }
        }
        if (arrayList.isEmpty()) {
            return !arrayList2.isEmpty() ? d(arrayList2, list, eVar, false) : new h(eVar, p.f84814h);
        }
        return d(arrayList, list, eVar, true);
    }

    @Override // in.swiggy.koordinates.addressDefaulting.a
    public final i b(List list, List list2, in.swiggy.koordinates.core.e eVar, GpsOffReason gpsOffReason) {
        Object obj;
        Object next;
        j jVar;
        Object next2;
        list.getClass();
        list2.getClass();
        eVar.getClass();
        gpsOffReason.getClass();
        Iterator it = list2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            o oVar = (o) next;
            if ((oVar instanceof m) && ((m) oVar).b() == LastKnownLocationType.LAST_DELIVERED_ADDRESS) {
                break;
            }
        }
        o oVar2 = (o) next;
        if (oVar2 != null) {
            return new in.swiggy.koordinates.addressDefaulting.models.d(((m) oVar2).a(), l.f84806c);
        }
        if (list.isEmpty()) {
            return in.swiggy.koordinates.addressDefaulting.models.c.f84787a;
        }
        int i2 = a.f84777a[gpsOffReason.ordinal()];
        if (i2 == 1) {
            jVar = j.f84794c;
        } else if (i2 == 2) {
            jVar = j.f84798g;
        } else {
            if (i2 != 3) {
                androidx.work.impl.model.p.j();
                return null;
            }
            jVar = j.f84799h;
        }
        List list3 = list;
        Iterator it2 = list3.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((in.swiggy.koordinates.core.a) next2).a() != AddressAnnotations.HOME);
        in.swiggy.koordinates.core.a aVar = (in.swiggy.koordinates.core.a) next2;
        if (aVar != null) {
            return new in.swiggy.koordinates.addressDefaulting.models.d(aVar, jVar);
        }
        for (Object obj2 : list3) {
            if (((in.swiggy.koordinates.core.a) obj2).a() == AddressAnnotations.WORK) {
                obj = obj2;
                break;
            }
        }
        in.swiggy.koordinates.core.a aVar2 = (in.swiggy.koordinates.core.a) obj;
        return aVar2 != null ? new in.swiggy.koordinates.addressDefaulting.models.d(aVar2, jVar) : new in.swiggy.koordinates.addressDefaulting.models.d((in.swiggy.koordinates.core.a) list.get(0), jVar);
    }

    public final double c(in.swiggy.koordinates.core.e eVar, in.swiggy.koordinates.core.a aVar, in.swiggy.koordinates.core.b bVar) {
        Float fE = aVar.e();
        if (fE == null) {
            return Double.MAX_VALUE;
        }
        return (this.f84778a.c(eVar, aVar.d()) * ((double) bVar.f85046a)) + ((double) (fE.floatValue() * bVar.b));
    }

    public final i d(ArrayList arrayList, List list, in.swiggy.koordinates.core.e eVar, boolean z) {
        in.swiggy.koordinates.addressDefaulting.models.a aVar;
        Object next;
        p pVar = z ? p.f84816j : p.n;
        if (arrayList.size() == 1) {
            return new g((in.swiggy.koordinates.core.a) arrayList.get(0), pVar);
        }
        AddressAnnotations addressAnnotationsA = ((in.swiggy.koordinates.core.a) arrayList.get(0)).a();
        AddressAnnotations addressAnnotations = AddressAnnotations.FNF;
        if (addressAnnotationsA != addressAnnotations && ((in.swiggy.koordinates.core.a) arrayList.get(1)).a() == addressAnnotations) {
            return new g((in.swiggy.koordinates.core.a) arrayList.get(0), pVar);
        }
        if (((in.swiggy.koordinates.core.a) arrayList.get(0)).e() == null) {
            return new g((in.swiggy.koordinates.core.a) CollectionsKt.s0(new androidx.camera.core.internal.compat.workaround.a(new in.swiggy.grouporder.screens.b(1, this, eVar), 6), list).get(0), p.f84815i);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            aVar = this.f84779c;
            if (!zHasNext) {
                break;
            }
            Object next2 = it.next();
            Float fE = ((in.swiggy.koordinates.core.a) next2).e();
            if (fE != null && fE.floatValue() <= aVar.f84783c) {
                arrayList2.add(next2);
            }
        }
        int size = arrayList2.size();
        if (size == 0) {
            return new f((in.swiggy.koordinates.core.a) arrayList.get(0), arrayList, z ? j.f84804m : j.o);
        }
        if (size == 1) {
            return new g((in.swiggy.koordinates.core.a) arrayList2.get(0), z ? p.f84809c : p.f84811e);
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            Float fE2 = ((in.swiggy.koordinates.core.a) next).e();
            if (fE2 != null && fE2.floatValue() <= aVar.f84784d) {
                break;
            }
        }
        in.swiggy.koordinates.core.a aVar2 = (in.swiggy.koordinates.core.a) next;
        if (aVar2 != null) {
            return new g(aVar2, z ? p.b : p.f84810d);
        }
        return new f((in.swiggy.koordinates.core.a) arrayList.get(0), arrayList, z ? j.f84803l : j.n);
    }
}
