package in.swiggy.android.instamart.usecase;

import in.swiggy.android.instamart.models.PageContext;
import in.swiggy.android.instamart.repository.e;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.LinkedHashMap;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f54165a;
    public final in.swiggy.koordinates.compass.core.b b;

    public a(e eVar, in.swiggy.koordinates.compass.core.b bVar) {
        eVar.getClass();
        bVar.getClass();
        this.f54165a = eVar;
        this.b = bVar;
    }

    public final n a(in.swiggy.android.instamart.models.b bVar) {
        bVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = bVar.f53975f;
        if (str != null) {
            linkedHashMap.put("sec_pod_id", str);
        }
        String str2 = bVar.f53976g;
        if (str2 != null) {
            linkedHashMap.put("metainfo", str2);
        }
        String str3 = bVar.f53973d;
        if (str3 != null) {
            linkedHashMap.put("contextual_discovery.query", str3);
        }
        String str4 = bVar.f53977h;
        if (str4 != null) {
            linkedHashMap.put("contextual_discovery.theme_id", str4);
        }
        String str5 = bVar.b;
        if (str5 != null) {
            linkedHashMap.put("contextual_discovery.category_id", str5);
        }
        PageContext pageContext = bVar.f53972c;
        if (pageContext != null) {
            linkedHashMap.put("contextual_discovery.page_context", pageContext.getValue());
        }
        in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) this.b;
        return e.d(this.f54165a, "contextual_discovery", ((j) cVar.f85010f.getValue()).f84864a.f85061a, ((j) cVar.f85010f.getValue()).f84864a.b, null, bVar.f53974e, null, bVar.f53971a, null, linkedHashMap, 552);
    }
}
