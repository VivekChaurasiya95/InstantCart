package in.swiggy.android.referral.faq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.f;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/referral/faq/FaqModel;", "Landroid/os/Parcelable;", CTAData.TYPE_REFERRAL}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FaqModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<FaqModel> CREATOR = new f(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62598a;
    public final String b;

    public FaqModel(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f62598a = str;
        this.b = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaqModel)) {
            return false;
        }
        FaqModel faqModel = (FaqModel) obj;
        return Intrinsics.e(this.f62598a, faqModel.f62598a) && Intrinsics.e(this.b, faqModel.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f62598a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("FaqModel(title=", this.f62598a, ", description=", this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f62598a);
        parcel.writeString(this.b);
    }
}
