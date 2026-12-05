package in.swiggy.android.listingkit.utils;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55471a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f55474e;

    public d(String str, boolean z, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.u(str2, str3, str4);
        this.f55471a = str;
        this.b = z;
        this.f55472c = str2;
        this.f55473d = str3;
        this.f55474e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f55471a, dVar.f55471a) && this.b == dVar.b && Intrinsics.e(this.f55472c, dVar.f55472c) && Intrinsics.e(this.f55473d, dVar.f55473d) && Intrinsics.e(this.f55474e, dVar.f55474e);
    }

    public final int hashCode() {
        String str = this.f55471a;
        return this.f55474e.hashCode() + w.b(w.b(w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.f55472c), 31, this.f55473d);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("FrequencyCappingData(entityType=", this.f55471a, ", frequencyCappingEnabled=", this.b, ", entityId=");
        androidx.compose.ui.unit.a.z(sbR, this.f55472c, ", screenName=", this.f55473d, ", widgetId=");
        return androidx.camera.camera2.internal.l.v(sbR, this.f55474e, ")");
    }
}
