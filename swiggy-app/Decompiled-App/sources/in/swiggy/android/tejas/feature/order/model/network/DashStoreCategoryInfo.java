package in.swiggy.android.tejas.feature.order.model.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/DashStoreCategoryInfo;", "Landroid/os/Parcelable;", "", "categoryId", "Ljava/lang/Long;", "a", "()Ljava/lang/Long;", "setCategoryId", "(Ljava/lang/Long;)V", "", "categoryName", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setCategoryName", "(Ljava/lang/String;)V", "", "isCategoryPopular", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setCategoryPopular", "(Ljava/lang/Boolean;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashStoreCategoryInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashStoreCategoryInfo> CREATOR = new a();

    @SerializedName("id")
    private Long categoryId;

    @SerializedName("name")
    private String categoryName;

    @SerializedName("is_category_popular")
    private Boolean isCategoryPopular;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            Boolean boolValueOf = null;
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new DashStoreCategoryInfo(boolValueOf, lValueOf, string);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashStoreCategoryInfo[i2];
        }
    }

    public DashStoreCategoryInfo(Boolean bool, Long l2, String str) {
        this.categoryId = l2;
        this.categoryName = str;
        this.isCategoryPopular = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashStoreCategoryInfo)) {
            return false;
        }
        DashStoreCategoryInfo dashStoreCategoryInfo = (DashStoreCategoryInfo) obj;
        return Intrinsics.e(this.categoryId, dashStoreCategoryInfo.categoryId) && Intrinsics.e(this.categoryName, dashStoreCategoryInfo.categoryName) && Intrinsics.e(this.isCategoryPopular, dashStoreCategoryInfo.isCategoryPopular);
    }

    public final int hashCode() {
        Long l2 = this.categoryId;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        String str = this.categoryName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isCategoryPopular;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        Long l2 = this.categoryId;
        String str = this.categoryName;
        Boolean bool = this.isCategoryPopular;
        StringBuilder sb = new StringBuilder("DashStoreCategoryInfo(categoryId=");
        sb.append(l2);
        sb.append(", categoryName=");
        sb.append(str);
        sb.append(", isCategoryPopular=");
        return com.appsflyer.internal.k.j(sb, bool, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Long l2 = this.categoryId;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
        parcel.writeString(this.categoryName);
        Boolean bool = this.isCategoryPopular;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
    }

    public DashStoreCategoryInfo() {
        this(null, null, null);
    }
}
