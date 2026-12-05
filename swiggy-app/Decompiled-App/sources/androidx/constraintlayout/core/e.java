package androidx.constraintlayout.core;

/* JADX INFO: loaded from: classes.dex */
public class e implements androidx.core.util.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f8988a;
    public int b;

    public e(int i2) {
        if (i2 > 0) {
            this.f8988a = new Object[i2];
        } else {
            com.google.gson.internal.c.t("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // androidx.core.util.c
    public boolean a(Object obj) {
        obj.getClass();
        int i2 = this.b;
        int i3 = 0;
        while (true) {
            Object[] objArr = this.f8988a;
            if (i3 >= i2) {
                int i4 = this.b;
                if (i4 >= objArr.length) {
                    return false;
                }
                objArr[i4] = obj;
                this.b = i4 + 1;
                return true;
            }
            if (objArr[i3] == obj) {
                defpackage.e.f("Already in the pool!");
                return false;
            }
            i3++;
        }
    }

    @Override // androidx.core.util.c
    public Object acquire() {
        int i2 = this.b;
        if (i2 <= 0) {
            return null;
        }
        int i3 = i2 - 1;
        Object[] objArr = this.f8988a;
        Object obj = objArr[i3];
        obj.getClass();
        objArr[i3] = null;
        this.b--;
        return obj;
    }

    public void b(b bVar) {
        int i2 = this.b;
        Object[] objArr = this.f8988a;
        if (i2 < objArr.length) {
            objArr[i2] = bVar;
            this.b = i2 + 1;
        }
    }

    public e() {
        this.f8988a = new Object[256];
    }
}
