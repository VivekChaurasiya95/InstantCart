package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class ld {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35214a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35216d;

    public ld(int i2, boolean z, boolean z2, boolean z3) {
        z = (i2 & 1) != 0 ? false : z;
        z2 = (i2 & 4) != 0 ? false : z2;
        z3 = (i2 & 8) != 0 ? false : z3;
        this.f35214a = z;
        this.b = "Search for dishes";
        this.f35215c = z2;
        this.f35216d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld)) {
            return false;
        }
        ld ldVar = (ld) obj;
        return this.f35214a == ldVar.f35214a && this.b.equals(ldVar.b) && this.f35215c == ldVar.f35215c && this.f35216d == ldVar.f35216d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35216d) + defpackage.w.c(defpackage.w.b(Boolean.hashCode(this.f35214a) * 31, 31, this.b), 31, this.f35215c);
    }

    public final String toString() {
        return com.appsflyer.internal.k.k(com.google.android.gms.internal.mlkit_genai_prompt.a.h("MenuInlineSearchBarUiState(isVisible=", ", placeholder=", this.b, this.f35214a, ", showMicrophoneIcon="), this.f35215c, ", isToing=", this.f35216d, ")");
    }
}
