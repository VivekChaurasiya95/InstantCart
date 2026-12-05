package in.swiggy.android.addresskit.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0011HÆ\u0003J\u0095\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0006\u00103\u001a\u00020\u0011J\u0013\u00104\u001a\u00020\u00032\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\u0011HÖ\u0001J\t\u00108\u001a\u000209HÖ\u0001J\u0016\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006?"}, d2 = {"Lin/swiggy/android/addresskit/models/AddressFormConfiguration;", "Landroid/os/Parcelable;", "enableAddressLine1", "", "enableAddressLine2", "enableDirectionsToReach", "enableVoiceDirections", "focusDirectionsToReach", "enableContactName", "enableContactMobile", "annotationsEditable", "annotationHomeEditable", "annotationWorkEditable", "annotationOtherEditable", "annotationFriendsAndFamilyEditable", "showChangeButton", "editTextColor", "", "<init>", "(ZZZZZZZZZZZZZI)V", "getEnableAddressLine1", "()Z", "getEnableAddressLine2", "getEnableDirectionsToReach", "getEnableVoiceDirections", "getFocusDirectionsToReach", "getEnableContactName", "getEnableContactMobile", "getAnnotationsEditable", "getAnnotationHomeEditable", "getAnnotationWorkEditable", "getAnnotationOtherEditable", "getAnnotationFriendsAndFamilyEditable", "getShowChangeButton", "getEditTextColor", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "address-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AddressFormConfiguration implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AddressFormConfiguration> CREATOR = new Creator();
    private final boolean annotationFriendsAndFamilyEditable;
    private final boolean annotationHomeEditable;
    private final boolean annotationOtherEditable;
    private final boolean annotationWorkEditable;
    private final boolean annotationsEditable;
    private final int editTextColor;
    private final boolean enableAddressLine1;
    private final boolean enableAddressLine2;
    private final boolean enableContactMobile;
    private final boolean enableContactName;
    private final boolean enableDirectionsToReach;
    private final boolean enableVoiceDirections;
    private final boolean focusDirectionsToReach;
    private final boolean showChangeButton;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<AddressFormConfiguration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AddressFormConfiguration createFromParcel(Parcel parcel) {
            parcel.getClass();
            boolean z = false;
            boolean z2 = true;
            boolean z3 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            if (parcel.readInt() != 0) {
                z = z2;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            if (parcel.readInt() != 0) {
                z = z2;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            if (parcel.readInt() != 0) {
                z = z2;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            if (parcel.readInt() != 0) {
                z = z2;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            if (parcel.readInt() != 0) {
                z = true;
            }
            return new AddressFormConfiguration(z3, z, z2, z, z2, z, z2, z, z2, z, z2, z, parcel.readInt() != 0, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AddressFormConfiguration[] newArray(int i2) {
            return new AddressFormConfiguration[i2];
        }
    }

    public /* synthetic */ AddressFormConfiguration(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? true : z, (i3 & 2) != 0 ? true : z2, (i3 & 4) != 0 ? true : z3, (i3 & 8) != 0 ? true : z4, (i3 & 16) != 0 ? false : z5, (i3 & 32) != 0 ? true : z6, (i3 & 64) != 0 ? true : z7, (i3 & 128) != 0 ? true : z8, (i3 & 256) != 0 ? true : z9, (i3 & 512) != 0 ? true : z10, (i3 & 1024) != 0 ? true : z11, (i3 & Barcode.FORMAT_PDF417) != 0 ? true : z12, (i3 & 4096) == 0 ? z13 : true, (i3 & 8192) != 0 ? in.swiggy.android.addresskit.b.add_address_color : i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnableAddressLine1() {
        return this.enableAddressLine1;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getAnnotationWorkEditable() {
        return this.annotationWorkEditable;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getAnnotationOtherEditable() {
        return this.annotationOtherEditable;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getAnnotationFriendsAndFamilyEditable() {
        return this.annotationFriendsAndFamilyEditable;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getShowChangeButton() {
        return this.showChangeButton;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getEditTextColor() {
        return this.editTextColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnableAddressLine2() {
        return this.enableAddressLine2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnableDirectionsToReach() {
        return this.enableDirectionsToReach;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnableVoiceDirections() {
        return this.enableVoiceDirections;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getFocusDirectionsToReach() {
        return this.focusDirectionsToReach;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnableContactName() {
        return this.enableContactName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getEnableContactMobile() {
        return this.enableContactMobile;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAnnotationsEditable() {
        return this.annotationsEditable;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getAnnotationHomeEditable() {
        return this.annotationHomeEditable;
    }

    @NotNull
    public final AddressFormConfiguration copy(boolean enableAddressLine1, boolean enableAddressLine2, boolean enableDirectionsToReach, boolean enableVoiceDirections, boolean focusDirectionsToReach, boolean enableContactName, boolean enableContactMobile, boolean annotationsEditable, boolean annotationHomeEditable, boolean annotationWorkEditable, boolean annotationOtherEditable, boolean annotationFriendsAndFamilyEditable, boolean showChangeButton, int editTextColor) {
        return new AddressFormConfiguration(enableAddressLine1, enableAddressLine2, enableDirectionsToReach, enableVoiceDirections, focusDirectionsToReach, enableContactName, enableContactMobile, annotationsEditable, annotationHomeEditable, annotationWorkEditable, annotationOtherEditable, annotationFriendsAndFamilyEditable, showChangeButton, editTextColor);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressFormConfiguration)) {
            return false;
        }
        AddressFormConfiguration addressFormConfiguration = (AddressFormConfiguration) other;
        return this.enableAddressLine1 == addressFormConfiguration.enableAddressLine1 && this.enableAddressLine2 == addressFormConfiguration.enableAddressLine2 && this.enableDirectionsToReach == addressFormConfiguration.enableDirectionsToReach && this.enableVoiceDirections == addressFormConfiguration.enableVoiceDirections && this.focusDirectionsToReach == addressFormConfiguration.focusDirectionsToReach && this.enableContactName == addressFormConfiguration.enableContactName && this.enableContactMobile == addressFormConfiguration.enableContactMobile && this.annotationsEditable == addressFormConfiguration.annotationsEditable && this.annotationHomeEditable == addressFormConfiguration.annotationHomeEditable && this.annotationWorkEditable == addressFormConfiguration.annotationWorkEditable && this.annotationOtherEditable == addressFormConfiguration.annotationOtherEditable && this.annotationFriendsAndFamilyEditable == addressFormConfiguration.annotationFriendsAndFamilyEditable && this.showChangeButton == addressFormConfiguration.showChangeButton && this.editTextColor == addressFormConfiguration.editTextColor;
    }

    public final boolean getAnnotationFriendsAndFamilyEditable() {
        return this.annotationFriendsAndFamilyEditable;
    }

    public final boolean getAnnotationHomeEditable() {
        return this.annotationHomeEditable;
    }

    public final boolean getAnnotationOtherEditable() {
        return this.annotationOtherEditable;
    }

    public final boolean getAnnotationWorkEditable() {
        return this.annotationWorkEditable;
    }

    public final boolean getAnnotationsEditable() {
        return this.annotationsEditable;
    }

    public final int getEditTextColor() {
        return this.editTextColor;
    }

    public final boolean getEnableAddressLine1() {
        return this.enableAddressLine1;
    }

    public final boolean getEnableAddressLine2() {
        return this.enableAddressLine2;
    }

    public final boolean getEnableContactMobile() {
        return this.enableContactMobile;
    }

    public final boolean getEnableContactName() {
        return this.enableContactName;
    }

    public final boolean getEnableDirectionsToReach() {
        return this.enableDirectionsToReach;
    }

    public final boolean getEnableVoiceDirections() {
        return this.enableVoiceDirections;
    }

    public final boolean getFocusDirectionsToReach() {
        return this.focusDirectionsToReach;
    }

    public final boolean getShowChangeButton() {
        return this.showChangeButton;
    }

    public int hashCode() {
        return Integer.hashCode(this.editTextColor) + w.c(w.c(w.c(w.c(w.c(w.c(w.c(w.c(w.c(w.c(w.c(w.c(Boolean.hashCode(this.enableAddressLine1) * 31, 31, this.enableAddressLine2), 31, this.enableDirectionsToReach), 31, this.enableVoiceDirections), 31, this.focusDirectionsToReach), 31, this.enableContactName), 31, this.enableContactMobile), 31, this.annotationsEditable), 31, this.annotationHomeEditable), 31, this.annotationWorkEditable), 31, this.annotationOtherEditable), 31, this.annotationFriendsAndFamilyEditable), 31, this.showChangeButton);
    }

    @NotNull
    public String toString() {
        boolean z = this.enableAddressLine1;
        boolean z2 = this.enableAddressLine2;
        boolean z3 = this.enableDirectionsToReach;
        boolean z4 = this.enableVoiceDirections;
        boolean z5 = this.focusDirectionsToReach;
        boolean z6 = this.enableContactName;
        boolean z7 = this.enableContactMobile;
        boolean z8 = this.annotationsEditable;
        boolean z9 = this.annotationHomeEditable;
        boolean z10 = this.annotationWorkEditable;
        boolean z11 = this.annotationOtherEditable;
        boolean z12 = this.annotationFriendsAndFamilyEditable;
        boolean z13 = this.showChangeButton;
        int i2 = this.editTextColor;
        StringBuilder sbQ = x0.q("AddressFormConfiguration(enableAddressLine1=", ", enableAddressLine2=", ", enableDirectionsToReach=", z, z2);
        com.airbnb.lottie.compose.a.A(sbQ, z3, ", enableVoiceDirections=", z4, ", focusDirectionsToReach=");
        com.airbnb.lottie.compose.a.A(sbQ, z5, ", enableContactName=", z6, ", enableContactMobile=");
        com.airbnb.lottie.compose.a.A(sbQ, z7, ", annotationsEditable=", z8, ", annotationHomeEditable=");
        com.airbnb.lottie.compose.a.A(sbQ, z9, ", annotationWorkEditable=", z10, ", annotationOtherEditable=");
        com.airbnb.lottie.compose.a.A(sbQ, z11, ", annotationFriendsAndFamilyEditable=", z12, ", showChangeButton=");
        sbQ.append(z13);
        sbQ.append(", editTextColor=");
        sbQ.append(i2);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.enableAddressLine1 ? 1 : 0);
        dest.writeInt(this.enableAddressLine2 ? 1 : 0);
        dest.writeInt(this.enableDirectionsToReach ? 1 : 0);
        dest.writeInt(this.enableVoiceDirections ? 1 : 0);
        dest.writeInt(this.focusDirectionsToReach ? 1 : 0);
        dest.writeInt(this.enableContactName ? 1 : 0);
        dest.writeInt(this.enableContactMobile ? 1 : 0);
        dest.writeInt(this.annotationsEditable ? 1 : 0);
        dest.writeInt(this.annotationHomeEditable ? 1 : 0);
        dest.writeInt(this.annotationWorkEditable ? 1 : 0);
        dest.writeInt(this.annotationOtherEditable ? 1 : 0);
        dest.writeInt(this.annotationFriendsAndFamilyEditable ? 1 : 0);
        dest.writeInt(this.showChangeButton ? 1 : 0);
        dest.writeInt(this.editTextColor);
    }

    public AddressFormConfiguration(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, int i2) {
        this.enableAddressLine1 = z;
        this.enableAddressLine2 = z2;
        this.enableDirectionsToReach = z3;
        this.enableVoiceDirections = z4;
        this.focusDirectionsToReach = z5;
        this.enableContactName = z6;
        this.enableContactMobile = z7;
        this.annotationsEditable = z8;
        this.annotationHomeEditable = z9;
        this.annotationWorkEditable = z10;
        this.annotationOtherEditable = z11;
        this.annotationFriendsAndFamilyEditable = z12;
        this.showChangeButton = z13;
        this.editTextColor = i2;
    }

    public AddressFormConfiguration() {
        this(false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 16383, null);
    }
}
