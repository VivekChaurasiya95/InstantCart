package androidx.compose.ui.text.font;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f8423a;

    public e(b0 b0Var) {
        this.f8423a = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f8423a, ((e) obj).f8423a);
    }

    public final int hashCode() {
        return this.f8423a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.f8423a + ", loaderKey=null)";
    }
}
