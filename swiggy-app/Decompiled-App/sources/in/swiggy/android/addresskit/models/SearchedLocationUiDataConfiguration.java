package in.swiggy.android.addresskit.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0013R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/addresskit/models/SearchedLocationUiDataConfiguration;", "Landroid/os/Parcelable;", "placeSearchTitle", "", "placeSearchSubTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPlaceSearchTitle", "()Ljava/lang/String;", "setPlaceSearchTitle", "(Ljava/lang/String;)V", "getPlaceSearchSubTitle", "setPlaceSearchSubTitle", "clear", "", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "address-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SearchedLocationUiDataConfiguration implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SearchedLocationUiDataConfiguration> CREATOR = new Creator();
    private String placeSearchSubTitle;
    private String placeSearchTitle;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<SearchedLocationUiDataConfiguration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SearchedLocationUiDataConfiguration createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SearchedLocationUiDataConfiguration(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SearchedLocationUiDataConfiguration[] newArray(int i2) {
            return new SearchedLocationUiDataConfiguration[i2];
        }
    }

    public /* synthetic */ SearchedLocationUiDataConfiguration(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2);
    }

    public static /* synthetic */ SearchedLocationUiDataConfiguration copy$default(SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = searchedLocationUiDataConfiguration.placeSearchTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = searchedLocationUiDataConfiguration.placeSearchSubTitle;
        }
        return searchedLocationUiDataConfiguration.copy(str, str2);
    }

    public final void clear() {
        this.placeSearchTitle = "";
        this.placeSearchSubTitle = "";
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaceSearchTitle() {
        return this.placeSearchTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlaceSearchSubTitle() {
        return this.placeSearchSubTitle;
    }

    @NotNull
    public final SearchedLocationUiDataConfiguration copy(String placeSearchTitle, String placeSearchSubTitle) {
        return new SearchedLocationUiDataConfiguration(placeSearchTitle, placeSearchSubTitle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchedLocationUiDataConfiguration)) {
            return false;
        }
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = (SearchedLocationUiDataConfiguration) other;
        return Intrinsics.e(this.placeSearchTitle, searchedLocationUiDataConfiguration.placeSearchTitle) && Intrinsics.e(this.placeSearchSubTitle, searchedLocationUiDataConfiguration.placeSearchSubTitle);
    }

    public final String getPlaceSearchSubTitle() {
        return this.placeSearchSubTitle;
    }

    public final String getPlaceSearchTitle() {
        return this.placeSearchTitle;
    }

    public int hashCode() {
        String str = this.placeSearchTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.placeSearchSubTitle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setPlaceSearchSubTitle(String str) {
        this.placeSearchSubTitle = str;
    }

    public final void setPlaceSearchTitle(String str) {
        this.placeSearchTitle = str;
    }

    @NotNull
    public String toString() {
        return l.q("SearchedLocationUiDataConfiguration(placeSearchTitle=", this.placeSearchTitle, ", placeSearchSubTitle=", this.placeSearchSubTitle, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.placeSearchTitle);
        dest.writeString(this.placeSearchSubTitle);
    }

    public SearchedLocationUiDataConfiguration(String str, String str2) {
        this.placeSearchTitle = str;
        this.placeSearchSubTitle = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchedLocationUiDataConfiguration() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
