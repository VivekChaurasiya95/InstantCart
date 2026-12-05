package in.swiggy.android.commonsui.view.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001cHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000b\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u000e¨\u0006("}, d2 = {"Lin/swiggy/android/commonsui/view/video/GenericEventData;", "Landroid/os/Parcelable;", "screenName", "", "objectName", "objectValue", "objectPosition", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenName", "()Ljava/lang/String;", "getObjectName", "setObjectName", "(Ljava/lang/String;)V", "getObjectValue", "setObjectValue", "getObjectPosition", "setObjectPosition", "getSource", "setSource", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenericEventData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GenericEventData> CREATOR = new Creator();
    private String objectName;
    private String objectPosition;
    private String objectValue;

    @NotNull
    private final String screenName;
    private String source;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<GenericEventData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GenericEventData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GenericEventData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GenericEventData[] newArray(int i2) {
            return new GenericEventData[i2];
        }
    }

    public /* synthetic */ GenericEventData(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ GenericEventData copy$default(GenericEventData genericEventData, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = genericEventData.screenName;
        }
        if ((i2 & 2) != 0) {
            str2 = genericEventData.objectName;
        }
        if ((i2 & 4) != 0) {
            str3 = genericEventData.objectValue;
        }
        if ((i2 & 8) != 0) {
            str4 = genericEventData.objectPosition;
        }
        if ((i2 & 16) != 0) {
            str5 = genericEventData.source;
        }
        String str6 = str5;
        String str7 = str3;
        return genericEventData.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getObjectName() {
        return this.objectName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getObjectValue() {
        return this.objectValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getObjectPosition() {
        return this.objectPosition;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final GenericEventData copy(@NotNull String screenName, String objectName, String objectValue, String objectPosition, String source) {
        screenName.getClass();
        return new GenericEventData(screenName, objectName, objectValue, objectPosition, source);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenericEventData)) {
            return false;
        }
        GenericEventData genericEventData = (GenericEventData) other;
        return Intrinsics.e(this.screenName, genericEventData.screenName) && Intrinsics.e(this.objectName, genericEventData.objectName) && Intrinsics.e(this.objectValue, genericEventData.objectValue) && Intrinsics.e(this.objectPosition, genericEventData.objectPosition) && Intrinsics.e(this.source, genericEventData.source);
    }

    public final String getObjectName() {
        return this.objectName;
    }

    public final String getObjectPosition() {
        return this.objectPosition;
    }

    public final String getObjectValue() {
        return this.objectValue;
    }

    @NotNull
    public final String getScreenName() {
        return this.screenName;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        int iHashCode = this.screenName.hashCode() * 31;
        String str = this.objectName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.objectValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.objectPosition;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.source;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setObjectName(String str) {
        this.objectName = str;
    }

    public final void setObjectPosition(String str) {
        this.objectPosition = str;
    }

    public final void setObjectValue(String str) {
        this.objectValue = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    @NotNull
    public String toString() {
        String str = this.screenName;
        String str2 = this.objectName;
        String str3 = this.objectValue;
        String str4 = this.objectPosition;
        String str5 = this.source;
        StringBuilder sbW = w.w("GenericEventData(screenName=", str, ", objectName=", str2, ", objectValue=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", objectPosition=", str4, ", source=");
        return l.v(sbW, str5, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.screenName);
        dest.writeString(this.objectName);
        dest.writeString(this.objectValue);
        dest.writeString(this.objectPosition);
        dest.writeString(this.source);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GenericEventData(@NotNull String str, String str2) {
        this(str, str2, null, null, null, 28, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GenericEventData(@NotNull String str, String str2, String str3) {
        this(str, str2, str3, null, null, 24, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GenericEventData(@NotNull String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, null, 16, null);
        str.getClass();
    }

    public GenericEventData(@NotNull String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        this.screenName = str;
        this.objectName = str2;
        this.objectValue = str3;
        this.objectPosition = str4;
        this.source = str5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GenericEventData(@NotNull String str) {
        this(str, null, null, null, null, 30, null);
        str.getClass();
    }
}
