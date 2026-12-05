package in.swiggy.android.dodineoutwidgets.models;

import androidx.appcompat.widget.a1;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInfoV2 f46611a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f46612c;

    public a(TextInfoV2 textInfoV2, e eVar, Integer num) {
        this.f46611a = textInfoV2;
        this.b = eVar;
        this.f46612c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f46611a, aVar.f46611a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f46612c, aVar.f46612c);
    }

    public final int hashCode() {
        TextInfoV2 textInfoV2 = this.f46611a;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        e eVar = this.b;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Integer num = this.f46612c;
        return Boolean.hashCode(false) + ((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmallTileOfferUi(text=");
        sb.append(this.f46611a);
        sb.append(", logo=");
        sb.append(this.b);
        sb.append(", logoPlaceholderRes=");
        return a1.l(sb, this.f46612c, ", isPlaceholder=false)");
    }
}
