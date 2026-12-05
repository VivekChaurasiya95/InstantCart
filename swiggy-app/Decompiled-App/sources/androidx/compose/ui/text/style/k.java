package androidx.compose.ui.text.style;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final k b = new k(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f8660c = new k(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f8661d = new k(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8662a;

    public k(int i2) {
        this.f8662a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            return this.f8662a == ((k) obj).f8662a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8662a;
    }

    public final String toString() {
        int i2 = this.f8662a;
        if (i2 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i2 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i2 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return androidx.camera.camera2.internal.l.t(new StringBuilder("TextDecoration["), androidx.compose.ui.util.a.b(arrayList, ", ", null, 62), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}
