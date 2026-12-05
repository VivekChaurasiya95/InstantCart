package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.appcompat.widget.a1;
import com.google.android.gms.internal.ads.a;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/CategoryItemBorderStyle;", "Ljava/io/Serializable;", "color", "", ComposeSessionReplayConstants.CSS.HEIGHT, "", "opacity", "blurValue", "radius", "gap", "<init>", "(Ljava/lang/String;FFFFF)V", "getColor", "()Ljava/lang/String;", "getHeight", "()F", "getOpacity", "getBlurValue", "getRadius", "getGap", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CategoryItemBorderStyle implements Serializable {
    private final float blurValue;

    @NotNull
    private final String color;
    private final float gap;
    private final float height;
    private final float opacity;
    private final float radius;

    public CategoryItemBorderStyle(@NotNull String str, float f2, float f3, float f4, float f5, float f6) {
        str.getClass();
        this.color = str;
        this.height = f2;
        this.opacity = f3;
        this.blurValue = f4;
        this.radius = f5;
        this.gap = f6;
    }

    public static /* synthetic */ CategoryItemBorderStyle copy$default(CategoryItemBorderStyle categoryItemBorderStyle, String str, float f2, float f3, float f4, float f5, float f6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = categoryItemBorderStyle.color;
        }
        if ((i2 & 2) != 0) {
            f2 = categoryItemBorderStyle.height;
        }
        if ((i2 & 4) != 0) {
            f3 = categoryItemBorderStyle.opacity;
        }
        if ((i2 & 8) != 0) {
            f4 = categoryItemBorderStyle.blurValue;
        }
        if ((i2 & 16) != 0) {
            f5 = categoryItemBorderStyle.radius;
        }
        if ((i2 & 32) != 0) {
            f6 = categoryItemBorderStyle.gap;
        }
        float f7 = f5;
        float f8 = f6;
        return categoryItemBorderStyle.copy(str, f2, f3, f4, f7, f8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getOpacity() {
        return this.opacity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getBlurValue() {
        return this.blurValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getGap() {
        return this.gap;
    }

    @NotNull
    public final CategoryItemBorderStyle copy(@NotNull String color, float height, float opacity, float blurValue, float radius, float gap) {
        color.getClass();
        return new CategoryItemBorderStyle(color, height, opacity, blurValue, radius, gap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryItemBorderStyle)) {
            return false;
        }
        CategoryItemBorderStyle categoryItemBorderStyle = (CategoryItemBorderStyle) other;
        return Intrinsics.e(this.color, categoryItemBorderStyle.color) && Float.compare(this.height, categoryItemBorderStyle.height) == 0 && Float.compare(this.opacity, categoryItemBorderStyle.opacity) == 0 && Float.compare(this.blurValue, categoryItemBorderStyle.blurValue) == 0 && Float.compare(this.radius, categoryItemBorderStyle.radius) == 0 && Float.compare(this.gap, categoryItemBorderStyle.gap) == 0;
    }

    public final float getBlurValue() {
        return this.blurValue;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final float getGap() {
        return this.gap;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getOpacity() {
        return this.opacity;
    }

    public final float getRadius() {
        return this.radius;
    }

    public int hashCode() {
        return Float.hashCode(this.gap) + a1.c(this.radius, a1.c(this.blurValue, a1.c(this.opacity, a1.c(this.height, this.color.hashCode() * 31, 31), 31), 31), 31);
    }

    @NotNull
    public String toString() {
        String str = this.color;
        float f2 = this.height;
        float f3 = this.opacity;
        float f4 = this.blurValue;
        float f5 = this.radius;
        float f6 = this.gap;
        StringBuilder sbJ = a.j("CategoryItemBorderStyle(color=", str, ", height=", f2, ", opacity=");
        a.x(sbJ, f3, ", blurValue=", f4, ", radius=");
        return androidx.activity.a.m(sbJ, f5, ", gap=", f6, ")");
    }
}
