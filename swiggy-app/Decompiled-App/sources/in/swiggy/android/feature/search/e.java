package in.swiggy.android.feature.search;

import in.swiggy.android.discovery.usecases.u1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.listingkit.handlers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f50233a;

    public e(f fVar) {
        this.f50233a = fVar;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void I2(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        f fVar = this.f50233a;
        in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) fVar.f50254i.b;
        if (bVar == null) {
            return;
        }
        in.swiggy.android.widget.primaryfilters.internal.e eVar = aVar instanceof in.swiggy.android.widget.primaryfilters.internal.e ? (in.swiggy.android.widget.primaryfilters.internal.e) aVar : null;
        if (eVar == null) {
            return;
        }
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar2 = eVar.f76427a;
        if ((cVar instanceof in.swiggy.android.widget.primaryfilters.internal.g) && bVar.F.contains(eVar) && ((Boolean) fVar.f50249d.invoke()).booleanValue()) {
            String strG = eVar2.g();
            com.payu.crashlogger.request.h hVar = fVar.s;
            boolean z = !eVar2.p();
            hVar.getClass();
            strG.getClass();
            HashMap map = hVar.f25130a;
            Set setKeySet = map.keySet();
            setKeySet.getClass();
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                map.put((String) it.next(), Boolean.FALSE);
            }
            map.put(strG, Boolean.valueOf(z));
            ((u1) fVar.x.getF87262a()).c(cVar, eVar, null);
            com.payu.crashlogger.request.h hVar2 = fVar.s;
            hVar2.getClass();
            List list = bVar.F;
            ArrayList<in.swiggy.android.widget.primaryfilters.internal.e> arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof in.swiggy.android.widget.primaryfilters.internal.e) {
                    arrayList.add(obj);
                }
            }
            for (in.swiggy.android.widget.primaryfilters.internal.e eVar3 : arrayList) {
                hVar2.f25130a.put(eVar3.f76427a.g(), Boolean.valueOf(eVar3.f76427a.p()));
            }
        }
    }
}
