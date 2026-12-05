package in.swiggy.android.widget.compact.item.compose.kit;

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
    public final float f69702a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f69703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f69704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f69705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f69706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CompactItemRatingGradientDirection f69707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f69708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f69709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f69710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f69711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f69712l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f69713m;
    public final h n;
    public final h o;
    public final boolean p;
    public final boolean q;

    public f(float f2, String str, TextColor textColor, TextColor textColor2, TextColor textColor3, List list, CompactItemRatingGradientDirection compactItemRatingGradientDirection, Integer num, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, int i2, int i3, int i4, h hVar, h hVar2, boolean z, boolean z2) {
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        list.getClass();
        compactItemRatingGradientDirection.getClass();
        this.f69702a = f2;
        this.b = str;
        this.f69703c = textColor;
        this.f69704d = textColor2;
        this.f69705e = textColor3;
        this.f69706f = list;
        this.f69707g = compactItemRatingGradientDirection;
        this.f69708h = num;
        this.f69709i = textStyleV2;
        this.f69710j = textStyleV3;
        this.f69711k = i2;
        this.f69712l = i3;
        this.f69713m = i4;
        this.n = hVar;
        this.o = hVar2;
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
        return Float.compare(this.f69702a, fVar.f69702a) == 0 && Intrinsics.e(this.b, fVar.b) && this.f69703c == fVar.f69703c && this.f69704d == fVar.f69704d && this.f69705e == fVar.f69705e && Intrinsics.e(this.f69706f, fVar.f69706f) && this.f69707g == fVar.f69707g && Intrinsics.e(this.f69708h, fVar.f69708h) && this.f69709i == fVar.f69709i && this.f69710j == fVar.f69710j && this.f69711k == fVar.f69711k && this.f69712l == fVar.f69712l && this.f69713m == fVar.f69713m && this.n.equals(fVar.n) && this.o.equals(fVar.o) && this.p == fVar.p && this.q == fVar.q;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f69702a) * 31;
        String str = this.b;
        int iHashCode2 = (this.f69707g.hashCode() + l.d(x0.c(this.f69705e, x0.c(this.f69704d, x0.c(this.f69703c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31, this.f69706f)) * 31;
        Integer num = this.f69708h;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f69709i;
        int iHashCode4 = (iHashCode3 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f69710j;
        return Boolean.hashCode(this.q) + w.c((this.o.hashCode() + ((this.n.hashCode() + l.b(this.f69713m, l.b(this.f69712l, l.b(this.f69711k, (iHashCode4 + (textStyleV3 != null ? textStyleV3.hashCode() : 0)) * 31, 31), 31), 31)) * 31)) * 31, 31, this.p);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompactItemConfigurableRatingUiModel(ratingValue=");
        sb.append(this.f69702a);
        sb.append(", ratingCount=");
        sb.append(this.b);
        sb.append(", ratingIconColor=");
        x0.B(sb, this.f69703c, ", ratingTextColor=", this.f69704d, ", ratingCountTextColor=");
        sb.append(this.f69705e);
        sb.append(", backgroundGradientColors=");
        sb.append(this.f69706f);
        sb.append(", backgroundGradientDirection=");
        sb.append(this.f69707g);
        sb.append(", ratingIconRes=");
        sb.append(this.f69708h);
        sb.append(", ratingTextStyle=");
        sb.append(this.f69709i);
        sb.append(", ratingCountTextStyle=");
        sb.append(this.f69710j);
        sb.append(", backgroundHeightDp=");
        l.B(this.f69711k, this.f69712l, ", ratingIconSizeDp=", ", backgroundCornerRadiusDp=", sb);
        sb.append(this.f69713m);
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
