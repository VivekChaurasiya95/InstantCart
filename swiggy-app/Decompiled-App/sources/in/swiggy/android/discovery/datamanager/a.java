package in.swiggy.android.discovery.datamanager;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f41783a;
    public volatile String b;

    public a(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f41783a = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v0 */
    public final void a(i iVar) {
        ?? arrayList;
        iVar.getClass();
        List listG = iVar.g();
        if (listG != null) {
            arrayList = new ArrayList();
            for (Object obj : listG) {
                if (obj instanceof BottomBarEntity) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = EmptyList.f87280a;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterable iterable = (Iterable) arrayList;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (Intrinsics.e(((BottomBarEntity) it.next()).getData().getBlIdentifier(), "NAV_TYPE_FOOD")) {
                    return;
                }
            }
        }
        if (StringsKt.T(iVar.f()) || !Intrinsics.e(iVar.f(), this.b)) {
            this.b = iVar.f();
            this.f41783a.h("food_nav_tile_missing", p0.g(new Pair("is_food_tile_present", Boolean.FALSE), new Pair("nav_bl_identifiers", CollectionsKt.b0(iterable, ",", null, null, new in.swiggy.android.dagger.generated.c(23), 30)), new Pair("nav_tab_count", Integer.valueOf(arrayList.size()))));
        }
    }
}
