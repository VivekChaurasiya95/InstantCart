package in.swiggy.android.couponless_offers_kit.data.discount;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.ui.unit.a;
import com.google.android.material.internal.f;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.instamart_base.store.StoreType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/couponless_offers_kit/data/discount/CouponLessCroutonData;", "Landroid/os/Parcelable;", "couponless-offers-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CouponLessCroutonData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CouponLessCroutonData> CREATOR = new f(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f39089a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f39091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f39092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f39093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f39094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CTA f39095h;

    public CouponLessCroutonData(LinkedHashMap linkedHashMap, String str, String str2, String str3, String str4, Integer num, Boolean bool, CTA cta) {
        this.f39089a = linkedHashMap;
        this.b = str;
        this.f39090c = str2;
        this.f39091d = str3;
        this.f39092e = str4;
        this.f39093f = num;
        this.f39094g = bool;
        this.f39095h = cta;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponLessCroutonData)) {
            return false;
        }
        CouponLessCroutonData couponLessCroutonData = (CouponLessCroutonData) obj;
        return Intrinsics.e(this.f39089a, couponLessCroutonData.f39089a) && Intrinsics.e(this.b, couponLessCroutonData.b) && Intrinsics.e(this.f39090c, couponLessCroutonData.f39090c) && Intrinsics.e(this.f39091d, couponLessCroutonData.f39091d) && Intrinsics.e(this.f39092e, couponLessCroutonData.f39092e) && Intrinsics.e(this.f39093f, couponLessCroutonData.f39093f) && Intrinsics.e(this.f39094g, couponLessCroutonData.f39094g) && Intrinsics.e(this.f39095h, couponLessCroutonData.f39095h);
    }

    public final int hashCode() {
        Map map = this.f39089a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f39090c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f39091d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f39092e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f39093f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f39094g;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        CTA cta = this.f39095h;
        return iHashCode7 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CouponLessCroutonData(storeIdMap=");
        sb.append(this.f39089a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", text=");
        a.z(sb, this.f39090c, ", image=", this.f39091d, ", offerId=");
        androidx.activity.a.y(this.f39093f, this.f39092e, ", timeout=", ", movCrossed=", sb);
        sb.append(this.f39094g);
        sb.append(", cta=");
        sb.append(this.f39095h);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Map map = this.f39089a;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry entry : map.entrySet()) {
                parcel.writeString(((StoreType) entry.getKey()).name());
                parcel.writeString((String) entry.getValue());
            }
        }
        parcel.writeString(this.b);
        parcel.writeString(this.f39090c);
        parcel.writeString(this.f39091d);
        parcel.writeString(this.f39092e);
        Integer num = this.f39093f;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        Boolean bool = this.f39094g;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        CTA cta = this.f39095h;
        if (cta == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cta.writeToParcel(parcel, i2);
        }
    }
}
