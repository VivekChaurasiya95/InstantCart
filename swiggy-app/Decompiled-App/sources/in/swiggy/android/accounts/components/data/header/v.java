package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29402a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f29404d;

    public v(String str, String str2, boolean z, Function0 function0) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        this.f29402a = str;
        this.b = str2;
        this.f29403c = z;
        this.f29404d = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.e(this.f29402a, vVar.f29402a) && Intrinsics.e(this.b, vVar.b) && this.f29403c == vVar.f29403c && Intrinsics.e(this.f29404d, vVar.f29404d);
    }

    public final int hashCode() {
        return this.f29404d.hashCode() + defpackage.w.c(defpackage.w.b(this.f29402a.hashCode() * 31, 31, this.b), 31, this.f29403c);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ThirdPartyCouponsRowUIState(title=", this.f29402a, ", subtitle=", this.b, ", isLastHeaderItem=");
        sbW.append(this.f29403c);
        sbW.append(", clickAction=");
        sbW.append(this.f29404d);
        sbW.append(")");
        return sbW.toString();
    }
}
