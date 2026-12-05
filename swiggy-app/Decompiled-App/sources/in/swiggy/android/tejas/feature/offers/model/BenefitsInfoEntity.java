package in.swiggy.android.tejas.feature.offers.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/offers/model/BenefitsInfoEntity;", "Landroid/os/Parcelable;", "", "header", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/feature/offers/model/CouponBenefitsEntity;", "benefitsList", "Ljava/util/List;", "getBenefitsList", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BenefitsInfoEntity implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BenefitsInfoEntity> CREATOR = new a();

    @NotNull
    private final List<CouponBenefitsEntity> benefitsList;

    @NotNull
    private final String header;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (iA != i2) {
                iA = h.a(CouponBenefitsEntity.CREATOR, parcel, arrayList, iA, 1);
            }
            return new BenefitsInfoEntity(string, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new BenefitsInfoEntity[i2];
        }
    }

    public BenefitsInfoEntity(String str, ArrayList arrayList) {
        str.getClass();
        this.header = str;
        this.benefitsList = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BenefitsInfoEntity)) {
            return false;
        }
        BenefitsInfoEntity benefitsInfoEntity = (BenefitsInfoEntity) obj;
        return Intrinsics.e(this.header, benefitsInfoEntity.header) && Intrinsics.e(this.benefitsList, benefitsInfoEntity.benefitsList);
    }

    public final int hashCode() {
        return this.benefitsList.hashCode() + (this.header.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("BenefitsInfoEntity(header=", this.header, ", benefitsList=", this.benefitsList, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.header);
        Iterator itR = x0.r(this.benefitsList, parcel);
        while (itR.hasNext()) {
            ((CouponBenefitsEntity) itR.next()).writeToParcel(parcel, i2);
        }
    }
}
