package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1533a = new ArrayList();

    public static void b(ArrayList arrayList, int i2, int[] iArr, int i3) {
        if (i3 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = 0;
            while (true) {
                if (i5 >= i3) {
                    iArr[i3] = i4;
                    b(arrayList, i2, iArr, i3 + 1);
                    break;
                } else if (i4 == iArr[i5]) {
                    break;
                } else {
                    i5++;
                }
            }
        }
    }

    public final void a(h hVar) {
        this.f1533a.add(hVar);
    }

    public final List c(List list) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        int size = list.size();
        ArrayList arrayList = this.f1533a;
        if (size != arrayList.size()) {
            return null;
        }
        int size2 = arrayList.size();
        ArrayList<int[]> arrayList2 = new ArrayList();
        boolean z = false;
        b(arrayList2, size2, new int[size2], 0);
        h[] hVarArr = new h[list.size()];
        for (int[] iArr : arrayList2) {
            boolean z2 = true;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (iArr[i2] < list.size()) {
                    h hVar = (h) arrayList.get(i2);
                    h hVar2 = (h) list.get(iArr[i2]);
                    hVar.getClass();
                    z2 &= hVar2.b.getId() <= hVar.b.getId() && hVar2.f1457a == hVar.f1457a;
                    if (!z2) {
                        break;
                    }
                    hVarArr[iArr[i2]] = (h) arrayList.get(i2);
                }
            }
            if (z2) {
                z = true;
                break;
            }
        }
        if (z) {
            return Arrays.asList(hVarArr);
        }
        return null;
    }
}
