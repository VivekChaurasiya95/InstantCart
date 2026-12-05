package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class d1 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75502a;

    public d1(String str) {
        this.f75502a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d1) && this.f75502a.equals(((d1) obj).f75502a);
    }

    public final int hashCode() {
        return this.f75502a.hashCode() * 31;
    }

    public final String toString() {
        return defpackage.w.D("SwitchOutlet(restaurantId=", this.f75502a, ", subSource=null)");
    }
}
