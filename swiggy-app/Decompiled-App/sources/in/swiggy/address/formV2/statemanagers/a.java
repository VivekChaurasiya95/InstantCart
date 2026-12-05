package in.swiggy.address.formV2.statemanagers;

import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f27910a;
    public final e0 b;

    public a(e0 e0Var, e0 e0Var2) {
        this.f27910a = e0Var;
        this.b = e0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f27910a == aVar.f27910a && this.b == aVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f27910a.hashCode() * 31);
    }

    public final String toString() {
        return "AddressToolbarComponentState(titleState=" + this.f27910a + ", subtitleState=" + this.b + ")";
    }
}
