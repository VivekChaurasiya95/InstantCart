package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66861a;

    public e(String str) {
        this.f66861a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f66861a.equals(((e) obj).f66861a);
    }

    public final int hashCode() {
        return this.f66861a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("OrderCancellationSuccessful(conversationId=", this.f66861a, ")");
    }
}
