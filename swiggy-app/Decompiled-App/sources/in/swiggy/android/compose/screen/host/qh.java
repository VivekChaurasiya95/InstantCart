package in.swiggy.android.compose.screen.host;

import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class qh implements androidx.navigation3.scene.g {
    @Override // androidx.navigation3.scene.g
    public final androidx.navigation3.scene.b a(in.swiggy.android.commonsui.ui.fragment.e eVar, List list) {
        int iNextIndex;
        list.getClass();
        androidx.navigation3.runtime.g gVar = (androidx.navigation3.runtime.g) CollectionsKt.d0(list);
        if (gVar == null || !Intrinsics.e(gVar.f11134c.get("compose_host_search_overlay_presentation"), Boolean.TRUE)) {
            return null;
        }
        List listQ = CollectionsKt.Q(list);
        if (listQ.isEmpty()) {
            return null;
        }
        ListIterator listIterator = listQ.listIterator(listQ.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            androidx.navigation3.runtime.g gVar2 = (androidx.navigation3.runtime.g) listIterator.previous();
            Object obj = gVar2.f11134c.get("compose_host_half_card_presentation");
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.e(obj, bool) && !Intrinsics.e(gVar2.f11134c.get("compose_host_search_overlay_presentation"), bool)) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex < 0) {
            iNextIndex = 0;
        }
        return new ph(gVar, CollectionsKt.P(listQ, iNextIndex), listQ);
    }
}
