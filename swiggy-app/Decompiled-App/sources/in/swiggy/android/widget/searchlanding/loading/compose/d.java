package in.swiggy.android.widget.searchlanding.loading.compose;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78139a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f78140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78141d;

    public d(String str, int i2, int i3, String str2) {
        this.f78139a = str;
        this.b = i2;
        this.f78140c = i3;
        this.f78141d = str2;
        if ((!StringsKt.T(str)) ^ (i2 > 0)) {
            return;
        }
        com.google.gson.internal.c.t("Search landing Lottie requires exactly one remote or local source.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f78139a.equals(dVar.f78139a) && this.b == dVar.b && this.f78140c == dVar.f78140c && Intrinsics.e(this.f78141d, dVar.f78141d);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f78140c, androidx.camera.camera2.internal.l.b(this.b, this.f78139a.hashCode() * 31, 31), 31);
        String str = this.f78141d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.h(androidx.activity.a.r(this.b, "Lottie(url=", this.f78139a, ", rawAssetRes=", ", repeatCount="), this.f78140c, ", quote=", this.f78141d, ")");
    }
}
