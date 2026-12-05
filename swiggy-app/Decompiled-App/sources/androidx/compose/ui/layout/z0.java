package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface z0 {
    default int maxIntrinsicHeight(w wVar, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new c1((y0) list.get(i3), IntrinsicMinMax.Max, IntrinsicWidthHeight.Height, 1));
        }
        return mo3measure3p2s80s(new y(wVar, wVar.getLayoutDirection()), arrayList, androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13)).getHeight();
    }

    default int maxIntrinsicWidth(w wVar, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new c1((y0) list.get(i3), IntrinsicMinMax.Max, IntrinsicWidthHeight.Width, 1));
        }
        return mo3measure3p2s80s(new y(wVar, wVar.getLayoutDirection()), arrayList, androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7)).getWidth();
    }

    /* JADX INFO: renamed from: measure-3p2s80s */
    a1 mo3measure3p2s80s(b1 b1Var, List list, long j2);

    default int minIntrinsicHeight(w wVar, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new c1((y0) list.get(i3), IntrinsicMinMax.Min, IntrinsicWidthHeight.Height, 1));
        }
        return mo3measure3p2s80s(new y(wVar, wVar.getLayoutDirection()), arrayList, androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13)).getHeight();
    }

    default int minIntrinsicWidth(w wVar, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new c1((y0) list.get(i3), IntrinsicMinMax.Min, IntrinsicWidthHeight.Width, 1));
        }
        return mo3measure3p2s80s(new y(wVar, wVar.getLayoutDirection()), arrayList, androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7)).getWidth();
    }
}
