package in.swiggy.android.compose.instamart.giftcard.customization;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.f;
import defpackage.w;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/instamart/giftcard/customization/GiftCardCustomizationLaunchParams;", "Landroid/os/Parcelable;", "compose-instamart-gift-card-customization"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GiftCardCustomizationLaunchParams implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GiftCardCustomizationLaunchParams> CREATOR = new f(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33176a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CustomizeItemWidget f33177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f33178d;

    public GiftCardCustomizationLaunchParams(String str, boolean z, CustomizeItemWidget customizeItemWidget, ArrayList arrayList) {
        str.getClass();
        this.f33176a = str;
        this.b = z;
        this.f33177c = customizeItemWidget;
        this.f33178d = arrayList;
    }

    public static GiftCardCustomizationLaunchParams a(GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams, ArrayList arrayList) {
        String str = giftCardCustomizationLaunchParams.f33176a;
        boolean z = giftCardCustomizationLaunchParams.b;
        CustomizeItemWidget customizeItemWidget = giftCardCustomizationLaunchParams.f33177c;
        str.getClass();
        return new GiftCardCustomizationLaunchParams(str, z, customizeItemWidget, arrayList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GiftCardCustomizationLaunchParams)) {
            return false;
        }
        GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams = (GiftCardCustomizationLaunchParams) obj;
        return Intrinsics.e(this.f33176a, giftCardCustomizationLaunchParams.f33176a) && this.b == giftCardCustomizationLaunchParams.b && Intrinsics.e(this.f33177c, giftCardCustomizationLaunchParams.f33177c) && Intrinsics.e(this.f33178d, giftCardCustomizationLaunchParams.f33178d);
    }

    public final int hashCode() {
        int iC = w.c(this.f33176a.hashCode() * 31, 31, this.b);
        CustomizeItemWidget customizeItemWidget = this.f33177c;
        int iHashCode = (iC + (customizeItemWidget == null ? 0 : customizeItemWidget.hashCode())) * 31;
        ArrayList arrayList = this.f33178d;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("GiftCardCustomizationLaunchParams(spinId=", this.f33176a, ", launchedFromPdp=", this.b, ", customizeItemWidget=");
        sbR.append(this.f33177c);
        sbR.append(", parentData=");
        sbR.append(this.f33178d);
        sbR.append(")");
        return sbR.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f33176a);
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeParcelable(this.f33177c, i2);
        ArrayList<HashMap> arrayList = this.f33178d;
        if (arrayList == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(arrayList.size());
        for (HashMap map : arrayList) {
            parcel.writeInt(map.size());
            for (Map.Entry entry : map.entrySet()) {
                parcel.writeString((String) entry.getKey());
                parcel.writeString((String) entry.getValue());
            }
        }
    }
}
