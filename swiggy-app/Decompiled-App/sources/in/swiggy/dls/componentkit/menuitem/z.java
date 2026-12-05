package in.swiggy.dls.componentkit.menuitem;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f81174a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RatingInfoSize f81178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f81179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f81180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f81181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f81182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f81183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f81184l;

    public z(float f2, String str, boolean z, boolean z2, String str2, RatingInfoSize ratingInfoSize, int i2, Integer num, TextStyleV2 textStyleV2, TextColor textColor, int i3, int i4) {
        str2 = (i4 & 16) != 0 ? null : str2;
        ratingInfoSize = (i4 & 32) != 0 ? RatingInfoSize.Normal : ratingInfoSize;
        if ((i4 & 64) != 0) {
            i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
            if (3.0f <= f2 && f2 < 4.0f) {
                i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
            } else if (f2 >= 4.0f) {
                i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5;
            }
        }
        num = (i4 & 128) != 0 ? null : num;
        textStyleV2 = (i4 & 256) != 0 ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2;
        textColor = (i4 & 512) != 0 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor;
        boolean z3 = (i4 & 1024) == 0;
        i3 = (i4 & Barcode.FORMAT_PDF417) != 0 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp : i3;
        ratingInfoSize.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        this.f81174a = f2;
        this.b = str;
        this.f81175c = z;
        this.f81176d = z2;
        this.f81177e = str2;
        this.f81178f = ratingInfoSize;
        this.f81179g = i2;
        this.f81180h = num;
        this.f81181i = textStyleV2;
        this.f81182j = textColor;
        this.f81183k = z3;
        this.f81184l = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Float.compare(this.f81174a, zVar.f81174a) == 0 && Intrinsics.e(this.b, zVar.b) && this.f81175c == zVar.f81175c && this.f81176d == zVar.f81176d && Intrinsics.e(this.f81177e, zVar.f81177e) && this.f81178f == zVar.f81178f && this.f81179g == zVar.f81179g && Intrinsics.e(this.f81180h, zVar.f81180h) && this.f81181i == zVar.f81181i && this.f81182j == zVar.f81182j && this.f81183k == zVar.f81183k && this.f81184l == zVar.f81184l;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f81174a) * 31;
        String str = this.b;
        int iC = defpackage.w.c(defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f81175c), 31, this.f81176d);
        String str2 = this.f81177e;
        int iB = androidx.camera.camera2.internal.l.b(this.f81179g, (this.f81178f.hashCode() + ((iC + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31);
        Integer num = this.f81180h;
        return Integer.hashCode(this.f81184l) + defpackage.w.c(x0.c(this.f81182j, com.swiggy.gandalf.widgets.v2.h.b(this.f81181i, (iB + (num != null ? num.hashCode() : 0)) * 31, 31), 31), 31, this.f81183k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingInfo(ratingValue=");
        sb.append(this.f81174a);
        sb.append(", ratingDescription=");
        sb.append(this.b);
        sb.append(", hasRatingV2=");
        com.airbnb.lottie.compose.a.A(sb, this.f81175c, ", hasBackground=", this.f81176d, ", fallBackRating=");
        sb.append(this.f81177e);
        sb.append(", ratingInfoSize=");
        sb.append(this.f81178f);
        sb.append(", ratingColor=");
        sb.append(this.f81179g);
        sb.append(", ratingTextAppearance=");
        sb.append(this.f81180h);
        sb.append(", ratingCountTextStyle=");
        j4.s(this.f81182j, this.f81181i, ", ratingCountTextColor=", ", wrapContentContainer=", sb);
        sb.append(this.f81183k);
        sb.append(", ratingStartMargin=");
        sb.append(this.f81184l);
        sb.append(")");
        return sb.toString();
    }
}
