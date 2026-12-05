package in.swiggy.android.imCart.operations;

import defpackage.w;
import in.swiggy.android.imCart.data.o;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52431a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f52432c;

    public h(String str, String str2, o oVar) {
        str.getClass();
        str2.getClass();
        oVar.getClass();
        this.f52431a = str;
        this.b = str2;
        this.f52432c = oVar;
    }

    public final o a() {
        return this.f52432c;
    }

    public final String b() {
        return this.f52431a;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f52431a, hVar.f52431a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f52432c, hVar.f52432c);
    }

    public final int hashCode() {
        return this.f52432c.hashCode() + w.b(this.f52431a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("UpdateRecipientDetails(itemId=", this.f52431a, ", spinId=", this.b, ", details=");
        sbW.append(this.f52432c);
        sbW.append(")");
        return sbW.toString();
    }
}
