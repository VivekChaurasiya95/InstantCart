package in.swiggy.android.instamart_widgets.pdp.offerpanel;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f54826a;
    public final dagger.b b;

    public k(dagger.b bVar, dagger.b bVar2) {
        bVar.getClass();
        bVar2.getClass();
        this.f54826a = bVar;
        this.b = bVar2;
    }

    public final j a(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        arrayList.getClass();
        if (z) {
            a aVar = new a(arrayList2, arrayList);
            this.b.injectMembers(aVar);
            aVar.init();
            return aVar;
        }
        j jVar = new j(arrayList2, arrayList);
        this.f54826a.injectMembers(jVar);
        jVar.init();
        return jVar;
    }
}
