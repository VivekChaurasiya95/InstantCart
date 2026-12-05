package in.swiggy.android.feature.dbbpopup.datamodel;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48326a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f48328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48329e;

    public g(String str, int i2, int i3, in.swiggy.android.dls.imageloading.e eVar, String str2) {
        str.getClass();
        this.f48326a = str;
        this.b = i2;
        this.f48327c = i3;
        this.f48328d = eVar;
        this.f48329e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f48326a, gVar.f48326a) && this.b == gVar.b && this.f48327c == gVar.f48327c && this.f48328d.equals(gVar.f48328d) && this.f48329e.equals(gVar.f48329e);
    }

    public final int hashCode() {
        return this.f48329e.hashCode() + o6.a(l.b(this.f48327c, l.b(this.b, this.f48326a.hashCode() * 31, 31), 31), 31, this.f48328d);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "HighlightedBusinessLine(businessLine=", this.f48326a, ", totalItems=", ", businessLinePosition=");
        sbR.append(this.f48327c);
        sbR.append(", iconAssetData=");
        sbR.append(this.f48328d);
        sbR.append(", deeplink=");
        return l.v(sbR, this.f48329e, ")");
    }
}
