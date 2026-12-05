package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.container.model.AnimationType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/BadgeData;", "", "backgroundColour", "", "creativeId", "badgeAnimationType", "Lin/swiggy/android/tejas/commons/container/model/AnimationType;", "borderGradient", "", "shapeEnum", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ShapeEnum;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/container/model/AnimationType;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ShapeEnum;)V", "getBackgroundColour", "()Ljava/lang/String;", "getCreativeId", "getBadgeAnimationType", "()Lin/swiggy/android/tejas/commons/container/model/AnimationType;", "getBorderGradient", "()Ljava/util/List;", "getShapeEnum", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ShapeEnum;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BadgeData {
    private final String backgroundColour;
    private final AnimationType badgeAnimationType;

    @NotNull
    private final List<String> borderGradient;
    private final String creativeId;

    @NotNull
    private final ShapeEnum shapeEnum;

    public BadgeData(String str, String str2, AnimationType animationType, @NotNull List<String> list, @NotNull ShapeEnum shapeEnum) {
        list.getClass();
        shapeEnum.getClass();
        this.backgroundColour = str;
        this.creativeId = str2;
        this.badgeAnimationType = animationType;
        this.borderGradient = list;
        this.shapeEnum = shapeEnum;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BadgeData copy$default(BadgeData badgeData, String str, String str2, AnimationType animationType, List list, ShapeEnum shapeEnum, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = badgeData.backgroundColour;
        }
        if ((i2 & 2) != 0) {
            str2 = badgeData.creativeId;
        }
        if ((i2 & 4) != 0) {
            animationType = badgeData.badgeAnimationType;
        }
        if ((i2 & 8) != 0) {
            list = badgeData.borderGradient;
        }
        if ((i2 & 16) != 0) {
            shapeEnum = badgeData.shapeEnum;
        }
        ShapeEnum shapeEnum2 = shapeEnum;
        AnimationType animationType2 = animationType;
        return badgeData.copy(str, str2, animationType2, list, shapeEnum2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColour() {
        return this.backgroundColour;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AnimationType getBadgeAnimationType() {
        return this.badgeAnimationType;
    }

    @NotNull
    public final List<String> component4() {
        return this.borderGradient;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ShapeEnum getShapeEnum() {
        return this.shapeEnum;
    }

    @NotNull
    public final BadgeData copy(String backgroundColour, String creativeId, AnimationType badgeAnimationType, @NotNull List<String> borderGradient, @NotNull ShapeEnum shapeEnum) {
        borderGradient.getClass();
        shapeEnum.getClass();
        return new BadgeData(backgroundColour, creativeId, badgeAnimationType, borderGradient, shapeEnum);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeData)) {
            return false;
        }
        BadgeData badgeData = (BadgeData) other;
        return Intrinsics.e(this.backgroundColour, badgeData.backgroundColour) && Intrinsics.e(this.creativeId, badgeData.creativeId) && this.badgeAnimationType == badgeData.badgeAnimationType && Intrinsics.e(this.borderGradient, badgeData.borderGradient) && this.shapeEnum == badgeData.shapeEnum;
    }

    public final String getBackgroundColour() {
        return this.backgroundColour;
    }

    public final AnimationType getBadgeAnimationType() {
        return this.badgeAnimationType;
    }

    @NotNull
    public final List<String> getBorderGradient() {
        return this.borderGradient;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    @NotNull
    public final ShapeEnum getShapeEnum() {
        return this.shapeEnum;
    }

    public int hashCode() {
        String str = this.backgroundColour;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.creativeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        AnimationType animationType = this.badgeAnimationType;
        return this.shapeEnum.hashCode() + l.d((iHashCode2 + (animationType != null ? animationType.hashCode() : 0)) * 31, 31, this.borderGradient);
    }

    @NotNull
    public String toString() {
        String str = this.backgroundColour;
        String str2 = this.creativeId;
        AnimationType animationType = this.badgeAnimationType;
        List<String> list = this.borderGradient;
        ShapeEnum shapeEnum = this.shapeEnum;
        StringBuilder sbW = w.w("BadgeData(backgroundColour=", str, ", creativeId=", str2, ", badgeAnimationType=");
        sbW.append(animationType);
        sbW.append(", borderGradient=");
        sbW.append(list);
        sbW.append(", shapeEnum=");
        sbW.append(shapeEnum);
        sbW.append(")");
        return sbW.toString();
    }
}
