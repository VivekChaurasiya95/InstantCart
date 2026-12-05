package in.swiggy.android.utils;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67996a;
    public final Function0 b;

    public b(String str, Function0 function0) {
        str.getClass();
        this.f67996a = str;
        this.b = function0;
    }

    public final Function0 a() {
        return this.b;
    }

    public final String b() {
        return this.f67996a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f67996a, bVar.f67996a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f67996a.hashCode() * 31;
        Function0 function0 = this.b;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        return "AccessibilityMenuItem(actionText=" + this.f67996a + ", actionCallback=" + this.b + ")";
    }
}
