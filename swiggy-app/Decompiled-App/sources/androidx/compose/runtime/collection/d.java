package androidx.compose.runtime.collection;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final void a(int i2, List list) {
        int size = list.size();
        if (i2 < 0 || i2 >= size) {
            c(i2, size);
        }
    }

    public static final void b(int i2, int i3, List list) {
        if (i2 > i3) {
            f(i2, i3);
        }
        if (i2 < 0) {
            d(i2);
        }
        if (i3 > list.size()) {
            e(i3, list.size());
        }
    }

    private static final void c(int i2, int i3) {
        throw new IndexOutOfBoundsException(w.l("Index ", " is out of bounds. The list has ", i2, i3, " elements."));
    }

    private static final void d(int i2) {
        throw new IndexOutOfBoundsException(l.j(i2, "fromIndex (", ") is less than 0."));
    }

    private static final void e(int i2, int i3) {
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is more than than the list size (" + i3 + ')');
    }

    private static final void f(int i2, int i3) {
        throw new IllegalArgumentException(w.l("Indices are out of order. fromIndex (", ") is greater than toIndex (", i2, i3, ")."));
    }
}
