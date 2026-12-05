package androidx.compose.runtime.snapshots;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f6765a = new Object();
    public static final Object b = new Object();

    public static final boolean a(g0 g0Var, int i2, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar) {
        boolean z;
        synchronized (b) {
            int i3 = g0Var.f6725d;
            if (i3 == i2) {
                g0Var.f6724c = bVar;
                z = true;
                g0Var.f6725d = i3 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    public static String b(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = arrayList.get(i3);
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) obj.toString());
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static final HashSet c(ArrayList arrayList) {
        HashSet hashSet = new HashSet(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            hashSet.add(arrayList.get(i2));
        }
        return hashSet;
    }

    public static final g0 d(SnapshotStateSet snapshotStateSet) {
        g0 g0Var = snapshotStateSet.f6692a;
        g0Var.getClass();
        return (g0) m.t(g0Var, snapshotStateSet);
    }

    public static final void e() {
        throw new UnsupportedOperationException();
    }
}
