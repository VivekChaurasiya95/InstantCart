package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/offer/dialog/OfferAlertConfig;", "Landroid/os/Parcelable;", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OfferAlertConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OfferAlertConfig> CREATOR = new in.swiggy.android.trackkit.models.a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82649a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82650c;

    public OfferAlertConfig(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f82649a = str;
        this.b = str2;
        this.f82650c = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfferAlertConfig)) {
            return false;
        }
        OfferAlertConfig offerAlertConfig = (OfferAlertConfig) obj;
        return Intrinsics.e(this.f82649a, offerAlertConfig.f82649a) && Intrinsics.e(this.b, offerAlertConfig.b) && Intrinsics.e(this.f82650c, offerAlertConfig.f82650c);
    }

    public final int hashCode() {
        return this.f82650c.hashCode() + w.b(this.f82649a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(w.w("OfferAlertConfig(title=", this.f82649a, ", description=", this.b, ", primaryButtonText="), this.f82650c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f82649a);
        parcel.writeString(this.b);
        parcel.writeString(this.f82650c);
    }
}
