package in.swiggy.android.addresskit.models;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/addresskit/models/PoiConfiguration;", "Landroid/os/Parcelable;", "poiType", "Lin/swiggy/android/addresskit/models/POIType;", "<init>", "(Lin/swiggy/android/addresskit/models/POIType;)V", "getPoiType", "()Lin/swiggy/android/addresskit/models/POIType;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "address-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PoiConfiguration implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PoiConfiguration> CREATOR = new Creator();
    private final POIType poiType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<PoiConfiguration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PoiConfiguration createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PoiConfiguration(parcel.readInt() == 0 ? null : POIType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PoiConfiguration[] newArray(int i2) {
            return new PoiConfiguration[i2];
        }
    }

    public PoiConfiguration(POIType pOIType) {
        this.poiType = pOIType;
    }

    public static /* synthetic */ PoiConfiguration copy$default(PoiConfiguration poiConfiguration, POIType pOIType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            pOIType = poiConfiguration.poiType;
        }
        return poiConfiguration.copy(pOIType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final POIType getPoiType() {
        return this.poiType;
    }

    @NotNull
    public final PoiConfiguration copy(POIType poiType) {
        return new PoiConfiguration(poiType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PoiConfiguration) && this.poiType == ((PoiConfiguration) other).poiType;
    }

    public final POIType getPoiType() {
        return this.poiType;
    }

    public int hashCode() {
        POIType pOIType = this.poiType;
        if (pOIType == null) {
            return 0;
        }
        return pOIType.hashCode();
    }

    @NotNull
    public String toString() {
        return "PoiConfiguration(poiType=" + this.poiType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        POIType pOIType = this.poiType;
        if (pOIType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(pOIType.name());
        }
    }
}
