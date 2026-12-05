package in.swiggy.android.imCart;

/* JADX INFO: loaded from: classes6.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52490a;

    public v(String str) {
        this.f52490a = str;
    }

    public final String a() {
        return this.f52490a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && this.f52490a.equals(((v) obj).f52490a);
    }

    public final int hashCode() {
        return this.f52490a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("GiftCardCustomizeParams(spinId=", this.f52490a, ")");
    }
}
