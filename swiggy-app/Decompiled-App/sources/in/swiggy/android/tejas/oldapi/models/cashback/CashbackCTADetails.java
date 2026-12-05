package in.swiggy.android.tejas.oldapi.models.cashback;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cashback/CashbackCTADetails;", "Landroid/os/Parcelable;", "", "Lin/swiggy/android/tejas/oldapi/models/cashback/CashbackCTA;", "ctaList", "Ljava/util/List;", "a", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CashbackCTADetails implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CashbackCTADetails> CREATOR = new a();

    @SerializedName("cta_list")
    @NotNull
    private final List<CashbackCTA> ctaList;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (iA != i2) {
                iA = h.a(CashbackCTA.CREATOR, parcel, arrayList, iA, 1);
            }
            return new CashbackCTADetails(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CashbackCTADetails[i2];
        }
    }

    public CashbackCTADetails(List list) {
        list.getClass();
        this.ctaList = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getCtaList() {
        return this.ctaList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CashbackCTADetails) && Intrinsics.e(this.ctaList, ((CashbackCTADetails) obj).ctaList);
    }

    public final int hashCode() {
        return this.ctaList.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("CashbackCTADetails(ctaList=", ")", this.ctaList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Iterator itR = x0.r(this.ctaList, parcel);
        while (itR.hasNext()) {
            ((CashbackCTA) itR.next()).writeToParcel(parcel, i2);
        }
    }
}
