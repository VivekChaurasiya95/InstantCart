package in.swiggy.android.widget.presearchquery.compose.factory;

import defpackage.w;
import in.swiggy.android.widget.menu.header.compose.a0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76195a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f76198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function2 f76199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f76200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a0 f76201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f76202i;

    public g(int i2, int i3, int i4, int i5, h hVar, Function2 function2, h hVar2, a0 a0Var, Boolean bool) {
        this.f76195a = i2;
        this.b = i3;
        this.f76196c = i4;
        this.f76197d = i5;
        this.f76198e = hVar;
        this.f76199f = function2;
        this.f76200g = hVar2;
        this.f76201h = a0Var;
        this.f76202i = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f76195a == gVar.f76195a && this.b == gVar.b && this.f76196c == gVar.f76196c && this.f76197d == gVar.f76197d && this.f76198e == gVar.f76198e && this.f76199f.equals(gVar.f76199f) && this.f76200g == gVar.f76200g && this.f76201h == gVar.f76201h && Intrinsics.e(this.f76202i, gVar.f76202i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f76201h.hashCode() + ((this.f76200g.hashCode() + ((this.f76199f.hashCode() + ((this.f76198e.hashCode() + androidx.camera.camera2.internal.l.b(this.f76197d, androidx.camera.camera2.internal.l.b(this.f76196c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f76195a) * 31, 31), 31), 31)) * 31)) * 31)) * 31)) * 31;
        Boolean bool = this.f76202i;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sbU = w.u("PreSearchQueryRuntime(maximumLines=", ", maximumQueryLength=", this.f76195a, this.b, ", availableWidthDp=");
        androidx.camera.camera2.internal.l.B(this.f76196c, this.f76197d, ", maximumItems=", ", buildRemoteImageUrl=", sbU);
        sbU.append(this.f76198e);
        sbU.append(", measureQueryWidth=");
        sbU.append(this.f76199f);
        sbU.append(", accessibility=");
        sbU.append(this.f76200g);
        sbU.append(", titleAccessibility=");
        sbU.append(this.f76201h);
        sbU.append(", showBottomDividerOverride=");
        return com.appsflyer.internal.k.j(sbU, this.f76202i, ")");
    }
}
