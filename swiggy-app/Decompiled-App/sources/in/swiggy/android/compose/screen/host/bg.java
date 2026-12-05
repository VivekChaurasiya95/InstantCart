package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34704a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34707e;

    public bg(String str, String str2, boolean z, boolean z2, boolean z3) {
        this.f34704a = str;
        this.b = str2;
        this.f34705c = z;
        this.f34706d = z2;
        this.f34707e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg)) {
            return false;
        }
        bg bgVar = (bg) obj;
        return this.f34704a.equals(bgVar.f34704a) && this.b.equals(bgVar.b) && this.f34705c == bgVar.f34705c && this.f34706d == bgVar.f34706d && this.f34707e == bgVar.f34707e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f34707e) + defpackage.w.c(defpackage.w.c(defpackage.w.b(this.f34704a.hashCode() * 31, 31, this.b), 31, this.f34705c), 31, this.f34706d);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuToolbarUiState(restaurantInfoText=", this.f34704a, ", stickySearchText=", this.b, ", showSearchIcon=");
        com.airbnb.lottie.compose.a.A(sbW, this.f34705c, ", showMicrophoneIcon=", this.f34706d, ", shouldDisableSearch=");
        return defpackage.w.q(sbW, this.f34707e, ")");
    }
}
