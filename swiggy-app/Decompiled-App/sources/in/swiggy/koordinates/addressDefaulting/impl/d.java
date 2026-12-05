package in.swiggy.koordinates.addressDefaulting.impl;

import androidx.compose.animation.core.v1;
import com.moengage.core.internal.repository.e;
import com.swiggy.app.core.deviceid.lib.info.j;
import in.swiggy.koordinates.addressDefaulting.models.GpsOffReason;
import in.swiggy.koordinates.addressDefaulting.models.LastKnownLocationType;
import in.swiggy.koordinates.addressDefaulting.models.f;
import in.swiggy.koordinates.addressDefaulting.models.g;
import in.swiggy.koordinates.addressDefaulting.models.h;
import in.swiggy.koordinates.addressDefaulting.models.i;
import in.swiggy.koordinates.addressDefaulting.models.k;
import in.swiggy.koordinates.addressDefaulting.models.m;
import in.swiggy.koordinates.addressDefaulting.models.n;
import in.swiggy.koordinates.addressDefaulting.models.o;
import in.swiggy.koordinates.addressDefaulting.models.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d implements in.swiggy.koordinates.addressDefaulting.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f84781a;
    public final in.swiggy.koordinates.addressDefaulting.models.b b;

    public d(e eVar, in.swiggy.koordinates.addressDefaulting.models.b bVar) {
        this.f84781a = eVar;
        this.b = bVar;
    }

    public static i c(ArrayList arrayList, j jVar, v1 v1Var) {
        int i2;
        if (arrayList.isEmpty()) {
            return null;
        }
        Float fE = ((in.swiggy.koordinates.core.a) arrayList.get(0)).e();
        float fFloatValue = fE != null ? fE.floatValue() : 100.0f;
        if (arrayList.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = arrayList.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (Intrinsics.c(((in.swiggy.koordinates.core.a) it.next()).e(), fFloatValue) && (i2 = i2 + 1) < 0) {
                    a0.o();
                    throw null;
                }
            }
        }
        if (i2 == 1) {
            return new g((in.swiggy.koordinates.core.a) arrayList.get(0), jVar);
        }
        List listS0 = CollectionsKt.s0(new androidx.camera.core.streamsharing.a(new c(0), 14), arrayList);
        return new f((in.swiggy.koordinates.core.a) listS0.get(0), listS0, v1Var);
    }

    @Override // in.swiggy.koordinates.addressDefaulting.a
    public final i a(List list, in.swiggy.koordinates.core.e eVar, double d2) {
        p pVar = p.f84813g;
        list.getClass();
        if (list.isEmpty()) {
            return new h(eVar, pVar);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        in.swiggy.koordinates.addressDefaulting.models.b bVar = this.b;
        double d3 = bVar.f84785a + d2;
        double d4 = bVar.b + d2;
        double d5 = bVar.f84786c + d2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.koordinates.core.a aVar = (in.swiggy.koordinates.core.a) it.next();
            double dC = this.f84781a.c(aVar.d(), eVar);
            if (dC <= d3) {
                arrayList.add(aVar);
            }
            if (dC <= d4) {
                arrayList2.add(aVar);
            }
            if (dC <= d5) {
                arrayList3.add(aVar);
            }
        }
        if (arrayList.size() > 1) {
            e0.t(arrayList, new in.swiggy.android.feature.address.a(27));
        }
        if (arrayList2.size() > 1) {
            e0.t(arrayList2, new in.swiggy.android.feature.address.a(28));
        }
        if (arrayList3.size() > 1) {
            e0.t(arrayList3, new in.swiggy.android.feature.address.a(29));
        }
        i iVarC = c(arrayList, p.f84817k, in.swiggy.koordinates.addressDefaulting.models.j.f84800i);
        if (iVarC != null) {
            return iVarC;
        }
        i iVarC2 = c(arrayList2, p.f84818l, in.swiggy.koordinates.addressDefaulting.models.j.f84801j);
        if (iVarC2 != null) {
            return iVarC2;
        }
        i iVarC3 = c(arrayList3, p.f84819m, in.swiggy.koordinates.addressDefaulting.models.j.f84802k);
        return iVarC3 == null ? new h(eVar, pVar) : iVarC3;
    }

    @Override // in.swiggy.koordinates.addressDefaulting.a
    public final i b(List list, List list2, in.swiggy.koordinates.core.e eVar, GpsOffReason gpsOffReason) {
        Object next;
        Object next2;
        Object next3;
        in.swiggy.koordinates.addressDefaulting.models.j jVar = in.swiggy.koordinates.addressDefaulting.models.j.f84795d;
        list.getClass();
        list2.getClass();
        eVar.getClass();
        gpsOffReason.getClass();
        List list3 = list2;
        Iterator it = list3.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            o oVar = (o) next;
            if ((oVar instanceof m) && ((m) oVar).b() == LastKnownLocationType.LAST_KNOWN_ADDRESS) {
                break;
            }
        }
        o oVar2 = (o) next;
        if (oVar2 != null) {
            return new in.swiggy.koordinates.addressDefaulting.models.d(((m) oVar2).a(), jVar);
        }
        Iterator it2 = list3.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            o oVar3 = (o) next2;
            if ((oVar3 instanceof n) && ((n) oVar3).b() == LastKnownLocationType.LAST_KNOWN_LAT_LNG) {
                break;
            }
        }
        o oVar4 = (o) next2;
        if (oVar4 != null) {
            return new in.swiggy.koordinates.addressDefaulting.models.e((n) oVar4, jVar);
        }
        Iterator it3 = list3.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
            o oVar5 = (o) next3;
            if ((oVar5 instanceof m) && ((m) oVar5).b() == LastKnownLocationType.LAST_DELIVERED_ADDRESS) {
                break;
            }
        }
        o oVar6 = (o) next3;
        if (oVar6 != null) {
            return new in.swiggy.koordinates.addressDefaulting.models.d(((m) oVar6).a(), k.f84805c);
        }
        if (list.isEmpty()) {
            return new in.swiggy.koordinates.addressDefaulting.models.e(new n(eVar, LastKnownLocationType.FALLBACK_LAT_LNG), in.swiggy.koordinates.addressDefaulting.models.j.f84796e);
        }
        Iterator it4 = list.iterator();
        if (!it4.hasNext()) {
            retrofit2.b.a();
            return null;
        }
        Object next4 = it4.next();
        if (it4.hasNext()) {
            long jB = ((in.swiggy.koordinates.core.a) next4).b();
            do {
                Object next5 = it4.next();
                long jB2 = ((in.swiggy.koordinates.core.a) next5).b();
                if (jB < jB2) {
                    next4 = next5;
                    jB = jB2;
                }
            } while (it4.hasNext());
        }
        return new in.swiggy.koordinates.addressDefaulting.models.d((in.swiggy.koordinates.core.a) next4, in.swiggy.koordinates.addressDefaulting.models.j.f84797f);
    }
}
