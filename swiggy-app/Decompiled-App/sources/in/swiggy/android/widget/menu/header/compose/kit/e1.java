package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75510a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MenuHeaderLoyaltyVariant f75511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f75514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75515g;

    public e1(String str, String str2, MenuHeaderLoyaltyVariant menuHeaderLoyaltyVariant, String str3, String str4, boolean z, String str5) {
        menuHeaderLoyaltyVariant.getClass();
        this.f75510a = str;
        this.b = str2;
        this.f75511c = menuHeaderLoyaltyVariant;
        this.f75512d = str3;
        this.f75513e = str4;
        this.f75514f = z;
        this.f75515g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return this.f75510a.equals(e1Var.f75510a) && this.b.equals(e1Var.b) && this.f75511c == e1Var.f75511c && this.f75512d.equals(e1Var.f75512d) && this.f75513e.equals(e1Var.f75513e) && this.f75514f == e1Var.f75514f && this.f75515g.equals(e1Var.f75515g);
    }

    public final int hashCode() {
        return this.f75515g.hashCode() + defpackage.w.c(defpackage.w.b(defpackage.w.b((this.f75511c.hashCode() + defpackage.w.b(this.f75510a.hashCode() * 31, 31, this.b)) * 31, 31, this.f75512d), 31, this.f75513e), 31, this.f75514f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuHeaderLoyaltyUiData(logoId=", this.f75510a, ", message=", this.b, ", variant=");
        sbW.append(this.f75511c);
        sbW.append(", messageColor=");
        sbW.append(this.f75512d);
        sbW.append(", backgroundImageId=");
        androidx.compose.ui.unit.a.A(sbW, this.f75513e, ", useAnimatedLogo=", this.f75514f, ", animationUrl=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f75515g, ")");
    }
}
