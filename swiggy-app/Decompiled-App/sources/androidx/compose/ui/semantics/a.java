package androidx.compose.ui.semantics;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8214a;
    public final kotlin.f b;

    public a(String str, kotlin.f fVar) {
        this.f8214a = str;
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f8214a, aVar.f8214a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        String str = this.f8214a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        kotlin.f fVar = this.b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f8214a + ", action=" + this.b + ')';
    }
}
