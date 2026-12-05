package in.swiggy.android.feature.print.viewmodels;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class y implements in.swiggy.android.feature.print.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f49856a;

    public y(z zVar) {
        this.f49856a = zVar;
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void Z1(LinkedHashMap linkedHashMap) {
        z zVar;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            zVar = this.f49856a;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            for (in.swiggy.android.feature.print.model.i iVar : (List) entry.getValue()) {
                if (!(iVar instanceof in.swiggy.android.feature.print.model.g)) {
                    zVar.f49859f.d(str, iVar);
                    zVar.U3().x1(str, iVar);
                }
            }
        }
        for (Object obj : zVar.r) {
            if (obj instanceof in.swiggy.android.feature.print.interfaces.a) {
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    Iterator it2 = ((List) entry2.getValue()).iterator();
                    while (it2.hasNext()) {
                        ((in.swiggy.android.feature.print.interfaces.a) obj).x1(str2, (in.swiggy.android.feature.print.model.i) it2.next());
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        zVar.Y3();
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void i1(in.swiggy.android.feature.print.model.k kVar) {
        kVar.getClass();
        z zVar = this.f49856a;
        for (Object obj : zVar.r) {
            if (obj instanceof in.swiggy.android.feature.print.interfaces.a) {
                ((in.swiggy.android.feature.print.interfaces.a) obj).i1(kVar);
            }
        }
        zVar.U3().i1(kVar);
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void onError() {
        z zVar = this.f49856a;
        for (Object obj : zVar.r) {
            if (obj instanceof in.swiggy.android.feature.print.interfaces.a) {
                ((in.swiggy.android.feature.print.interfaces.a) obj).onError();
            }
        }
        zVar.U3().onError();
    }

    @Override // in.swiggy.android.feature.print.interfaces.a
    public final void x1(String str, in.swiggy.android.feature.print.model.i iVar) {
        str.getClass();
        iVar.getClass();
        z zVar = this.f49856a;
        for (Object obj : zVar.r) {
            if (obj instanceof in.swiggy.android.feature.print.interfaces.a) {
                ((in.swiggy.android.feature.print.interfaces.a) obj).x1(str, iVar);
            }
        }
        if (iVar instanceof in.swiggy.android.feature.print.model.g) {
            return;
        }
        zVar.f49859f.d(str, iVar);
        zVar.U3().x1(str, iVar);
        zVar.Y3();
    }
}
