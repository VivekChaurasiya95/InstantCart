package in.swiggy.android.tejas.commons.listing.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorderStyle;", "Landroid/os/Parcelable;", ComposeSessionReplayConstants.CSS.TOP, "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;", "bottom", "left", ComposeSessionReplayConstants.CSS.RIGHT, "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;)V", "getTop", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;", "getBottom", "getLeft", "getRight", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class WidgetBorderStyle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<WidgetBorderStyle> CREATOR = new Creator();
    private final WidgetBorder bottom;
    private final WidgetBorder left;
    private final WidgetBorder right;
    private final WidgetBorder top;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<WidgetBorderStyle> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WidgetBorderStyle createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new WidgetBorderStyle(parcel.readInt() == 0 ? null : WidgetBorder.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : WidgetBorder.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : WidgetBorder.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? WidgetBorder.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WidgetBorderStyle[] newArray(int i2) {
            return new WidgetBorderStyle[i2];
        }
    }

    public WidgetBorderStyle(WidgetBorder widgetBorder, WidgetBorder widgetBorder2, WidgetBorder widgetBorder3, WidgetBorder widgetBorder4) {
        this.top = widgetBorder;
        this.bottom = widgetBorder2;
        this.left = widgetBorder3;
        this.right = widgetBorder4;
    }

    public static /* synthetic */ WidgetBorderStyle copy$default(WidgetBorderStyle widgetBorderStyle, WidgetBorder widgetBorder, WidgetBorder widgetBorder2, WidgetBorder widgetBorder3, WidgetBorder widgetBorder4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            widgetBorder = widgetBorderStyle.top;
        }
        if ((i2 & 2) != 0) {
            widgetBorder2 = widgetBorderStyle.bottom;
        }
        if ((i2 & 4) != 0) {
            widgetBorder3 = widgetBorderStyle.left;
        }
        if ((i2 & 8) != 0) {
            widgetBorder4 = widgetBorderStyle.right;
        }
        return widgetBorderStyle.copy(widgetBorder, widgetBorder2, widgetBorder3, widgetBorder4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WidgetBorder getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WidgetBorder getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WidgetBorder getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WidgetBorder getRight() {
        return this.right;
    }

    @NotNull
    public final WidgetBorderStyle copy(WidgetBorder top, WidgetBorder bottom, WidgetBorder left, WidgetBorder right) {
        return new WidgetBorderStyle(top, bottom, left, right);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetBorderStyle)) {
            return false;
        }
        WidgetBorderStyle widgetBorderStyle = (WidgetBorderStyle) other;
        return Intrinsics.e(this.top, widgetBorderStyle.top) && Intrinsics.e(this.bottom, widgetBorderStyle.bottom) && Intrinsics.e(this.left, widgetBorderStyle.left) && Intrinsics.e(this.right, widgetBorderStyle.right);
    }

    public final WidgetBorder getBottom() {
        return this.bottom;
    }

    public final WidgetBorder getLeft() {
        return this.left;
    }

    public final WidgetBorder getRight() {
        return this.right;
    }

    public final WidgetBorder getTop() {
        return this.top;
    }

    public int hashCode() {
        WidgetBorder widgetBorder = this.top;
        int iHashCode = (widgetBorder == null ? 0 : widgetBorder.hashCode()) * 31;
        WidgetBorder widgetBorder2 = this.bottom;
        int iHashCode2 = (iHashCode + (widgetBorder2 == null ? 0 : widgetBorder2.hashCode())) * 31;
        WidgetBorder widgetBorder3 = this.left;
        int iHashCode3 = (iHashCode2 + (widgetBorder3 == null ? 0 : widgetBorder3.hashCode())) * 31;
        WidgetBorder widgetBorder4 = this.right;
        return iHashCode3 + (widgetBorder4 != null ? widgetBorder4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WidgetBorderStyle(top=" + this.top + ", bottom=" + this.bottom + ", left=" + this.left + ", right=" + this.right + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        WidgetBorder widgetBorder = this.top;
        if (widgetBorder == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            widgetBorder.writeToParcel(dest, flags);
        }
        WidgetBorder widgetBorder2 = this.bottom;
        if (widgetBorder2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            widgetBorder2.writeToParcel(dest, flags);
        }
        WidgetBorder widgetBorder3 = this.left;
        if (widgetBorder3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            widgetBorder3.writeToParcel(dest, flags);
        }
        WidgetBorder widgetBorder4 = this.right;
        if (widgetBorder4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            widgetBorder4.writeToParcel(dest, flags);
        }
    }
}
