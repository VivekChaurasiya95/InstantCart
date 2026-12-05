package in.swiggy.dls.componentkit.menuitem.usecase;

import in.swiggy.dls.componentkit.menuitem.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public static ArrayList a(j jVar, in.swiggy.dls.componentkit.menuitem.uistate.a aVar) {
        String str;
        jVar.getClass();
        aVar.getClass();
        ArrayList arrayList = new ArrayList();
        List list = jVar.f81078e;
        if (list != null && (!list.isEmpty()) && !aVar.f81161a) {
            arrayList.add("menu tags");
        }
        List list2 = jVar.f81075a.f81116e;
        if (list2 != null && (!list2.isEmpty()) && Intrinsics.e(jVar.u, Boolean.FALSE) && Intrinsics.e(jVar.v, Boolean.TRUE) && (((str = jVar.f81077d) == null || str.length() == 0) && !aVar.b)) {
            arrayList.add("offer data");
        }
        if (jVar.r != null && jVar.b != null && !aVar.f81162c) {
            arrayList.add("badge data");
        }
        if (jVar.q != null && !aVar.f81163d) {
            arrayList.add("meta_info_data");
        }
        return arrayList;
    }
}
