package in.swiggy.android.tejas.commons.feature.menu.pockethero;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0005\u001a\u0004\b\u0014\u0010\u0007R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0005\u001a\u0004\b\u0016\u0010\u0007R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0005\u001a\u0004\b\u0018\u0010\u0007R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0005\u001a\u0004\b\u001a\u0010\u0007R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/pockethero/PocketHeroMenuHeaderPopUp;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "bannerImageId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/commons/feature/menu/pockethero/PocketHeroMenuText;", "offers", "Ljava/util/List;", "i", "()Ljava/util/List;", "", "autoShow", "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "bottomText", "c", "ctaText", "e", "entityId", "f", "entityType", "g", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "frequencyCapping", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "h", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PocketHeroMenuHeaderPopUp implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<PocketHeroMenuHeaderPopUp> CREATOR = new a();

    @SerializedName("auto_show")
    private final Boolean autoShow;

    @SerializedName("banner_image_id")
    private final String bannerImageId;

    @SerializedName("bottom_text")
    private final String bottomText;

    @SerializedName("cta_text")
    private final String ctaText;

    @SerializedName("entity_id")
    private final String entityId;

    @SerializedName("entity_type")
    private final String entityType;

    @SerializedName("frequency_capping")
    private final FrequencyCapping frequencyCapping;

    @SerializedName("offers")
    private final List<PocketHeroMenuText> offers;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            return new PocketHeroMenuHeaderPopUp(string, arrayList, parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? FrequencyCapping.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PocketHeroMenuHeaderPopUp[i2];
        }
    }

    public PocketHeroMenuHeaderPopUp(String str, ArrayList arrayList, Boolean bool, String str2, String str3, String str4, String str5, FrequencyCapping frequencyCapping) {
        this.bannerImageId = str;
        this.offers = arrayList;
        this.autoShow = bool;
        this.bottomText = str2;
        this.ctaText = str3;
        this.entityId = str4;
        this.entityType = str5;
        this.frequencyCapping = frequencyCapping;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getAutoShow() {
        return this.autoShow;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBannerImageId() {
        return this.bannerImageId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBottomText() {
        return this.bottomText;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PocketHeroMenuHeaderPopUp)) {
            return false;
        }
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = (PocketHeroMenuHeaderPopUp) obj;
        return Intrinsics.e(this.bannerImageId, pocketHeroMenuHeaderPopUp.bannerImageId) && Intrinsics.e(this.offers, pocketHeroMenuHeaderPopUp.offers) && Intrinsics.e(this.autoShow, pocketHeroMenuHeaderPopUp.autoShow) && Intrinsics.e(this.bottomText, pocketHeroMenuHeaderPopUp.bottomText) && Intrinsics.e(this.ctaText, pocketHeroMenuHeaderPopUp.ctaText) && Intrinsics.e(this.entityId, pocketHeroMenuHeaderPopUp.entityId) && Intrinsics.e(this.entityType, pocketHeroMenuHeaderPopUp.entityType) && Intrinsics.e(this.frequencyCapping, pocketHeroMenuHeaderPopUp.frequencyCapping);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    public final int hashCode() {
        String str = this.bannerImageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PocketHeroMenuText> list = this.offers;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.autoShow;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.bottomText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.entityId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.entityType;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        return iHashCode7 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final List getOffers() {
        return this.offers;
    }

    public final String toString() {
        String str = this.bannerImageId;
        List<PocketHeroMenuText> list = this.offers;
        Boolean bool = this.autoShow;
        String str2 = this.bottomText;
        String str3 = this.ctaText;
        String str4 = this.entityId;
        String str5 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        StringBuilder sbQ = a1.q("PocketHeroMenuHeaderPopUp(bannerImageId=", str, ", offers=", list, ", autoShow=");
        k.A(sbQ, bool, ", bottomText=", str2, ", ctaText=");
        androidx.compose.ui.unit.a.z(sbQ, str3, ", entityId=", str4, ", entityType=");
        sbQ.append(str5);
        sbQ.append(", frequencyCapping=");
        sbQ.append(frequencyCapping);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.bannerImageId);
        List<PocketHeroMenuText> list = this.offers;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                parcel.writeSerializable((Serializable) itN.next());
            }
        }
        Boolean bool = this.autoShow;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        parcel.writeString(this.bottomText);
        parcel.writeString(this.ctaText);
        parcel.writeString(this.entityId);
        parcel.writeString(this.entityType);
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        if (frequencyCapping == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            frequencyCapping.writeToParcel(parcel, i2);
        }
    }
}
