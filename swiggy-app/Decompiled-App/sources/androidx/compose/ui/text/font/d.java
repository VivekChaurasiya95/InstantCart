package androidx.compose.ui.text.font;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8421a;

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return Intrinsics.e(this.f8421a, ((d) obj).f8421a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f8421a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "AsyncTypefaceResult(result=" + this.f8421a + ')';
    }
}
