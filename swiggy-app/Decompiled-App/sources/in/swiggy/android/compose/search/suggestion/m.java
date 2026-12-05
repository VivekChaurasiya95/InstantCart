package in.swiggy.android.compose.search.suggestion;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37592a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37593c;

    public m(long j2, List list, boolean z) {
        this.f37592a = j2;
        this.b = list;
        this.f37593c = z;
    }

    @Override // in.swiggy.android.compose.search.suggestion.q
    public final long a() {
        return this.f37592a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f37592a == mVar.f37592a && this.b.equals(mVar.b) && this.f37593c == mVar.f37593c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37593c) + androidx.camera.camera2.internal.l.d(Long.hashCode(this.f37592a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Content(generation=");
        sb.append(this.f37592a);
        sb.append(", slots=");
        sb.append(this.b);
        return com.airbnb.lottie.compose.a.q(sb, ", shouldApplyConditionalTopPadding=", this.f37593c, ")");
    }
}
