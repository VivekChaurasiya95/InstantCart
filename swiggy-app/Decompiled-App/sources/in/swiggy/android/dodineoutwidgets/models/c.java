package in.swiggy.android.dodineoutwidgets.models;

import defpackage.w;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInfoV2 f46655a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CornerRadius f46657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f46659f;

    public c(TextInfoV2 textInfoV2, e eVar, String str, CornerRadius cornerRadius, String str2, float f2) {
        str.getClass();
        str2.getClass();
        this.f46655a = textInfoV2;
        this.b = eVar;
        this.f46656c = str;
        this.f46657d = cornerRadius;
        this.f46658e = str2;
        this.f46659f = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f46655a, cVar.f46655a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f46656c, cVar.f46656c) && Intrinsics.e(this.f46657d, cVar.f46657d) && Intrinsics.e(this.f46658e, cVar.f46658e) && Float.compare(this.f46659f, cVar.f46659f) == 0;
    }

    public final int hashCode() {
        TextInfoV2 textInfoV2 = this.f46655a;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        e eVar = this.b;
        int iB = w.b((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.f46656c);
        CornerRadius cornerRadius = this.f46657d;
        return Float.hashCode(this.f46659f) + w.b((iB + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 31, 31, this.f46658e);
    }

    public final String toString() {
        return "TagUi(title=" + this.f46655a + ", logo=" + this.b + ", backgroundColor=" + this.f46656c + ", cornerRadius=" + this.f46657d + ", borderColor=" + this.f46658e + ", borderWidth=" + this.f46659f + ")";
    }
}
