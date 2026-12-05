package in.swiggy.android.widget.compact.item.v2.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f69798a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f69799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f69800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f69801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f69802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CompactItemV2RatingGradientDirection f69803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f69804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f69805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f69806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f69807k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f69808l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f69809m;
    public final i n;
    public final i o;
    public final boolean p;
    public final boolean q;

    public f(float f2, String str, TextColor textColor, TextColor textColor2, TextColor textColor3, List list, CompactItemV2RatingGradientDirection compactItemV2RatingGradientDirection, Integer num, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, int i2, int i3, int i4, i iVar, i iVar2, boolean z, boolean z2) {
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        list.getClass();
        compactItemV2RatingGradientDirection.getClass();
        this.f69798a = f2;
        this.b = str;
        this.f69799c = textColor;
        this.f69800d = textColor2;
        this.f69801e = textColor3;
        this.f69802f = list;
        this.f69803g = compactItemV2RatingGradientDirection;
        this.f69804h = num;
        this.f69805i = textStyleV2;
        this.f69806j = textStyleV3;
        this.f69807k = i2;
        this.f69808l = i3;
        this.f69809m = i4;
        this.n = iVar;
        this.o = iVar2;
        this.p = z;
        this.q = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f69798a, fVar.f69798a) == 0 && Intrinsics.e(this.b, fVar.b) && this.f69799c == fVar.f69799c && this.f69800d == fVar.f69800d && this.f69801e == fVar.f69801e && Intrinsics.e(this.f69802f, fVar.f69802f) && this.f69803g == fVar.f69803g && Intrinsics.e(this.f69804h, fVar.f69804h) && this.f69805i == fVar.f69805i && this.f69806j == fVar.f69806j && this.f69807k == fVar.f69807k && this.f69808l == fVar.f69808l && this.f69809m == fVar.f69809m && this.n.equals(fVar.n) && this.o.equals(fVar.o) && this.p == fVar.p && this.q == fVar.q;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f69798a) * 31;
        String str = this.b;
        int iHashCode2 = (this.f69803g.hashCode() + l.d(x0.c(this.f69801e, x0.c(this.f69800d, x0.c(this.f69799c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31, this.f69802f)) * 31;
        Integer num = this.f69804h;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f69805i;
        int iHashCode4 = (iHashCode3 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f69806j;
        return Boolean.hashCode(this.q) + w.c((this.o.hashCode() + ((this.n.hashCode() + l.b(this.f69809m, l.b(this.f69808l, l.b(this.f69807k, (iHashCode4 + (textStyleV3 != null ? textStyleV3.hashCode() : 0)) * 31, 31), 31), 31)) * 31)) * 31, 31, this.p);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompactItemV2ConfigurableRatingUiModel(ratingValue=");
        sb.append(this.f69798a);
        sb.append(", ratingCount=");
        sb.append(this.b);
        sb.append(", ratingIconColor=");
        x0.B(sb, this.f69799c, ", ratingTextColor=", this.f69800d, ", ratingCountTextColor=");
        sb.append(this.f69801e);
        sb.append(", backgroundGradientColors=");
        sb.append(this.f69802f);
        sb.append(", backgroundGradientDirection=");
        sb.append(this.f69803g);
        sb.append(", ratingIconRes=");
        sb.append(this.f69804h);
        sb.append(", ratingTextStyle=");
        sb.append(this.f69805i);
        sb.append(", ratingCountTextStyle=");
        sb.append(this.f69806j);
        sb.append(", backgroundHeightDp=");
        l.B(this.f69807k, this.f69808l, ", ratingIconSizeDp=", ", backgroundCornerRadiusDp=", sb);
        sb.append(this.f69809m);
        sb.append(", ratingIconMargins=");
        sb.append(this.n);
        sb.append(", ratingValueMargins=");
        sb.append(this.o);
        sb.append(", ratingTruncateDisabled=");
        sb.append(this.p);
        sb.append(", excludeBottomRightCorner=");
        return w.q(sb, this.q, ")");
    }
}
