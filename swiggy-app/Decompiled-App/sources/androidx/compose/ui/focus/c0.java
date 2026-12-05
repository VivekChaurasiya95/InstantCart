package androidx.compose.ui.focus;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f6953a = new c0();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        z zVar = (z) obj;
        z zVar2 = (z) obj2;
        if (t.e(zVar) && t.e(zVar2)) {
            androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(zVar);
            androidx.compose.ui.node.f0 f0VarJ2 = androidx.compose.ui.node.k.j(zVar2);
            if (!Intrinsics.e(f0VarJ, f0VarJ2)) {
                Object[] objArr = new androidx.compose.ui.node.f0[16];
                int i2 = 0;
                while (f0VarJ != null) {
                    int i3 = i2 + 1;
                    if (objArr.length < i3) {
                        int length = objArr.length;
                        Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                        System.arraycopy(objArr, 0, objArr2, 0, length);
                        objArr = objArr2;
                    }
                    if (i2 != 0) {
                        System.arraycopy(objArr, 0, objArr, 0 + 1, i2 + 0);
                    }
                    objArr[0] = f0VarJ;
                    i2++;
                    f0VarJ = f0VarJ.v();
                }
                Object[] objArr3 = new androidx.compose.ui.node.f0[16];
                int i4 = 0;
                while (f0VarJ2 != null) {
                    int i5 = i4 + 1;
                    if (objArr3.length < i5) {
                        int length2 = objArr3.length;
                        Object[] objArr4 = new Object[Math.max(i5, length2 * 2)];
                        System.arraycopy(objArr3, 0, objArr4, 0, length2);
                        objArr3 = objArr4;
                    }
                    if (i4 != 0) {
                        System.arraycopy(objArr3, 0, objArr3, 0 + 1, i4 + 0);
                    }
                    objArr3[0] = f0VarJ2;
                    i4++;
                    f0VarJ2 = f0VarJ2.v();
                }
                int iMin = Math.min(i2 - 1, i4 - 1);
                if (iMin >= 0) {
                    int i6 = 0;
                    while (Intrinsics.e(objArr[i6], objArr3[i6])) {
                        if (i6 != iMin) {
                            i6++;
                        }
                    }
                    return Intrinsics.f(((androidx.compose.ui.node.f0) objArr[i6]).w(), ((androidx.compose.ui.node.f0) objArr3[i6]).w());
                }
                defpackage.e.f("Could not find a common ancestor between the two FocusModifiers.");
                return 0;
            }
        } else {
            if (t.e(zVar)) {
                return -1;
            }
            if (t.e(zVar2)) {
                return 1;
            }
        }
        return 0;
    }
}
