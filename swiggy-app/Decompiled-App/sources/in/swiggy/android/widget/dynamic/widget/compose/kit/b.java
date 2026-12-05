package in.swiggy.android.widget.dynamic.widget.compose.kit;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DwBadgeSeparatorUi$Kind f71237a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f71238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f71239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f71240e;

    public b(DwBadgeSeparatorUi$Kind dwBadgeSeparatorUi$Kind, String str, TextColor textColor, TextStyleV2 textStyleV2, float f2) {
        dwBadgeSeparatorUi$Kind.getClass();
        this.f71237a = dwBadgeSeparatorUi$Kind;
        this.b = str;
        this.f71238c = textColor;
        this.f71239d = textStyleV2;
        this.f71240e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f71237a == bVar.f71237a && Intrinsics.e(this.b, bVar.b) && this.f71238c == bVar.f71238c && this.f71239d == bVar.f71239d && Float.compare(this.f71240e, bVar.f71240e) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.f71237a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TextColor textColor = this.f71238c;
        int iHashCode3 = (iHashCode2 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f71239d;
        return Float.hashCode(this.f71240e) + ((iHashCode3 + (textStyleV2 != null ? textStyleV2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DwBadgeSeparatorUi(kind=");
        sb.append(this.f71237a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", textColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f71238c, this.f71239d, ", textStyle=", ", horizontalPaddingDp=", sb);
        return androidx.activity.a.h(this.f71240e, ")", sb);
    }

    public /* synthetic */ b(DwBadgeSeparatorUi$Kind dwBadgeSeparatorUi$Kind, float f2) {
        this(dwBadgeSeparatorUi$Kind, null, null, null, f2);
    }
}
