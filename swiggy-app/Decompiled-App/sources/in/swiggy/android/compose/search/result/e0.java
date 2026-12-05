package in.swiggy.android.compose.search.result;

import androidx.camera.camera2.internal.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36587a;
    public final u1 b;

    public e0(int i2, u1 u1Var) {
        this.f36587a = i2;
        this.b = u1Var;
    }

    public final int a() {
        return this.f36587a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            return this.f36587a == e0Var.f36587a && this.b == e0Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f36587a) * 31);
    }

    public final String toString() {
        return "SearchResultRow(factoryPosition=" + this.f36587a + ", payload=" + this.b + ")";
    }
}
