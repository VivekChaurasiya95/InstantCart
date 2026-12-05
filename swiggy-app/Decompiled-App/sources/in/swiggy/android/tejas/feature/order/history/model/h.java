package in.swiggy.android.tejas.feature.order.history.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    @NotNull
    private final String assetId;
    private final boolean isRatingApplicable;
    private final int rating;

    @NotNull
    private final String ratingText;

    @NotNull
    private final String text;

    public h(String str, String str2, int i2, String str3, boolean z) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.isRatingApplicable = z;
        this.text = str;
        this.rating = i2;
        this.ratingText = str2;
        this.assetId = str3;
    }

    public final int a() {
        return this.rating;
    }

    public final boolean b() {
        return this.isRatingApplicable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.isRatingApplicable == hVar.isRatingApplicable && Intrinsics.e(this.text, hVar.text) && this.rating == hVar.rating && Intrinsics.e(this.ratingText, hVar.ratingText) && Intrinsics.e(this.assetId, hVar.assetId);
    }

    public final int hashCode() {
        return this.assetId.hashCode() + w.b(l.b(this.rating, w.b(Boolean.hashCode(this.isRatingApplicable) * 31, 31, this.text), 31), 31, this.ratingText);
    }

    public final String toString() {
        boolean z = this.isRatingApplicable;
        String str = this.text;
        int i2 = this.rating;
        String str2 = this.ratingText;
        String str3 = this.assetId;
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("RatingInfo(isRatingApplicable=", ", text=", str, z, ", rating=");
        androidx.compose.ui.unit.a.x(sbH, i2, ", ratingText=", str2, ", assetId=");
        return l.v(sbH, str3, ")");
    }
}
