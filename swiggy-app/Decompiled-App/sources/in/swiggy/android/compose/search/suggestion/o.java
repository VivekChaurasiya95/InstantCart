package in.swiggy.android.compose.search.suggestion;

import in.swiggy.android.widget.compose.kit.h0;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37595a;
    public final h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37596c;

    public o(long j2, h0 h0Var, boolean z) {
        this.f37595a = j2;
        this.b = h0Var;
        this.f37596c = z;
    }

    @Override // in.swiggy.android.compose.search.suggestion.q
    public final long a() {
        return this.f37595a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f37595a == oVar.f37595a && this.b == oVar.b && this.f37596c == oVar.f37596c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37596c) + ((this.b.hashCode() + (Long.hashCode(this.f37595a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Error(generation=");
        sb.append(this.f37595a);
        sb.append(", slot=");
        sb.append(this.b);
        return com.airbnb.lottie.compose.a.q(sb, ", shouldApplyConditionalTopPadding=", this.f37596c, ")");
    }
}
