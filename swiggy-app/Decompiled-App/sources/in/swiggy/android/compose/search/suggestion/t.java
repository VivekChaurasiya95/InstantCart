package in.swiggy.android.compose.search.suggestion;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37600a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f37601c;

    public t(String str, long j2, Function0 function0) {
        str.getClass();
        function0.getClass();
        this.f37600a = j2;
        this.b = str;
        this.f37601c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f37600a == tVar.f37600a && Intrinsics.e(this.b, tVar.b) && Intrinsics.e(this.f37601c, tVar.f37601c);
    }

    public final int hashCode() {
        return this.f37601c.hashCode() + defpackage.w.b(Long.hashCode(this.f37600a) * 31, 31, this.b);
    }

    public final String toString() {
        return "OwnedFirstSuggestionAction(generation=" + this.f37600a + ", query=" + this.b + ", action=" + this.f37601c + ")";
    }
}
