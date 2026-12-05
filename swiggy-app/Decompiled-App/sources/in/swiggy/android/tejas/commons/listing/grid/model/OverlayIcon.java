package in.swiggy.android.tejas.commons.listing.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.commons.events.grid.model.BorderStyleV2;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIcon;", "Landroid/os/Parcelable;", "imageId", "", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "position", "Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIconPosition;", "iconStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIconStyle;", "borderStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/BorderStyleV2;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIconPosition;Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIconStyle;Lin/swiggy/android/tejas/commons/events/grid/model/BorderStyleV2;)V", "getImageId", "()Ljava/lang/String;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getPosition", "()Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIconPosition;", "getIconStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIconStyle;", "getBorderStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/BorderStyleV2;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OverlayIcon implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OverlayIcon> CREATOR = new Creator();
    private final BorderStyleV2 borderStyle;
    private final CTA cta;
    private final OverlayIconStyle iconStyle;
    private final String imageId;
    private final OverlayIconPosition position;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<OverlayIcon> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OverlayIcon createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OverlayIcon(parcel.readString(), parcel.readInt() == 0 ? null : CTA.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OverlayIconPosition.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : OverlayIconStyle.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? BorderStyleV2.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OverlayIcon[] newArray(int i2) {
            return new OverlayIcon[i2];
        }
    }

    public /* synthetic */ OverlayIcon(String str, CTA cta, OverlayIconPosition overlayIconPosition, OverlayIconStyle overlayIconStyle, BorderStyleV2 borderStyleV2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? OverlayIconPosition.POSITION_INVALID : overlayIconPosition, (i2 & 8) != 0 ? null : overlayIconStyle, (i2 & 16) != 0 ? null : borderStyleV2);
    }

    public static /* synthetic */ OverlayIcon copy$default(OverlayIcon overlayIcon, String str, CTA cta, OverlayIconPosition overlayIconPosition, OverlayIconStyle overlayIconStyle, BorderStyleV2 borderStyleV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = overlayIcon.imageId;
        }
        if ((i2 & 2) != 0) {
            cta = overlayIcon.cta;
        }
        if ((i2 & 4) != 0) {
            overlayIconPosition = overlayIcon.position;
        }
        if ((i2 & 8) != 0) {
            overlayIconStyle = overlayIcon.iconStyle;
        }
        if ((i2 & 16) != 0) {
            borderStyleV2 = overlayIcon.borderStyle;
        }
        BorderStyleV2 borderStyleV3 = borderStyleV2;
        OverlayIconPosition overlayIconPosition2 = overlayIconPosition;
        return overlayIcon.copy(str, cta, overlayIconPosition2, overlayIconStyle, borderStyleV3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OverlayIconPosition getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OverlayIconStyle getIconStyle() {
        return this.iconStyle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BorderStyleV2 getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    public final OverlayIcon copy(String imageId, CTA cta, OverlayIconPosition position, OverlayIconStyle iconStyle, BorderStyleV2 borderStyle) {
        return new OverlayIcon(imageId, cta, position, iconStyle, borderStyle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlayIcon)) {
            return false;
        }
        OverlayIcon overlayIcon = (OverlayIcon) other;
        return Intrinsics.e(this.imageId, overlayIcon.imageId) && Intrinsics.e(this.cta, overlayIcon.cta) && this.position == overlayIcon.position && Intrinsics.e(this.iconStyle, overlayIcon.iconStyle) && Intrinsics.e(this.borderStyle, overlayIcon.borderStyle);
    }

    public final BorderStyleV2 getBorderStyle() {
        return this.borderStyle;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final OverlayIconStyle getIconStyle() {
        return this.iconStyle;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final OverlayIconPosition getPosition() {
        return this.position;
    }

    public int hashCode() {
        String str = this.imageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CTA cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        OverlayIconPosition overlayIconPosition = this.position;
        int iHashCode3 = (iHashCode2 + (overlayIconPosition == null ? 0 : overlayIconPosition.hashCode())) * 31;
        OverlayIconStyle overlayIconStyle = this.iconStyle;
        int iHashCode4 = (iHashCode3 + (overlayIconStyle == null ? 0 : overlayIconStyle.hashCode())) * 31;
        BorderStyleV2 borderStyleV2 = this.borderStyle;
        return iHashCode4 + (borderStyleV2 != null ? borderStyleV2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OverlayIcon(imageId=" + this.imageId + ", cta=" + this.cta + ", position=" + this.position + ", iconStyle=" + this.iconStyle + ", borderStyle=" + this.borderStyle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.imageId);
        CTA cta = this.cta;
        if (cta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cta.writeToParcel(dest, flags);
        }
        OverlayIconPosition overlayIconPosition = this.position;
        if (overlayIconPosition == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(overlayIconPosition.name());
        }
        OverlayIconStyle overlayIconStyle = this.iconStyle;
        if (overlayIconStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            overlayIconStyle.writeToParcel(dest, flags);
        }
        BorderStyleV2 borderStyleV2 = this.borderStyle;
        if (borderStyleV2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            borderStyleV2.writeToParcel(dest, flags);
        }
    }

    public OverlayIcon(String str, CTA cta, OverlayIconPosition overlayIconPosition, OverlayIconStyle overlayIconStyle, BorderStyleV2 borderStyleV2) {
        this.imageId = str;
        this.cta = cta;
        this.position = overlayIconPosition;
        this.iconStyle = overlayIconStyle;
        this.borderStyle = borderStyleV2;
    }

    public OverlayIcon() {
        this(null, null, null, null, null, 31, null);
    }
}
