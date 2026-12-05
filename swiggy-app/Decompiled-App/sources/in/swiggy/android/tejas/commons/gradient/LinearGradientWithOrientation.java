package in.swiggy.android.tejas.commons.gradient;

import android.graphics.drawable.GradientDrawable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "Ljava/io/Serializable;", "", "", "colors", "Ljava/util/List;", "a", "()Ljava/util/List;", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "gradientDirection", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "b", "()Landroid/graphics/drawable/GradientDrawable$Orientation;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LinearGradientWithOrientation implements Serializable {

    @SerializedName("colors")
    @NotNull
    private final List<String> colors;

    @SerializedName("gradientDirection")
    @NotNull
    private final GradientDrawable.Orientation gradientDirection;

    public LinearGradientWithOrientation(List list, GradientDrawable.Orientation orientation) {
        list.getClass();
        orientation.getClass();
        this.colors = list;
        this.gradientDirection = orientation;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getColors() {
        return this.colors;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final GradientDrawable.Orientation getGradientDirection() {
        return this.gradientDirection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinearGradientWithOrientation)) {
            return false;
        }
        LinearGradientWithOrientation linearGradientWithOrientation = (LinearGradientWithOrientation) obj;
        return Intrinsics.e(this.colors, linearGradientWithOrientation.colors) && this.gradientDirection == linearGradientWithOrientation.gradientDirection;
    }

    public final int hashCode() {
        return this.gradientDirection.hashCode() + (this.colors.hashCode() * 31);
    }

    public final String toString() {
        return "LinearGradientWithOrientation(colors=" + this.colors + ", gradientDirection=" + this.gradientDirection + ")";
    }
}
