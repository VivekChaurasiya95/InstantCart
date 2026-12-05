package in.swiggy.android.tejas.commons.listing.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jx\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00100J\u0006\u00101\u001a\u00020\u000bJ\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u00020\u000bHÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006="}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "Landroid/os/Parcelable;", "containerPadding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "containerColor", "", "containerCornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "gradientStyle", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;", ComposeSessionReplayConstants.CSS.WIDTH, "", ComposeSessionReplayConstants.CSS.HEIGHT, "cornerRadius", "", "backgroundColor", "borderStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerBorderStyle;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerBorderStyle;)V", "getContainerPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getContainerColor", "()Ljava/lang/String;", "getContainerCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getGradientStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;", "getWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeight", "getCornerRadius", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBackgroundColor", "getBorderStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerBorderStyle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerBorderStyle;)Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContainerStyle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ContainerStyle> CREATOR = new Creator();
    private final String backgroundColor;
    private final ContainerBorderStyle borderStyle;
    private final String containerColor;
    private final CornerRadius containerCornerRadius;

    @NotNull
    private final Padding containerPadding;
    private final Float cornerRadius;
    private final GradientStyle gradientStyle;
    private final Integer height;
    private final Integer width;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<ContainerStyle> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ContainerStyle createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ContainerStyle(Padding.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() == 0 ? null : CornerRadius.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : GradientStyle.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readString(), parcel.readInt() != 0 ? ContainerBorderStyle.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ContainerStyle[] newArray(int i2) {
            return new ContainerStyle[i2];
        }
    }

    public /* synthetic */ ContainerStyle(Padding padding, String str, CornerRadius cornerRadius, GradientStyle gradientStyle, Integer num, Integer num2, Float f2, String str2, ContainerBorderStyle containerBorderStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(padding, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : cornerRadius, (i2 & 8) != 0 ? null : gradientStyle, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2, (i2 & 64) != 0 ? null : f2, (i2 & 128) != 0 ? null : str2, (i2 & 256) != 0 ? null : containerBorderStyle);
    }

    public static /* synthetic */ ContainerStyle copy$default(ContainerStyle containerStyle, Padding padding, String str, CornerRadius cornerRadius, GradientStyle gradientStyle, Integer num, Integer num2, Float f2, String str2, ContainerBorderStyle containerBorderStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            padding = containerStyle.containerPadding;
        }
        if ((i2 & 2) != 0) {
            str = containerStyle.containerColor;
        }
        if ((i2 & 4) != 0) {
            cornerRadius = containerStyle.containerCornerRadius;
        }
        if ((i2 & 8) != 0) {
            gradientStyle = containerStyle.gradientStyle;
        }
        if ((i2 & 16) != 0) {
            num = containerStyle.width;
        }
        if ((i2 & 32) != 0) {
            num2 = containerStyle.height;
        }
        if ((i2 & 64) != 0) {
            f2 = containerStyle.cornerRadius;
        }
        if ((i2 & 128) != 0) {
            str2 = containerStyle.backgroundColor;
        }
        if ((i2 & 256) != 0) {
            containerBorderStyle = containerStyle.borderStyle;
        }
        String str3 = str2;
        ContainerBorderStyle containerBorderStyle2 = containerBorderStyle;
        Integer num3 = num2;
        Float f3 = f2;
        Integer num4 = num;
        CornerRadius cornerRadius2 = cornerRadius;
        return containerStyle.copy(padding, str, cornerRadius2, gradientStyle, num4, num3, f3, str3, containerBorderStyle2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Padding getContainerPadding() {
        return this.containerPadding;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContainerColor() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CornerRadius getContainerCornerRadius() {
        return this.containerCornerRadius;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GradientStyle getGradientStyle() {
        return this.gradientStyle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Float getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ContainerBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    public final ContainerStyle copy(@NotNull Padding containerPadding, String containerColor, CornerRadius containerCornerRadius, GradientStyle gradientStyle, Integer width, Integer height, Float cornerRadius, String backgroundColor, ContainerBorderStyle borderStyle) {
        containerPadding.getClass();
        return new ContainerStyle(containerPadding, containerColor, containerCornerRadius, gradientStyle, width, height, cornerRadius, backgroundColor, borderStyle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerStyle)) {
            return false;
        }
        ContainerStyle containerStyle = (ContainerStyle) other;
        return Intrinsics.e(this.containerPadding, containerStyle.containerPadding) && Intrinsics.e(this.containerColor, containerStyle.containerColor) && Intrinsics.e(this.containerCornerRadius, containerStyle.containerCornerRadius) && Intrinsics.e(this.gradientStyle, containerStyle.gradientStyle) && Intrinsics.e(this.width, containerStyle.width) && Intrinsics.e(this.height, containerStyle.height) && Intrinsics.e(this.cornerRadius, containerStyle.cornerRadius) && Intrinsics.e(this.backgroundColor, containerStyle.backgroundColor) && Intrinsics.e(this.borderStyle, containerStyle.borderStyle);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final ContainerBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    public final String getContainerColor() {
        return this.containerColor;
    }

    public final CornerRadius getContainerCornerRadius() {
        return this.containerCornerRadius;
    }

    @NotNull
    public final Padding getContainerPadding() {
        return this.containerPadding;
    }

    public final Float getCornerRadius() {
        return this.cornerRadius;
    }

    public final GradientStyle getGradientStyle() {
        return this.gradientStyle;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = this.containerPadding.hashCode() * 31;
        String str = this.containerColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CornerRadius cornerRadius = this.containerCornerRadius;
        int iHashCode3 = (iHashCode2 + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        GradientStyle gradientStyle = this.gradientStyle;
        int iHashCode4 = (iHashCode3 + (gradientStyle == null ? 0 : gradientStyle.hashCode())) * 31;
        Integer num = this.width;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f2 = this.cornerRadius;
        int iHashCode7 = (iHashCode6 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.backgroundColor;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ContainerBorderStyle containerBorderStyle = this.borderStyle;
        return iHashCode8 + (containerBorderStyle != null ? containerBorderStyle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Padding padding = this.containerPadding;
        String str = this.containerColor;
        CornerRadius cornerRadius = this.containerCornerRadius;
        GradientStyle gradientStyle = this.gradientStyle;
        Integer num = this.width;
        Integer num2 = this.height;
        Float f2 = this.cornerRadius;
        String str2 = this.backgroundColor;
        ContainerBorderStyle containerBorderStyle = this.borderStyle;
        StringBuilder sb = new StringBuilder("ContainerStyle(containerPadding=");
        sb.append(padding);
        sb.append(", containerColor=");
        sb.append(str);
        sb.append(", containerCornerRadius=");
        sb.append(cornerRadius);
        sb.append(", gradientStyle=");
        sb.append(gradientStyle);
        sb.append(", width=");
        a1.A(sb, num, ", height=", num2, ", cornerRadius=");
        sb.append(f2);
        sb.append(", backgroundColor=");
        sb.append(str2);
        sb.append(", borderStyle=");
        sb.append(containerBorderStyle);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        this.containerPadding.writeToParcel(dest, flags);
        dest.writeString(this.containerColor);
        CornerRadius cornerRadius = this.containerCornerRadius;
        if (cornerRadius == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cornerRadius.writeToParcel(dest, flags);
        }
        GradientStyle gradientStyle = this.gradientStyle;
        if (gradientStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gradientStyle.writeToParcel(dest, flags);
        }
        Integer num = this.width;
        if (num == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num);
        }
        Integer num2 = this.height;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num2);
        }
        Float f2 = this.cornerRadius;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            n0.y(dest, 1, f2);
        }
        dest.writeString(this.backgroundColor);
        ContainerBorderStyle containerBorderStyle = this.borderStyle;
        if (containerBorderStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            containerBorderStyle.writeToParcel(dest, flags);
        }
    }

    public ContainerStyle(@NotNull Padding padding, String str, CornerRadius cornerRadius, GradientStyle gradientStyle, Integer num, Integer num2, Float f2, String str2, ContainerBorderStyle containerBorderStyle) {
        padding.getClass();
        this.containerPadding = padding;
        this.containerColor = str;
        this.containerCornerRadius = cornerRadius;
        this.gradientStyle = gradientStyle;
        this.width = num;
        this.height = num2;
        this.cornerRadius = f2;
        this.backgroundColor = str2;
        this.borderStyle = containerBorderStyle;
    }
}
