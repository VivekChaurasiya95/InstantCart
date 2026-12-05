package in.swiggy.android.widget.im.cross.sell.compose.factory;

import in.swiggy.android.commonsui.bindingadapters.b0;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.grid.open.item.v4.compose.factory.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f73463a = new HashMap();
    public final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f73464c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f73465d = new k(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f73466e = new s(this, 20);

    public final void a() {
        Iterator it = this.f73464c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            p pVar = (p) this.b.remove(CollectionsKt.I0(arrayList));
            if (pVar != null) {
                int i2 = 0;
                for (Object obj2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    String str2 = (String) obj2;
                    if (!StringsKt.T(str2)) {
                        this.f73463a.put(str2, new a(str, i2, new b0(CollectionsKt.W(i2, pVar.b), 1)));
                    }
                    i2 = i3;
                }
                it.remove();
            }
        }
    }
}
