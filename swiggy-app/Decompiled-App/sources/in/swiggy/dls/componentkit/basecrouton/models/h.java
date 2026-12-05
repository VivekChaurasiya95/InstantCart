package in.swiggy.dls.componentkit.basecrouton.models;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CroutonBannerCreativeType f80026a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f80027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f80028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f80029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f80030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.animation.core.j0 f80031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.filters.v f80032h;

    public h(CroutonBannerCreativeType croutonBannerCreativeType, String str, in.swiggy.android.dls.imageloading.a aVar, Float f2, long j2, String str2, androidx.compose.animation.core.j0 j0Var, in.swiggy.android.compose.search.result.filters.v vVar) {
        croutonBannerCreativeType.getClass();
        this.f80026a = croutonBannerCreativeType;
        this.b = str;
        this.f80027c = aVar;
        this.f80028d = f2;
        this.f80029e = j2;
        this.f80030f = str2;
        this.f80031g = j0Var;
        this.f80032h = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return this.f80026a == hVar.f80026a && this.b.equals(hVar.b) && this.f80027c.equals(hVar.f80027c) && Intrinsics.e(this.f80028d, hVar.f80028d) && this.f80029e == hVar.f80029e && Intrinsics.e(this.f80030f, hVar.f80030f) && this.f80031g == hVar.f80031g && this.f80032h == hVar.f80032h;
        }
        return false;
    }

    public final int hashCode() {
        int iB = x0.b(this.f80027c, defpackage.w.b(this.f80026a.hashCode() * 31, 31, this.b), 31);
        Float f2 = this.f80028d;
        int iC = androidx.camera.camera2.internal.l.c((iB + (f2 == null ? 0 : f2.hashCode())) * 31, 31, this.f80029e);
        String str = this.f80030f;
        return this.f80032h.hashCode() + ((this.f80031g.hashCode() + ((iC + (str != null ? str.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "CroutonBannerConfig(creativeType=" + this.f80026a + ", assetId=" + this.b + ", imageBuilder=" + this.f80027c + ", aspectRatio=" + this.f80028d + ", autoCloseTimeMs=" + this.f80029e + ", widgetId=" + this.f80030f + ", onClick=" + this.f80031g + ", onImpression=" + this.f80032h + ")";
    }
}
