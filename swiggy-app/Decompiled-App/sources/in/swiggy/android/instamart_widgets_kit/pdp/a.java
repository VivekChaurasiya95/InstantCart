package in.swiggy.android.instamart_widgets_kit.pdp;

import android.view.View;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.databinding.ObservableInt;
import in.swiggy.android.listingkit.handlers.c;
import in.swiggy.android.mndutils.model.j;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public interface a {
    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    static void G3(a aVar, List list, String str, HashMap map, boolean z, int i2, ObservableInt observableInt, c cVar, ObservableInt observableInt2, boolean z2, int i3) {
        Object obj;
        int i4;
        j jVar;
        View view;
        j jVar2;
        View view2;
        j jVar3;
        View view3;
        androidx.core.graphics.c cVarG;
        j jVar4;
        View view4;
        ObservableInt observableInt3 = (i3 & 128) != 0 ? null : observableInt2;
        int height = 0;
        boolean z3 = (i3 & 256) != 0 ? false : z2;
        aVar.getClass();
        list.getClass();
        str.getClass();
        observableInt.getClass();
        if (!str.equals("IM_PDP_V2") || cVar == null) {
            return;
        }
        if (map != null) {
            try {
                obj = map.get("QUICK_OVERLAY_SHARED_VIEWS");
            } catch (Exception unused) {
                return;
            }
        } else {
            obj = null;
        }
        List list2 = obj instanceof List ? (List) obj : null;
        Object obj2 = map != null ? map.get("INSTAMART_PRODUCT_POSITION") : null;
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        int[] iArr = new int[2];
        if (list2 != null && (jVar4 = (j) CollectionsKt.firstOrNull(list2)) != null && (view4 = jVar4.b) != null) {
            view4.getLocationInWindow(iArr);
        }
        if (list2 == null || (jVar3 = (j) CollectionsKt.firstOrNull(list2)) == null || (view3 = jVar3.b) == null) {
            i4 = 0;
        } else {
            WeakHashMap weakHashMap = x0.f10008a;
            k2 k2VarA = p0.a(view3);
            if (k2VarA == null || (cVarG = k2VarA.f9964a.g(519)) == null) {
                i4 = 0;
            } else {
                i4 = cVarG.b;
            }
        }
        int i5 = iArr[0];
        int i6 = iArr[1] + i4;
        int width = (list2 == null || (jVar2 = (j) CollectionsKt.firstOrNull(list2)) == null || (view2 = jVar2.b) == null) ? 0 : view2.getWidth();
        if (list2 != null && (jVar = (j) CollectionsKt.firstOrNull(list2)) != null && (view = jVar.b) != null) {
            height = view.getHeight();
        }
        cVar.U1(list, z, iIntValue, 0, observableInt, new int[]{i5, i6, width, height}, observableInt3, z3);
    }
}
