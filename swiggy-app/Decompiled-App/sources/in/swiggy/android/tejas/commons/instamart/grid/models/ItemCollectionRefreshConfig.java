package in.swiggy.android.tejas.commons.instamart.grid.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/commons/instamart/grid/models/ItemCollectionRefreshConfig;", "Landroid/os/Parcelable;", "", "lottieUrl", "Ljava/lang/String;", "getLottieUrl", "()Ljava/lang/String;", "endpoint", "a", "placeholderKey", "getPlaceholderKey", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ItemCollectionRefreshConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ItemCollectionRefreshConfig> CREATOR = new a();
    private final String endpoint;
    private final String lottieUrl;
    private final String placeholderKey;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ItemCollectionRefreshConfig(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new ItemCollectionRefreshConfig[i2];
        }
    }

    public ItemCollectionRefreshConfig(String str, String str2, String str3) {
        this.lottieUrl = str;
        this.endpoint = str2;
        this.placeholderKey = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemCollectionRefreshConfig)) {
            return false;
        }
        ItemCollectionRefreshConfig itemCollectionRefreshConfig = (ItemCollectionRefreshConfig) obj;
        return Intrinsics.e(this.lottieUrl, itemCollectionRefreshConfig.lottieUrl) && Intrinsics.e(this.endpoint, itemCollectionRefreshConfig.endpoint) && Intrinsics.e(this.placeholderKey, itemCollectionRefreshConfig.placeholderKey);
    }

    public final int hashCode() {
        String str = this.lottieUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.endpoint;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.placeholderKey;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.lottieUrl;
        String str2 = this.endpoint;
        return l.v(w.w("ItemCollectionRefreshConfig(lottieUrl=", str, ", endpoint=", str2, ", placeholderKey="), this.placeholderKey, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.lottieUrl);
        parcel.writeString(this.endpoint);
        parcel.writeString(this.placeholderKey);
    }

    public ItemCollectionRefreshConfig() {
        this(null, null, null);
    }
}
