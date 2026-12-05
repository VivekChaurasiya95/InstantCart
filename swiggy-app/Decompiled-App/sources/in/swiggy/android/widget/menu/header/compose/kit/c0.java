package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuHeaderSlaStyle f75496a;
    public final String b;

    public c0(MenuHeaderSlaStyle menuHeaderSlaStyle, String str) {
        menuHeaderSlaStyle.getClass();
        this.f75496a = menuHeaderSlaStyle;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f75496a == c0Var.f75496a && this.b.equals(c0Var.b);
    }

    public final int hashCode() {
        return defpackage.w.b(this.f75496a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "MenuHeaderDeliveryPresentation(slaStyle=" + this.f75496a + ", slaColor=" + this.b + ", slaIconId=)";
    }
}
