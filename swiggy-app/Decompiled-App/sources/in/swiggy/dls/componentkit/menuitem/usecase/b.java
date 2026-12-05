package in.swiggy.dls.componentkit.menuitem.usecase;

import in.swiggy.dls.componentkit.menuitem.c0;
import in.swiggy.dls.componentkit.menuitem.n;
import java.util.ArrayList;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static ArrayList a(c0 c0Var, in.swiggy.dls.componentkit.menuitem.uistate.b bVar) {
        c0Var.getClass();
        bVar.getClass();
        ArrayList arrayList = new ArrayList();
        if (c0Var.f81026k != null && !bVar.f81164a) {
            arrayList.add("offer data");
        }
        n nVar = c0Var.p;
        if (nVar != null && !StringsKt.T(nVar.f81102a) && !bVar.b) {
            arrayList.add("badge data");
        }
        if (c0Var.f81027l && !bVar.f81165c) {
            arrayList.add("promoted data");
        }
        if (c0Var.n != null && !bVar.f81166d) {
            arrayList.add("meta_info_data");
        }
        return arrayList;
    }
}
