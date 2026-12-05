package in.swiggy.android.smart_filters;

import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f64443d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f64445f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f64441a = new HashMap();
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f64442c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f64444e = true;

    public final void a() {
        this.f64441a.clear();
        this.b.clear();
        this.f64443d = false;
        this.f64445f = false;
    }

    public final void b() {
        this.f64445f = true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    public final void c(in.swiggy.android.tejas.feature.listing.navigation.model.d dVar) {
        String id;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        Object next;
        Tab data;
        if (dVar == null || (cVarB = dVar.b()) == null || (listE = cVarB.e()) == null) {
            id = "";
        } else {
            Iterator it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((TabEntity) next).getData().isSelected());
            TabEntity tabEntity = (TabEntity) next;
            if (tabEntity == null || (data = tabEntity.getData()) == null || (id = data.getId()) == null) {
                id = "";
            }
        }
        this.f64442c = id;
    }
}
