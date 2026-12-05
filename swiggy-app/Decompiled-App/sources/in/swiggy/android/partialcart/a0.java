package in.swiggy.android.partialcart;

import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61657a;
    public final ChangeWebViewHeightType b;

    public a0(int i2, ChangeWebViewHeightType changeWebViewHeightType) {
        changeWebViewHeightType.getClass();
        this.f61657a = i2;
        this.b = changeWebViewHeightType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f61657a == a0Var.f61657a && this.b == a0Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f61657a) * 31);
    }

    public final String toString() {
        return "PartialWebCartHeight(height=" + this.f61657a + ", type=" + this.b + ")";
    }
}
