package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75505a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuHeaderFasterOutletVariant f75507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f75508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f75509f;

    public e0(String str, String str2, String str3, MenuHeaderFasterOutletVariant menuHeaderFasterOutletVariant, boolean z, long j2) {
        menuHeaderFasterOutletVariant.getClass();
        this.f75505a = str;
        this.b = str2;
        this.f75506c = str3;
        this.f75507d = menuHeaderFasterOutletVariant;
        this.f75508e = z;
        this.f75509f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f75505a.equals(e0Var.f75505a) && this.b.equals(e0Var.b) && this.f75506c.equals(e0Var.f75506c) && this.f75507d == e0Var.f75507d && this.f75508e == e0Var.f75508e && this.f75509f == e0Var.f75509f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f75509f) + defpackage.w.c((this.f75507d.hashCode() + defpackage.w.b(defpackage.w.b(this.f75505a.hashCode() * 31, 31, this.b), 31, this.f75506c)) * 31, 31, this.f75508e);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuHeaderFasterOutletUiData(title=", this.f75505a, ", subtitle=", this.b, ", siblingRestaurantId=");
        sbW.append(this.f75506c);
        sbW.append(", variant=");
        sbW.append(this.f75507d);
        sbW.append(", useNtrRtrCopy=");
        sbW.append(this.f75508e);
        sbW.append(", transitionCopyRevealAtElapsedRealtimeMillis=");
        sbW.append(this.f75509f);
        sbW.append(")");
        return sbW.toString();
    }
}
