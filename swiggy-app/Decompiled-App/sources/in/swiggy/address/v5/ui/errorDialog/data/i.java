package in.swiggy.address.v5.ui.errorDialog.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29041a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f29044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f29045f;

    public i(String str, String str2, String str3, boolean z, h hVar, h hVar2) {
        hVar.getClass();
        hVar2.getClass();
        this.f29041a = str;
        this.b = str2;
        this.f29042c = str3;
        this.f29043d = z;
        this.f29044e = hVar;
        this.f29045f = hVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f29041a.equals(iVar.f29041a) && this.b.equals(iVar.b) && this.f29042c.equals(iVar.f29042c) && this.f29043d == iVar.f29043d && Intrinsics.e(this.f29044e, iVar.f29044e) && Intrinsics.e(this.f29045f, iVar.f29045f);
    }

    public final int hashCode() {
        return this.f29045f.hashCode() + ((this.f29044e.hashCode() + w.c(w.b(w.b(this.f29041a.hashCode() * 31, 31, this.b), 31, this.f29042c), 31, this.f29043d)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("AddressErrorDialog(title=", this.f29041a, ", ctaPositive=", this.b, ", ctaNegative=");
        androidx.compose.ui.unit.a.A(sbW, this.f29042c, ", dismissible=", this.f29043d, ", positiveAction=");
        sbW.append(this.f29044e);
        sbW.append(", negativeAction=");
        sbW.append(this.f29045f);
        sbW.append(")");
        return sbW.toString();
    }
}
