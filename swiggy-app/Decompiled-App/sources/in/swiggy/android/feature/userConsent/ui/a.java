package in.swiggy.android.feature.userConsent.ui;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f50543a;
    public final boolean b;

    public a(boolean z, boolean z2) {
        this.f50543a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f50543a == aVar.f50543a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f50543a) * 31);
    }

    public final String toString() {
        return "ConsentDialogUiState(showConsentDialog=" + this.f50543a + ", newState=" + this.b + ")";
    }
}
