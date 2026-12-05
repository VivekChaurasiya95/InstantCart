package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.layout.a f3537a;

    public a(androidx.compose.ui.layout.a aVar) {
        this.f3537a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f3537a, ((a) obj).f3537a);
    }

    public final int hashCode() {
        return this.f3537a.hashCode();
    }

    public final String toString() {
        return "Value(alignmentLine=" + this.f3537a + ')';
    }
}
