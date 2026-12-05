package in.swiggy.address.formV2.statemanagers;

import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f28049a;
    public final e0 b;

    public k(e0 e0Var, e0 e0Var2) {
        this.f28049a = e0Var;
        this.b = e0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f28049a == kVar.f28049a && this.b == kVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f28049a.hashCode() * 31);
    }

    public final String toString() {
        return "SaveAddressComponentState(isEnabled=" + this.f28049a + ", saveAddressDialogState=" + this.b + ")";
    }
}
