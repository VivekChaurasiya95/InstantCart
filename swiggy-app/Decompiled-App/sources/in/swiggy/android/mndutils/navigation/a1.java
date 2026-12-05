package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.mndutils.model.LiteModeConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LiteModeConfig f57226a;
    public final String b;

    public a1(LiteModeConfig liteModeConfig, String str) {
        this.f57226a = liteModeConfig;
        this.b = str;
    }

    public final LiteModeConfig a() {
        return this.f57226a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return this.f57226a.equals(a1Var.f57226a) && this.b.equals(a1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57226a.hashCode() * 31);
    }

    public final String toString() {
        return "LaunchLiteModeModal(liteModeModalData=" + this.f57226a + ", screenName=" + this.b + ")";
    }
}
