package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class s4 implements androidx.navigation3.scene.g {
    @Override // androidx.navigation3.scene.g
    public final androidx.navigation3.scene.b a(in.swiggy.android.commonsui.ui.fragment.e eVar, List list) {
        list.getClass();
        androidx.navigation3.runtime.g gVar = (androidx.navigation3.runtime.g) CollectionsKt.d0(list);
        if (gVar == null || !Intrinsics.e(gVar.f11134c.get("compose_host_half_card_presentation"), Boolean.TRUE)) {
            return null;
        }
        List listQ = CollectionsKt.Q(list);
        if (listQ.isEmpty()) {
            return null;
        }
        return new r4(gVar, listQ);
    }
}
