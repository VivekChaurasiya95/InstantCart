package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81862a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RatingAssetBracket f81863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RatingAssetBracket f81864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConfigurableRatingType f81865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81866f;

    public e0(String str, TextColor textColor, RatingAssetBracket ratingAssetBracket, RatingAssetBracket ratingAssetBracket2, ConfigurableRatingType configurableRatingType, String str2) {
        textColor.getClass();
        ratingAssetBracket.getClass();
        ratingAssetBracket2.getClass();
        configurableRatingType.getClass();
        this.f81862a = str;
        this.b = textColor;
        this.f81863c = ratingAssetBracket;
        this.f81864d = ratingAssetBracket2;
        this.f81865e = configurableRatingType;
        this.f81866f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f81862a, e0Var.f81862a) && this.b == e0Var.b && this.f81863c == e0Var.f81863c && this.f81864d == e0Var.f81864d && this.f81865e == e0Var.f81865e && this.f81866f.equals(e0Var.f81866f);
    }

    public final int hashCode() {
        String str = this.f81862a;
        return this.f81866f.hashCode() + ((this.f81865e.hashCode() + ((this.f81864d.hashCode() + ((this.f81863c.hashCode() + x0.c(this.b, (str == null ? 0 : str.hashCode()) * 31, 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("SubText1Info(subtext1=", this.f81862a, ", subtext1TextColor=", this.b, ", ratingAssetBracket=");
        sbS.append(this.f81863c);
        sbS.append(", ratingAssetBracketXP=");
        sbS.append(this.f81864d);
        sbS.append(", configurableRatingType=");
        sbS.append(this.f81865e);
        sbS.append(", popularity=");
        sbS.append(this.f81866f);
        sbS.append(")");
        return sbS.toString();
    }
}
