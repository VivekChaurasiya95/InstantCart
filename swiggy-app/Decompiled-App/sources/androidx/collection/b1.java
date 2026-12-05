package androidx.collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f2104a = new Object();

    public static final void a(a1 a1Var) {
        int i2 = a1Var.f2101d;
        int[] iArr = a1Var.b;
        Object[] objArr = a1Var.f2100c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != f2104a) {
                if (i4 != i3) {
                    iArr[i3] = iArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        a1Var.f2099a = false;
        a1Var.f2101d = i3;
    }
}
