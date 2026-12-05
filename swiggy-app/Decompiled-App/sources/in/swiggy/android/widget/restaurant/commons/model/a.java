package in.swiggy.android.widget.restaurant.commons.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextStyleV2 f77232a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f77233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f77234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f77235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f77236f;

    public a(TextStyleV2 textStyleV2, TextColor textColor, int i2, Integer num, Integer num2, Integer num3) {
        textStyleV2.getClass();
        textColor.getClass();
        this.f77232a = textStyleV2;
        this.b = textColor;
        this.f77233c = i2;
        this.f77234d = num;
        this.f77235e = num2;
        this.f77236f = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f77232a == aVar.f77232a && this.b == aVar.b && this.f77233c == aVar.f77233c && this.f77234d.equals(aVar.f77234d) && this.f77235e.equals(aVar.f77235e) && this.f77236f.equals(aVar.f77236f);
    }

    public final int hashCode() {
        return this.f77236f.hashCode() + w.c(h.d(this.f77235e, h.d(this.f77234d, l.b(this.f77233c, x0.c(this.b, this.f77232a.hashCode() * 31, 31), 31), 31), 31), 31, true);
    }

    public final String toString() {
        return "RatingsViewConfig(ratingTextStyle=" + this.f77232a + ", ratingTextColor=" + this.b + ", ratingTextMarginTop=" + this.f77233c + ", ratingIconMarginStart=" + this.f77234d + ", ratingIconMarginEnd=" + this.f77235e + ", showCuisine=true, hardAssetSize=" + this.f77236f + ")";
    }
}
