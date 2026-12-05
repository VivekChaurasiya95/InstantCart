package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f35141a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f35142c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f35143d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j0 f35144e = new j0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.widget.compose.kit.q1 f35145f;

    public final void a() {
        this.f35141a = false;
        this.b = false;
        this.f35145f = null;
        this.f35142c.clear();
        this.f35143d.clear();
        this.f35144e = new j0();
    }

    public final void b(Iterable iterable) {
        List listE0 = CollectionsKt.E0(iterable);
        Set setI0 = CollectionsKt.I0(listE0);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f35143d;
        for (Object obj : arrayList2) {
            if (setI0.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        Set setI1 = CollectionsKt.I0(arrayList);
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listE0) {
            if (!setI1.contains((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        arrayList2.addAll(arrayList3);
    }
}
