package in.swiggy.android.dls.compose.inputfield.model;

import androidx.compose.runtime.y2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r extends com.facebook.appevents.cloudbridge.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y2 f44423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y2 f44424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.nux.loginsignup.phonenumber.n f44425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.nux.loginsignup.phonenumber.n f44426f;

    public r(y2 y2Var, y2 y2Var2, in.swiggy.android.nux.loginsignup.phonenumber.n nVar, in.swiggy.android.nux.loginsignup.phonenumber.n nVar2) {
        y2Var.getClass();
        y2Var2.getClass();
        this.f44423c = y2Var;
        this.f44424d = y2Var2;
        this.f44425e = nVar;
        this.f44426f = nVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            return Intrinsics.e(this.f44423c, rVar.f44423c) && Intrinsics.e(this.f44424d, rVar.f44424d) && this.f44425e == rVar.f44425e && this.f44426f == rVar.f44426f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f44426f.hashCode() + ((this.f44425e.hashCode() + ((this.f44424d.hashCode() + (this.f44423c.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CountryCode(flag=" + this.f44423c + ", code=" + this.f44424d + ", onCodeChanged=" + this.f44425e + ", countryCodeFocusChanged=" + this.f44426f + ")";
    }
}
