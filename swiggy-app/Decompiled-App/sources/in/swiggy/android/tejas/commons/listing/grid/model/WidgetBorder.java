package in.swiggy.android.tejas.commons.listing.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;", "Landroid/os/Parcelable;", "color", "", ComposeSessionReplayConstants.CSS.HEIGHT, "", "<init>", "(Ljava/lang/String;F)V", "getColor", "()Ljava/lang/String;", "getHeight", "()F", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class WidgetBorder implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<WidgetBorder> CREATOR = new Creator();
    private final String color;
    private final float height;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<WidgetBorder> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WidgetBorder createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new WidgetBorder(parcel.readString(), parcel.readFloat());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WidgetBorder[] newArray(int i2) {
            return new WidgetBorder[i2];
        }
    }

    public /* synthetic */ WidgetBorder(String str, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? b.DEFAULT_ASPECT_RATIO : f2);
    }

    public static /* synthetic */ WidgetBorder copy$default(WidgetBorder widgetBorder, String str, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = widgetBorder.color;
        }
        if ((i2 & 2) != 0) {
            f2 = widgetBorder.height;
        }
        return widgetBorder.copy(str, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    @NotNull
    public final WidgetBorder copy(String color, float height) {
        return new WidgetBorder(color, height);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetBorder)) {
            return false;
        }
        WidgetBorder widgetBorder = (WidgetBorder) other;
        return Intrinsics.e(this.color, widgetBorder.color) && Float.compare(this.height, widgetBorder.height) == 0;
    }

    public final String getColor() {
        return this.color;
    }

    public final float getHeight() {
        return this.height;
    }

    public int hashCode() {
        String str = this.color;
        return Float.hashCode(this.height) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "WidgetBorder(color=" + this.color + ", height=" + this.height + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.color);
        dest.writeFloat(this.height);
    }

    public WidgetBorder(String str, float f2) {
        this.color = str;
        this.height = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WidgetBorder() {
        this(null, b.DEFAULT_ASPECT_RATIO, 3, 0 == true ? 1 : 0);
    }
}
