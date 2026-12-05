package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.compose.screen.host.o6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003JH\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u0006J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0006HÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;", "Landroid/os/Parcelable;", "colours", "", "", "angle", "", "type", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.WIDTH, "<init>", "(Ljava/util/List;ILjava/lang/Integer;II)V", "getColours", "()Ljava/util/List;", "getAngle", "()I", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeight", "getWidth", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;ILjava/lang/Integer;II)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GradientStyle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GradientStyle> CREATOR = new Creator();
    private final int angle;

    @NotNull
    private final List<String> colours;
    private final int height;
    private final Integer type;
    private final int width;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<GradientStyle> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GradientStyle createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GradientStyle(parcel.createStringArrayList(), parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GradientStyle[] newArray(int i2) {
            return new GradientStyle[i2];
        }
    }

    public /* synthetic */ GradientStyle(List list, int i2, Integer num, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i2, (i5 & 4) != 0 ? null : num, (i5 & 8) != 0 ? -1 : i3, (i5 & 16) != 0 ? -1 : i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GradientStyle copy$default(GradientStyle gradientStyle, List list, int i2, Integer num, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            list = gradientStyle.colours;
        }
        if ((i5 & 2) != 0) {
            i2 = gradientStyle.angle;
        }
        if ((i5 & 4) != 0) {
            num = gradientStyle.type;
        }
        if ((i5 & 8) != 0) {
            i3 = gradientStyle.height;
        }
        if ((i5 & 16) != 0) {
            i4 = gradientStyle.width;
        }
        int i6 = i4;
        Integer num2 = num;
        return gradientStyle.copy(list, i2, num2, i3, i6);
    }

    @NotNull
    public final List<String> component1() {
        return this.colours;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAngle() {
        return this.angle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    @NotNull
    public final GradientStyle copy(@NotNull List<String> colours, int angle, Integer type, int height, int width) {
        colours.getClass();
        return new GradientStyle(colours, angle, type, height, width);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GradientStyle)) {
            return false;
        }
        GradientStyle gradientStyle = (GradientStyle) other;
        return Intrinsics.e(this.colours, gradientStyle.colours) && this.angle == gradientStyle.angle && Intrinsics.e(this.type, gradientStyle.type) && this.height == gradientStyle.height && this.width == gradientStyle.width;
    }

    public final int getAngle() {
        return this.angle;
    }

    @NotNull
    public final List<String> getColours() {
        return this.colours;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Integer getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iB = l.b(this.angle, this.colours.hashCode() * 31, 31);
        Integer num = this.type;
        return Integer.hashCode(this.width) + l.b(this.height, (iB + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    @NotNull
    public String toString() {
        List<String> list = this.colours;
        int i2 = this.angle;
        Integer num = this.type;
        int i3 = this.height;
        int i4 = this.width;
        StringBuilder sb = new StringBuilder("GradientStyle(colours=");
        sb.append(list);
        sb.append(", angle=");
        sb.append(i2);
        sb.append(", type=");
        sb.append(num);
        sb.append(", height=");
        sb.append(i3);
        sb.append(", width=");
        return l.r(sb, i4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeStringList(this.colours);
        dest.writeInt(this.angle);
        Integer num = this.type;
        if (num == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num);
        }
        dest.writeInt(this.height);
        dest.writeInt(this.width);
    }

    public GradientStyle(@NotNull List<String> list, int i2, Integer num, int i3, int i4) {
        list.getClass();
        this.colours = list;
        this.angle = i2;
        this.type = num;
        this.height = i3;
        this.width = i4;
    }
}
