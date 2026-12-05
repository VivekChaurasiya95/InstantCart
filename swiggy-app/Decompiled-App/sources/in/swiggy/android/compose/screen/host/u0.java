package in.swiggy.android.compose.screen.host;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f35669a = new LinkedHashMap();
    public final LinkedHashMap b;

    public u0(ComposeHostRoute composeHostRoute, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.b = linkedHashMap;
        if (str == null || composeHostRoute == null) {
            return;
        }
        Object arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(composeHostRoute);
    }

    public final void a(ComposeHostRoute composeHostRoute, String str) {
        str.getClass();
        androidx.navigation3.runtime.f fVar = (androidx.navigation3.runtime.f) this.f35669a.get(str);
        int iNextIndex = -1;
        if (fVar != null) {
            SnapshotStateList snapshotStateList = fVar.f11132a;
            ListIterator listIterator = fVar.listIterator(snapshotStateList.size());
            while (true) {
                androidx.compose.runtime.snapshots.y yVar = (androidx.compose.runtime.snapshots.y) listIterator;
                if (!yVar.hasPrevious()) {
                    break;
                }
                ComposeHostRoute composeHostRoute2 = (ComposeHostRoute) yVar.previous();
                if (composeHostRoute2 == null) {
                    composeHostRoute2 = null;
                }
                if (Intrinsics.e(composeHostRoute2 != null ? composeHostRoute2.getC0() : null, composeHostRoute.getC0())) {
                    iNextIndex = yVar.b + 1;
                    break;
                }
            }
            if (iNextIndex < 0) {
                snapshotStateList.add(composeHostRoute);
                return;
            }
            while (snapshotStateList.size() - 1 > iNextIndex) {
                fVar.remove(snapshotStateList.size() - 1);
            }
            return;
        }
        LinkedHashMap linkedHashMap = this.b;
        Object arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(str, arrayList);
        }
        List list = (List) arrayList;
        ListIterator listIterator2 = list.listIterator(list.size());
        while (listIterator2.hasPrevious()) {
            if (Intrinsics.e(((ComposeHostRoute) listIterator2.previous()).getC0(), composeHostRoute.getC0())) {
                iNextIndex = listIterator2.nextIndex();
                break;
            }
        }
        if (iNextIndex < 0) {
            list.add(composeHostRoute);
            return;
        }
        while (list.size() - 1 > iNextIndex) {
            list.remove(list.size() - 1);
        }
        list.set(iNextIndex, composeHostRoute);
    }
}
