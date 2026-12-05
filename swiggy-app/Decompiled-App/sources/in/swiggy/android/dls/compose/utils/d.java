package in.swiggy.android.dls.compose.utils;

import androidx.compose.ui.text.s0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44955a;
    public final s0 b;

    public d(String str, s0 s0Var) {
        str.getClass();
        s0Var.getClass();
        this.f44955a = str;
        this.b = s0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f44955a, dVar.f44955a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f44955a.hashCode() * 31);
    }

    public final String toString() {
        return "TextSegment(text=" + this.f44955a + ", style=" + this.b + ")";
    }
}
