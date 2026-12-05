package in.swiggy.android.tejas.feature.offers.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/feature/offers/model/CouponSectionEntity;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/offers/model/CouponSectionType;", "type", "Lin/swiggy/android/tejas/feature/offers/model/CouponSectionType;", "getType", "()Lin/swiggy/android/tejas/feature/offers/model/CouponSectionType;", "", "newSectionIndicator", "Ljava/lang/Boolean;", "getNewSectionIndicator", "()Ljava/lang/Boolean;", "Lin/swiggy/android/tejas/feature/offers/model/CouponSectionTitleFlashMessage;", "couponSectionTitleFlashMessage", "Lin/swiggy/android/tejas/feature/offers/model/CouponSectionTitleFlashMessage;", "getCouponSectionTitleFlashMessage", "()Lin/swiggy/android/tejas/feature/offers/model/CouponSectionTitleFlashMessage;", "", "Lin/swiggy/android/tejas/feature/offers/model/CouponEntity;", "coupons", "Ljava/util/List;", "getCoupons", "()Ljava/util/List;", "setCoupons", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CouponSectionEntity implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CouponSectionEntity> CREATOR = new a();
    private final CouponSectionTitleFlashMessage couponSectionTitleFlashMessage;
    private List<CouponEntity> coupons;
    private final Boolean newSectionIndicator;

    @NotNull
    private final String title;

    @NotNull
    private final CouponSectionType type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            String string = parcel.readString();
            CouponSectionType couponSectionTypeValueOf = CouponSectionType.valueOf(parcel.readString());
            int iA = 0;
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            CouponSectionTitleFlashMessage couponSectionTitleFlashMessageCreateFromParcel = parcel.readInt() == 0 ? null : CouponSectionTitleFlashMessage.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                while (iA != i2) {
                    iA = h.a(CouponEntity.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new CouponSectionEntity(string, couponSectionTypeValueOf, boolValueOf, couponSectionTitleFlashMessageCreateFromParcel, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CouponSectionEntity[i2];
        }
    }

    public CouponSectionEntity(String str, CouponSectionType couponSectionType, Boolean bool, CouponSectionTitleFlashMessage couponSectionTitleFlashMessage, ArrayList arrayList) {
        str.getClass();
        couponSectionType.getClass();
        this.title = str;
        this.type = couponSectionType;
        this.newSectionIndicator = bool;
        this.couponSectionTitleFlashMessage = couponSectionTitleFlashMessage;
        this.coupons = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponSectionEntity)) {
            return false;
        }
        CouponSectionEntity couponSectionEntity = (CouponSectionEntity) obj;
        return Intrinsics.e(this.title, couponSectionEntity.title) && this.type == couponSectionEntity.type && Intrinsics.e(this.newSectionIndicator, couponSectionEntity.newSectionIndicator) && Intrinsics.e(this.couponSectionTitleFlashMessage, couponSectionEntity.couponSectionTitleFlashMessage) && Intrinsics.e(this.coupons, couponSectionEntity.coupons);
    }

    public final int hashCode() {
        int iHashCode = (this.type.hashCode() + (this.title.hashCode() * 31)) * 31;
        Boolean bool = this.newSectionIndicator;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessage = this.couponSectionTitleFlashMessage;
        int iHashCode3 = (iHashCode2 + (couponSectionTitleFlashMessage == null ? 0 : couponSectionTitleFlashMessage.hashCode())) * 31;
        List<CouponEntity> list = this.coupons;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        CouponSectionType couponSectionType = this.type;
        Boolean bool = this.newSectionIndicator;
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessage = this.couponSectionTitleFlashMessage;
        List<CouponEntity> list = this.coupons;
        StringBuilder sb = new StringBuilder("CouponSectionEntity(title=");
        sb.append(str);
        sb.append(", type=");
        sb.append(couponSectionType);
        sb.append(", newSectionIndicator=");
        sb.append(bool);
        sb.append(", couponSectionTitleFlashMessage=");
        sb.append(couponSectionTitleFlashMessage);
        sb.append(", coupons=");
        return a1.m(sb, list, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.title);
        parcel.writeString(this.type.name());
        Boolean bool = this.newSectionIndicator;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessage = this.couponSectionTitleFlashMessage;
        if (couponSectionTitleFlashMessage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            couponSectionTitleFlashMessage.writeToParcel(parcel, i2);
        }
        List<CouponEntity> list = this.coupons;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        Iterator itN = j4.n(parcel, 1, list);
        while (itN.hasNext()) {
            ((CouponEntity) itN.next()).writeToParcel(parcel, i2);
        }
    }
}
