package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/GiftCardPreviewCard;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GiftCardPreviewCard implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GiftCardPreviewCard> CREATOR = new a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33930a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f33932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33933e;

    public GiftCardPreviewCard(String str, String str2, String str3, String str4, long j2) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f33930a = str;
        this.b = str2;
        this.f33931c = str3;
        this.f33932d = j2;
        this.f33933e = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GiftCardPreviewCard)) {
            return false;
        }
        GiftCardPreviewCard giftCardPreviewCard = (GiftCardPreviewCard) obj;
        return Intrinsics.e(this.f33930a, giftCardPreviewCard.f33930a) && Intrinsics.e(this.b, giftCardPreviewCard.b) && Intrinsics.e(this.f33931c, giftCardPreviewCard.f33931c) && this.f33932d == giftCardPreviewCard.f33932d && Intrinsics.e(this.f33933e, giftCardPreviewCard.f33933e);
    }

    public final int hashCode() {
        return this.f33933e.hashCode() + androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(this.f33930a.hashCode() * 31, 31, this.b), 31, this.f33931c), 31, this.f33932d);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GiftCardPreviewCard(brand=", this.f33930a, ", brandLogoUrl=", this.b, ", baseImage=");
        com.appsflyer.internal.k.r(this.f33932d, this.f33931c, ", amount=", sbW);
        return defpackage.w.p(sbW, ", currencySymbol=", this.f33933e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f33930a);
        parcel.writeString(this.b);
        parcel.writeString(this.f33931c);
        parcel.writeLong(this.f33932d);
        parcel.writeString(this.f33933e);
    }
}
