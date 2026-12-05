package androidx.work.impl.constraints;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import androidx.work.impl.model.s;
import androidx.work.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12548a;

    public j(androidx.work.impl.constraints.trackers.k kVar) {
        e eVar;
        kVar.getClass();
        androidx.work.impl.constraints.controllers.c cVar = new androidx.work.impl.constraints.controllers.c(kVar.b, 0);
        androidx.work.impl.constraints.controllers.c cVar2 = new androidx.work.impl.constraints.controllers.c(kVar.f12569c);
        androidx.work.impl.constraints.controllers.c cVar3 = new androidx.work.impl.constraints.controllers.c(kVar.f12571e, 4);
        androidx.work.impl.constraints.trackers.e eVar2 = kVar.f12570d;
        androidx.work.impl.constraints.controllers.c cVar4 = new androidx.work.impl.constraints.controllers.c(eVar2, 2);
        androidx.work.impl.constraints.controllers.c cVar5 = new androidx.work.impl.constraints.controllers.c(eVar2, 3);
        androidx.work.impl.constraints.controllers.f fVar = new androidx.work.impl.constraints.controllers.f(eVar2);
        androidx.work.impl.constraints.controllers.e eVar3 = new androidx.work.impl.constraints.controllers.e(eVar2);
        if (Build.VERSION.SDK_INT >= 28) {
            Context context = kVar.f12568a;
            String str = l.f12551a;
            context.getClass();
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            eVar = new e((ConnectivityManager) systemService);
        } else {
            eVar = null;
        }
        this.f12548a = x.v(new androidx.work.impl.constraints.controllers.d[]{cVar, cVar2, cVar3, cVar4, cVar5, fVar, eVar3, eVar});
    }

    public final boolean a(s sVar) {
        List list = this.f12548a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((androidx.work.impl.constraints.controllers.d) obj).a(sVar)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            r.e().a(l.f12551a, "Work " + sVar.f12654a + " constrained by " + CollectionsKt.b0(arrayList, null, null, null, WorkConstraintsTracker$areAllConstraintsMet$1.b, 31));
        }
        return arrayList.isEmpty();
    }

    public final kotlinx.coroutines.flow.g b(s sVar) {
        sVar.getClass();
        List list = this.f12548a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((androidx.work.impl.constraints.controllers.d) obj).c(sVar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((androidx.work.impl.constraints.controllers.d) it.next()).b(sVar.f12662j));
        }
        return kotlinx.coroutines.flow.i.i(new i((kotlinx.coroutines.flow.g[]) CollectionsKt.E0(arrayList2).toArray(new kotlinx.coroutines.flow.g[0])));
    }
}
