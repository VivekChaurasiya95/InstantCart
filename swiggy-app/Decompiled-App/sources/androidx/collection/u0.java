package androidx.collection;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f2201a = new Object[0];
    public static final l0 b = new l0(0);

    public static final void a(int i2, List list) {
        int size = list.size();
        if (i2 < 0 || i2 >= size) {
            in.swiggy.android.swiggylynx.utils.f.S("Index " + i2 + " is out of bounds. The list has " + size + " elements.");
            throw null;
        }
    }

    public static final void b(int i2, int i3, List list) {
        int size = list.size();
        if (i2 > i3) {
            in.swiggy.android.swiggylynx.utils.f.Q("Indices are out of order. fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
            throw null;
        }
        if (i2 < 0) {
            in.swiggy.android.swiggylynx.utils.f.S("fromIndex (" + i2 + ") is less than 0.");
            throw null;
        }
        if (i3 <= size) {
            return;
        }
        in.swiggy.android.swiggylynx.utils.f.S("toIndex (" + i3 + ") is more than than the list size (" + size + ')');
        throw null;
    }
}
