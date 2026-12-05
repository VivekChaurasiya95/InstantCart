package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75154a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f75155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f75156d;

    public s(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        this.f75154a = str;
        this.b = str2;
        this.f75155c = z;
        this.f75156d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f75154a, sVar.f75154a) && Intrinsics.e(this.b, sVar.b) && this.f75155c == sVar.f75155c && this.f75156d == sVar.f75156d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f75156d) + w.c(w.b(this.f75154a.hashCode() * 31, 31, this.b), 31, this.f75155c);
    }

    public final String toString() {
        return com.appsflyer.internal.k.k(w.w("MenuCrossSellValueSaverUiData(offerAmount=", this.f75154a, ", message=", this.b, ", isUnlocked="), this.f75155c, ", isBlackUser=", this.f75156d, ")");
    }
}
