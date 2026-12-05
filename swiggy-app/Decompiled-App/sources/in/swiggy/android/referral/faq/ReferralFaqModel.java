package in.swiggy.android.referral.faq;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.e;
import defpackage.w;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/referral/faq/ReferralFaqModel;", "Landroid/os/Parcelable;", CTAData.TYPE_REFERRAL}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ReferralFaqModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ReferralFaqModel> CREATOR = new e(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62599a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f62600c;

    public ReferralFaqModel(String str, String str2, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.f62599a = str;
        this.b = str2;
        this.f62600c = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReferralFaqModel)) {
            return false;
        }
        ReferralFaqModel referralFaqModel = (ReferralFaqModel) obj;
        return Intrinsics.e(this.f62599a, referralFaqModel.f62599a) && Intrinsics.e(this.b, referralFaqModel.b) && this.f62600c.equals(referralFaqModel.f62600c);
    }

    public final int hashCode() {
        return this.f62600c.hashCode() + w.b(this.f62599a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.activity.a.l(")", w.w("ReferralFaqModel(title=", this.f62599a, ", source=", this.b, ", faqList="), this.f62600c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f62599a);
        parcel.writeString(this.b);
        ArrayList arrayList = this.f62600c;
        parcel.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((FaqModel) it.next()).writeToParcel(parcel, i2);
        }
    }
}
