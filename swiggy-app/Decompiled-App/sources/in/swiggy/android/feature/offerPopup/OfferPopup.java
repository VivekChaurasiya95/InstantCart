package in.swiggy.android.feature.offerPopup;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.e;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/feature/offerPopup/OfferPopup;", "Landroid/os/Parcelable;", "foodcommons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OfferPopup implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OfferPopup> CREATOR = new e(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PopupInfo f49628a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49629c;

    public OfferPopup(PopupInfo popupInfo, String str, String str2) {
        popupInfo.getClass();
        str.getClass();
        this.f49628a = popupInfo;
        this.b = str;
        this.f49629c = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfferPopup)) {
            return false;
        }
        OfferPopup offerPopup = (OfferPopup) obj;
        return Intrinsics.e(this.f49628a, offerPopup.f49628a) && Intrinsics.e(this.b, offerPopup.b) && Intrinsics.e(this.f49629c, offerPopup.f49629c);
    }

    public final int hashCode() {
        int iB = w.b(this.f49628a.hashCode() * 31, 31, this.b);
        String str = this.f49629c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfferPopup(popupInfo=");
        sb.append(this.f49628a);
        sb.append(", screenName=");
        sb.append(this.b);
        sb.append(", uniqueId=");
        return l.v(sb, this.f49629c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeParcelable(this.f49628a, i2);
        parcel.writeString(this.b);
        parcel.writeString(this.f49629c);
    }
}
