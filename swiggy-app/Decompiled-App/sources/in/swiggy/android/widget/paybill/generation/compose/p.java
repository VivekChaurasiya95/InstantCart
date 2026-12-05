package in.swiggy.android.widget.paybill.generation.compose;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BillGenerationUiState f76129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DoTextInfoV2 f76130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f76132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f76133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f76134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f76135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f76136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f76137l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Float f76138m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;

    public p(String str, BillGenerationUiState billGenerationUiState, DoTextInfoV2 doTextInfoV2, String str2, boolean z, boolean z2, j jVar, String str3, k kVar, Float f2, int i2, int i3, int i4, int i5) {
        str.getClass();
        billGenerationUiState.getClass();
        this.f76128c = str;
        this.f76129d = billGenerationUiState;
        this.f76130e = doTextInfoV2;
        this.f76131f = str2;
        this.f76132g = z;
        this.f76133h = z2;
        this.f76134i = jVar;
        this.f76135j = str3;
        this.f76136k = kVar;
        this.f76137l = 268;
        this.f76138m = f2;
        this.n = i2;
        this.o = i3;
        this.p = i4;
        this.q = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f76128c, pVar.f76128c) && this.f76129d == pVar.f76129d && Intrinsics.e(this.f76130e, pVar.f76130e) && Intrinsics.e(this.f76131f, pVar.f76131f) && this.f76132g == pVar.f76132g && this.f76133h == pVar.f76133h && Intrinsics.e(this.f76134i, pVar.f76134i) && Intrinsics.e(this.f76135j, pVar.f76135j) && Intrinsics.e(this.f76136k, pVar.f76136k) && this.f76137l == pVar.f76137l && Intrinsics.e(this.f76138m, pVar.f76138m) && this.n == pVar.n && this.o == pVar.o && this.p == pVar.p && this.q == pVar.q;
    }

    public final int hashCode() {
        int iHashCode = (this.f76129d.hashCode() + (this.f76128c.hashCode() * 31)) * 31;
        DoTextInfoV2 doTextInfoV2 = this.f76130e;
        int iHashCode2 = (iHashCode + (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode())) * 31;
        String str = this.f76131f;
        int iC = w.c(w.c((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f76132g), 31, this.f76133h);
        j jVar = this.f76134i;
        int iHashCode3 = (iC + (jVar == null ? 0 : jVar.hashCode())) * 31;
        String str2 = this.f76135j;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        k kVar = this.f76136k;
        int iB = androidx.camera.camera2.internal.l.b(this.f76137l, (iHashCode4 + (kVar == null ? 0 : kVar.hashCode())) * 31, 31);
        Float f2 = this.f76138m;
        return Integer.hashCode(this.q) + androidx.camera.camera2.internal.l.b(this.p, androidx.camera.camera2.internal.l.b(this.o, androidx.camera.camera2.internal.l.b(this.n, androidx.camera.camera2.internal.l.b(0, (iB + (f2 == null ? 0 : f2.hashCode())) * 31, 31), 31), 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76128c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BillGenerationUiItem(id=");
        sb.append(this.f76128c);
        sb.append(", state=");
        sb.append(this.f76129d);
        sb.append(", titleInfo=");
        sb.append(this.f76130e);
        sb.append(", backgroundImageId=");
        sb.append(this.f76131f);
        sb.append(", isDarkAsset=");
        com.airbnb.lottie.compose.a.A(sb, this.f76132g, ", enableDarkAssetSuffix=", this.f76133h, ", description=");
        sb.append(this.f76134i);
        sb.append(", primaryCtaText=");
        sb.append(this.f76135j);
        sb.append(", floatingProgressButton=");
        sb.append(this.f76136k);
        sb.append(", cardHeightDp=");
        sb.append(this.f76137l);
        sb.append(", cardHeightWidthRatio=");
        sb.append(this.f76138m);
        sb.append(", cardTopCornerRadiusDp=0, contentPaddingStartDp=");
        sb.append(this.n);
        sb.append(", contentPaddingEndDp=");
        androidx.camera.camera2.internal.l.B(this.o, this.p, ", contentPaddingTopDp=", ", contentPaddingBottomDp=", sb);
        return androidx.camera.camera2.internal.l.r(sb, this.q, ")");
    }
}
