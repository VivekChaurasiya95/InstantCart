package in.swiggy.android.dodineoutwidgets.models.luxe;

import defpackage.w;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f46665a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CornerRadius f46667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f46668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f46669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f46670g;

    public b(DoTextInfoV2 doTextInfoV2, String str, String str2, CornerRadius cornerRadius, e eVar, e eVar2, boolean z) {
        str2.getClass();
        this.f46665a = doTextInfoV2;
        this.b = str;
        this.f46666c = str2;
        this.f46667d = cornerRadius;
        this.f46668e = eVar;
        this.f46669f = eVar2;
        this.f46670g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f46665a, bVar.f46665a) && this.b.equals(bVar.b) && Intrinsics.e(this.f46666c, bVar.f46666c) && Intrinsics.e(this.f46667d, bVar.f46667d) && Intrinsics.e(this.f46668e, bVar.f46668e) && Intrinsics.e(this.f46669f, bVar.f46669f) && this.f46670g == bVar.f46670g;
    }

    public final int hashCode() {
        DoTextInfoV2 doTextInfoV2 = this.f46665a;
        int iB = w.b(w.b((doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode()) * 31, 31, this.b), 31, this.f46666c);
        CornerRadius cornerRadius = this.f46667d;
        int iHashCode = (iB + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        e eVar = this.f46668e;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        e eVar2 = this.f46669f;
        return Boolean.hashCode(this.f46670g) + ((iHashCode2 + (eVar2 != null ? eVar2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LuxeOfferUi(text=");
        sb.append(this.f46665a);
        sb.append(", textColor=");
        sb.append(this.b);
        sb.append(", backgroundColor=");
        sb.append(this.f46666c);
        sb.append(", cornerRadius=");
        sb.append(this.f46667d);
        sb.append(", logo=");
        sb.append(this.f46668e);
        sb.append(", icon=");
        sb.append(this.f46669f);
        sb.append(", showSeparator=");
        return w.q(sb, this.f46670g, ")");
    }
}
