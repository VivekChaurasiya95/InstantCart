package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/AdditionalDetail;", "Landroid/os/Parcelable;", "", "packageValue", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setPackageValue", "(Ljava/lang/String;)V", "packageDetails", "b", "setPackageDetails", "", "Lin/swiggy/android/tejas/feature/timeline/model/Image;", "images", "Ljava/util/List;", "a", "()Ljava/util/List;", "setImages", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AdditionalDetail implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AdditionalDetail> CREATOR = new a();

    @SerializedName("images")
    private List<Image> images;

    @SerializedName("package_details")
    private String packageDetails;

    @SerializedName("package_value_text")
    private String packageValue;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(Image.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new AdditionalDetail(string, string2, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new AdditionalDetail[i2];
        }
    }

    public AdditionalDetail(String str, String str2, ArrayList arrayList) {
        this.packageValue = str;
        this.packageDetails = str2;
        this.images = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getImages() {
        return this.images;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPackageDetails() {
        return this.packageDetails;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPackageValue() {
        return this.packageValue;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdditionalDetail)) {
            return false;
        }
        AdditionalDetail additionalDetail = (AdditionalDetail) obj;
        return Intrinsics.e(this.packageValue, additionalDetail.packageValue) && Intrinsics.e(this.packageDetails, additionalDetail.packageDetails) && Intrinsics.e(this.images, additionalDetail.images);
    }

    public final int hashCode() {
        String str = this.packageValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.packageDetails;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Image> list = this.images;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.packageValue;
        String str2 = this.packageDetails;
        return a1.m(w.w("AdditionalDetail(packageValue=", str, ", packageDetails=", str2, ", images="), this.images, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.packageValue);
        parcel.writeString(this.packageDetails);
        List<Image> list = this.images;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        Iterator itN = j4.n(parcel, 1, list);
        while (itN.hasNext()) {
            ((Image) itN.next()).writeToParcel(parcel, i2);
        }
    }

    public AdditionalDetail() {
        this(null, null, null);
    }
}
