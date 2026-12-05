package in.swiggy.address.formV2.statemanagers;

import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f28069a;
    public final q b;

    public p(e0 e0Var, q qVar) {
        this.f28069a = e0Var;
        this.b = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f28069a == pVar.f28069a && this.b == pVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f28069a.hashCode() * 31);
    }

    public final String toString() {
        return "SaveAsComponentState(saveAsState=" + this.f28069a + ", isValidState=" + this.b + ")";
    }
}
