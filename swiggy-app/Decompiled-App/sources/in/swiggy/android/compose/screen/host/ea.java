package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class ea extends fa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34874a;
    public final int b;

    public ea(int i2, int i3) {
        this.f34874a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ea)) {
            return false;
        }
        ea eaVar = (ea) obj;
        return this.f34874a == eaVar.f34874a && this.b == eaVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f34874a) * 31);
    }

    public final String toString() {
        return defpackage.w.l("UnsupportedResponse(responseEntityCount=", ", unsupportedEntityCount=", this.f34874a, this.b, ")");
    }
}
