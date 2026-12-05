package in.swiggy.android.tejas.commons.listing.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIconStyle;", "Landroid/os/Parcelable;", ComposeSessionReplayConstants.CSS.WIDTH, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;)V", "getWidth", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getHeight", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OverlayIconStyle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OverlayIconStyle> CREATOR = new Creator();
    private final Dimension height;
    private final Dimension width;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<OverlayIconStyle> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OverlayIconStyle createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OverlayIconStyle(parcel.readInt() == 0 ? null : Dimension.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Dimension.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OverlayIconStyle[] newArray(int i2) {
            return new OverlayIconStyle[i2];
        }
    }

    public /* synthetic */ OverlayIconStyle(Dimension dimension, Dimension dimension2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2);
    }

    public static /* synthetic */ OverlayIconStyle copy$default(OverlayIconStyle overlayIconStyle, Dimension dimension, Dimension dimension2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dimension = overlayIconStyle.width;
        }
        if ((i2 & 2) != 0) {
            dimension2 = overlayIconStyle.height;
        }
        return overlayIconStyle.copy(dimension, dimension2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Dimension getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    @NotNull
    public final OverlayIconStyle copy(Dimension width, Dimension height) {
        return new OverlayIconStyle(width, height);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlayIconStyle)) {
            return false;
        }
        OverlayIconStyle overlayIconStyle = (OverlayIconStyle) other;
        return Intrinsics.e(this.width, overlayIconStyle.width) && Intrinsics.e(this.height, overlayIconStyle.height);
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public int hashCode() {
        Dimension dimension = this.width;
        int iHashCode = (dimension == null ? 0 : dimension.hashCode()) * 31;
        Dimension dimension2 = this.height;
        return iHashCode + (dimension2 != null ? dimension2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OverlayIconStyle(width=" + this.width + ", height=" + this.height + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        Dimension dimension = this.width;
        if (dimension == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dimension.writeToParcel(dest, flags);
        }
        Dimension dimension2 = this.height;
        if (dimension2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dimension2.writeToParcel(dest, flags);
        }
    }

    public OverlayIconStyle(Dimension dimension, Dimension dimension2) {
        this.width = dimension;
        this.height = dimension2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OverlayIconStyle() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
