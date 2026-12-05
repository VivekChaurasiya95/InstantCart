package in.swiggy.android.listingkit.widgets;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55490a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.viewmodelfactoryutils.b f55491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f55492d;

    public c(String str, Map map, in.swiggy.android.viewmodelfactoryutils.b bVar) {
        str.getClass();
        map.getClass();
        bVar.getClass();
        this.f55490a = str;
        this.b = map;
        this.f55491c = bVar;
        this.f55492d = new HashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            a aVar = (a) ((Map.Entry) it.next()).getValue();
            this.f55492d.put(aVar.c(), new in.swiggy.android.mvvm.recyclerview.adapter.a(225, aVar.b()));
        }
    }

    public static /* synthetic */ d b(c cVar, int i2, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine, int i3) {
        BusinessLine businessLine2;
        HashMap map3;
        if ((i3 & 4) != 0) {
            map = null;
        }
        if ((i3 & 8) != 0) {
            function0 = null;
        }
        if ((i3 & 16) != 0) {
            map2 = null;
        }
        if ((i3 & 32) != 0) {
            map3 = map;
            businessLine2 = null;
        } else {
            businessLine2 = businessLine;
            map3 = map;
        }
        return cVar.a(i2, businessLine2, listingCardEntity, map3, map2, function0);
    }

    public final d a(int i2, BusinessLine businessLine, ListingCardEntity listingCardEntity, HashMap map, HashMap map2, Function0 function0) {
        listingCardEntity.getClass();
        Class<?> cls = listingCardEntity.getClass();
        Map map3 = this.b;
        a aVar = (a) map3.get(cls);
        d dVarA = aVar != null ? aVar.a(i2, this.f55490a, listingCardEntity, map, function0, map2, businessLine) : null;
        String str = this.f55490a;
        in.swiggy.android.viewmodelfactoryutils.b bVar = this.f55491c;
        if (dVarA != null) {
            bVar.a(listingCardEntity, dVarA, str);
            return dVarA;
        }
        a aVar2 = (a) map3.get(listingCardEntity.getClass());
        if (aVar2 != null) {
            bVar.c(listingCardEntity, aVar2.getClass().getSimpleName(), str, "source_widget_registry");
        }
        return dVarA;
    }
}
