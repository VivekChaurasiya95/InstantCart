package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56089a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f56090c;

    public q0(String str, String str2, Function1 function1) {
        str.getClass();
        str2.getClass();
        this.f56089a = str;
        this.b = str2;
        this.f56090c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.e(this.f56089a, q0Var.f56089a) && Intrinsics.e(this.b, q0Var.b) && this.f56090c.equals(q0Var.f56090c);
    }

    public final int hashCode() {
        return this.f56090c.hashCode() + defpackage.w.b(this.f56089a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.activity.a.q(defpackage.w.w("ShareMenuLink(link=", this.f56089a, ", restId=", this.b, ", sharedLinkAction="), this.f56090c, ")");
    }
}
