package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class w extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44432a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f44433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f44434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.facebook.appevents.cloudbridge.c f44435e;

    public w(String str, boolean z, v vVar, boolean z2, s sVar, int i2) {
        vVar = (i2 & 4) != 0 ? null : vVar;
        z2 = (i2 & 8) != 0 ? false : z2;
        sVar = (i2 & 16) != 0 ? null : sVar;
        this.f44432a = str;
        this.b = z;
        this.f44433c = vVar;
        this.f44434d = z2;
        this.f44435e = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f44432a, wVar.f44432a) && this.b == wVar.b && Intrinsics.e(this.f44433c, wVar.f44433c) && this.f44434d == wVar.f44434d && Intrinsics.e(this.f44435e, wVar.f44435e);
    }

    public final int hashCode() {
        String str = this.f44432a;
        int iC = defpackage.w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        v vVar = this.f44433c;
        int iC2 = defpackage.w.c((iC + (vVar == null ? 0 : vVar.hashCode())) * 31, 31, this.f44434d);
        com.facebook.appevents.cloudbridge.c cVar = this.f44435e;
        return iC2 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("Filled(hintText=", this.f44432a, ", isEnabled=", this.b, ", textFieldRHS=");
        sbR.append(this.f44433c);
        sbR.append(", isError=");
        sbR.append(this.f44434d);
        sbR.append(", textFieldLHS=");
        sbR.append(this.f44435e);
        sbR.append(")");
        return sbR.toString();
    }
}
