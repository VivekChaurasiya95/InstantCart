package in.swiggy.android.tejas.commons.events.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.a;
import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/BorderStyleV2;", "Landroid/os/Parcelable;", "color", "", ComposeSessionReplayConstants.CSS.HEIGHT, "", "blurValue", "opacity", "<init>", "(Ljava/lang/String;FFF)V", "getColor", "()Ljava/lang/String;", "getHeight", "()F", "getBlurValue", "getOpacity", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BorderStyleV2 implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BorderStyleV2> CREATOR = new Creator();
    private final float blurValue;

    @NotNull
    private final String color;
    private final float height;
    private final float opacity;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<BorderStyleV2> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BorderStyleV2 createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BorderStyleV2(parcel.readString(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BorderStyleV2[] newArray(int i2) {
            return new BorderStyleV2[i2];
        }
    }

    public BorderStyleV2(@NotNull String str, float f2, float f3, float f4) {
        str.getClass();
        this.color = str;
        this.height = f2;
        this.blurValue = f3;
        this.opacity = f4;
    }

    public static /* synthetic */ BorderStyleV2 copy$default(BorderStyleV2 borderStyleV2, String str, float f2, float f3, float f4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = borderStyleV2.color;
        }
        if ((i2 & 2) != 0) {
            f2 = borderStyleV2.height;
        }
        if ((i2 & 4) != 0) {
            f3 = borderStyleV2.blurValue;
        }
        if ((i2 & 8) != 0) {
            f4 = borderStyleV2.opacity;
        }
        return borderStyleV2.copy(str, f2, f3, f4);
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
    public final float getBlurValue() {
        return this.blurValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getOpacity() {
        return this.opacity;
    }

    @NotNull
    public final BorderStyleV2 copy(@NotNull String color, float height, float blurValue, float opacity) {
        color.getClass();
        return new BorderStyleV2(color, height, blurValue, opacity);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderStyleV2)) {
            return false;
        }
        BorderStyleV2 borderStyleV2 = (BorderStyleV2) other;
        return Intrinsics.e(this.color, borderStyleV2.color) && Float.compare(this.height, borderStyleV2.height) == 0 && Float.compare(this.blurValue, borderStyleV2.blurValue) == 0 && Float.compare(this.opacity, borderStyleV2.opacity) == 0;
    }

    public final float getBlurValue() {
        return this.blurValue;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getOpacity() {
        return this.opacity;
    }

    public int hashCode() {
        return Float.hashCode(this.opacity) + a1.c(this.blurValue, a1.c(this.height, this.color.hashCode() * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        String str = this.color;
        float f2 = this.height;
        return a.m(com.google.android.gms.internal.ads.a.j("BorderStyleV2(color=", str, ", height=", f2, ", blurValue="), this.blurValue, ", opacity=", this.opacity, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.color);
        dest.writeFloat(this.height);
        dest.writeFloat(this.blurValue);
        dest.writeFloat(this.opacity);
    }
}
