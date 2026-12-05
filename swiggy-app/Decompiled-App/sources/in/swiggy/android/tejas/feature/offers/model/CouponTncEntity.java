package in.swiggy.android.tejas.feature.offers.model;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/offers/model/CouponTncEntity;", "Landroid/os/Parcelable;", "", "", "bulletTexts", "Ljava/util/List;", "getBulletTexts", "()Ljava/util/List;", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CouponTncEntity implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CouponTncEntity> CREATOR = new a();
    private final List<String> bulletTexts;
    private final String title;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CouponTncEntity(parcel.readString(), parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CouponTncEntity[i2];
        }
    }

    public CouponTncEntity(String str, ArrayList arrayList) {
        this.bulletTexts = arrayList;
        this.title = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponTncEntity)) {
            return false;
        }
        CouponTncEntity couponTncEntity = (CouponTncEntity) obj;
        return Intrinsics.e(this.bulletTexts, couponTncEntity.bulletTexts) && Intrinsics.e(this.title, couponTncEntity.title);
    }

    public final int hashCode() {
        List<String> list = this.bulletTexts;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.title;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "CouponTncEntity(bulletTexts=" + this.bulletTexts + ", title=" + this.title + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeStringList(this.bulletTexts);
        parcel.writeString(this.title);
    }

    public CouponTncEntity() {
        this(null, null);
    }
}
