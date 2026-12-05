package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8220a;
    public final Function0 b;

    public f(String str, Function0 function0) {
        this.f8220a = str;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f8220a, fVar.f8220a) && this.b == fVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f8220a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomAccessibilityAction(label=" + this.f8220a + ", action=" + this.b + ')';
    }
}
