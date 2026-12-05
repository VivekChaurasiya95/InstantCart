package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72691a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OpenItemV4MediaType f72693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f72694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f72695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f72696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.open.item.v4.compose.factory.y f72697h;

    public /* synthetic */ t(String str, String str2, boolean z, OpenItemV4MediaType openItemV4MediaType, s sVar, String str3, String str4, int i2) {
        this(str, str2, (i2 & 4) != 0 ? !StringsKt.T(str) : z, openItemV4MediaType, sVar, (i2 & 32) != 0 ? str : str3, (i2 & 64) != 0 ? null : str4, (in.swiggy.android.widget.grid.open.item.v4.compose.factory.y) null);
    }

    public static t a(t tVar, String str, in.swiggy.android.widget.grid.open.item.v4.compose.factory.y yVar, int i2) {
        String str2 = tVar.f72691a;
        String str3 = tVar.b;
        boolean z = tVar.f72692c;
        OpenItemV4MediaType openItemV4MediaType = tVar.f72693d;
        s sVar = tVar.f72694e;
        if ((i2 & 32) != 0) {
            str = tVar.f72695f;
        }
        String str4 = str;
        String str5 = tVar.f72696g;
        if ((i2 & 128) != 0) {
            yVar = tVar.f72697h;
        }
        tVar.getClass();
        str2.getClass();
        str3.getClass();
        openItemV4MediaType.getClass();
        str4.getClass();
        return new t(str2, str3, z, openItemV4MediaType, sVar, str4, str5, yVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.f72691a, tVar.f72691a) && Intrinsics.e(this.b, tVar.b) && this.f72692c == tVar.f72692c && this.f72693d == tVar.f72693d && Intrinsics.e(this.f72694e, tVar.f72694e) && Intrinsics.e(this.f72695f, tVar.f72695f) && Intrinsics.e(this.f72696g, tVar.f72696g) && Intrinsics.e(this.f72697h, tVar.f72697h);
    }

    public final int hashCode() {
        int iHashCode = (this.f72693d.hashCode() + defpackage.w.c(defpackage.w.b(this.f72691a.hashCode() * 31, 31, this.b), 31, this.f72692c)) * 31;
        s sVar = this.f72694e;
        int iB = defpackage.w.b((iHashCode + (sVar == null ? 0 : sVar.hashCode())) * 31, 31, this.f72695f);
        String str = this.f72696g;
        int iHashCode2 = (iB + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.widget.grid.open.item.v4.compose.factory.y yVar = this.f72697h;
        return iHashCode2 + (yVar != null ? yVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OpenItemV4MediaUiModel(imageUrl=", this.f72691a, ", contentDescription=", this.b, ", hasMedia=");
        sbW.append(this.f72692c);
        sbW.append(", mediaType=");
        sbW.append(this.f72693d);
        sbW.append(", background=");
        sbW.append(this.f72694e);
        sbW.append(", id=");
        sbW.append(this.f72695f);
        sbW.append(", videoAssetId=");
        sbW.append(this.f72696g);
        sbW.append(", listingVideo=");
        sbW.append(this.f72697h);
        sbW.append(")");
        return sbW.toString();
    }

    public t(String str, String str2, boolean z, OpenItemV4MediaType openItemV4MediaType, s sVar, String str3, String str4, in.swiggy.android.widget.grid.open.item.v4.compose.factory.y yVar) {
        str.getClass();
        str2.getClass();
        openItemV4MediaType.getClass();
        str3.getClass();
        this.f72691a = str;
        this.b = str2;
        this.f72692c = z;
        this.f72693d = openItemV4MediaType;
        this.f72694e = sVar;
        this.f72695f = str3;
        this.f72696g = str4;
        this.f72697h = yVar;
    }
}
