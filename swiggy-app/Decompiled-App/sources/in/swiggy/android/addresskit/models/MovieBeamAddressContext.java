package in.swiggy.android.addresskit.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/addresskit/models/MovieBeamAddressContext;", "Landroid/os/Parcelable;", "hotelId", "", "roomNo", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHotelId", "()Ljava/lang/String;", "getRoomNo", "getType", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "address-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MovieBeamAddressContext implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MovieBeamAddressContext> CREATOR = new Creator();

    @NotNull
    private final String hotelId;
    private final String roomNo;

    @NotNull
    private final String type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<MovieBeamAddressContext> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MovieBeamAddressContext createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MovieBeamAddressContext(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MovieBeamAddressContext[] newArray(int i2) {
            return new MovieBeamAddressContext[i2];
        }
    }

    public MovieBeamAddressContext(@NotNull String str, String str2, @NotNull String str3) {
        str.getClass();
        str3.getClass();
        this.hotelId = str;
        this.roomNo = str2;
        this.type = str3;
    }

    public static /* synthetic */ MovieBeamAddressContext copy$default(MovieBeamAddressContext movieBeamAddressContext, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = movieBeamAddressContext.hotelId;
        }
        if ((i2 & 2) != 0) {
            str2 = movieBeamAddressContext.roomNo;
        }
        if ((i2 & 4) != 0) {
            str3 = movieBeamAddressContext.type;
        }
        return movieBeamAddressContext.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRoomNo() {
        return this.roomNo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final MovieBeamAddressContext copy(@NotNull String hotelId, String roomNo, @NotNull String type) {
        hotelId.getClass();
        type.getClass();
        return new MovieBeamAddressContext(hotelId, roomNo, type);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MovieBeamAddressContext)) {
            return false;
        }
        MovieBeamAddressContext movieBeamAddressContext = (MovieBeamAddressContext) other;
        return Intrinsics.e(this.hotelId, movieBeamAddressContext.hotelId) && Intrinsics.e(this.roomNo, movieBeamAddressContext.roomNo) && Intrinsics.e(this.type, movieBeamAddressContext.type);
    }

    @NotNull
    public final String getHotelId() {
        return this.hotelId;
    }

    public final String getRoomNo() {
        return this.roomNo;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.hotelId.hashCode() * 31;
        String str = this.roomNo;
        return this.type.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.hotelId;
        String str2 = this.roomNo;
        return l.v(w.w("MovieBeamAddressContext(hotelId=", str, ", roomNo=", str2, ", type="), this.type, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.hotelId);
        dest.writeString(this.roomNo);
        dest.writeString(this.type);
    }
}
