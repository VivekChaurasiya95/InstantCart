package in.swiggy.android.tejas.commons.gradient;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0011\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/gradient/GradientStyle;", "Landroid/os/Parcelable;", "", "", "colors", "Ljava/util/List;", "b", "()Ljava/util/List;", "", "angle", "I", "a", "()I", "type", "c", ComposeSessionReplayConstants.CSS.WIDTH, "getWidth", ComposeSessionReplayConstants.CSS.HEIGHT, "getHeight", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GradientStyle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GradientStyle> CREATOR = new a();
    private final int angle;

    @NotNull
    private final List<String> colors;
    private final int height;
    private final int type;
    private final int width;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GradientStyle(parcel.createStringArrayList(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new GradientStyle[i2];
        }
    }

    public GradientStyle(List list, int i2, int i3, int i4, int i5) {
        list.getClass();
        this.colors = list;
        this.angle = i2;
        this.type = i3;
        this.width = i4;
        this.height = i5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getAngle() {
        return this.angle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getColors() {
        return this.colors;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GradientStyle)) {
            return false;
        }
        GradientStyle gradientStyle = (GradientStyle) obj;
        return Intrinsics.e(this.colors, gradientStyle.colors) && this.angle == gradientStyle.angle && this.type == gradientStyle.type && this.width == gradientStyle.width && this.height == gradientStyle.height;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int hashCode() {
        return Integer.hashCode(this.height) + l.b(this.width, l.b(this.type, l.b(this.angle, this.colors.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        List<String> list = this.colors;
        int i2 = this.angle;
        int i3 = this.type;
        int i4 = this.width;
        int i5 = this.height;
        StringBuilder sb = new StringBuilder("GradientStyle(colors=");
        sb.append(list);
        sb.append(", angle=");
        sb.append(i2);
        sb.append(", type=");
        l.B(i3, i4, ", width=", ", height=", sb);
        return l.r(sb, i5, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeStringList(this.colors);
        parcel.writeInt(this.angle);
        parcel.writeInt(this.type);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
    }
}
