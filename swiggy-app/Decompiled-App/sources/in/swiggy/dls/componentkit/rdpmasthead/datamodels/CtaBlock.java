package in.swiggy.dls.componentkit.rdpmasthead.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/CtaBlock;", "Landroid/os/Parcelable;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CtaBlock implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CtaBlock> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81597a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81599d;

    public CtaBlock(String str, String str2, String str3, String str4) {
        this.f81597a = str;
        this.b = str2;
        this.f81598c = str3;
        this.f81599d = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CtaBlock)) {
            return false;
        }
        CtaBlock ctaBlock = (CtaBlock) obj;
        return Intrinsics.e(this.f81597a, ctaBlock.f81597a) && Intrinsics.e(this.b, ctaBlock.b) && Intrinsics.e(this.f81598c, ctaBlock.f81598c) && Intrinsics.e(this.f81599d, ctaBlock.f81599d);
    }

    public final int hashCode() {
        String str = this.f81597a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f81598c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f81599d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return l.w(w.w("CtaBlock(text=", this.f81597a, ", link=", this.b, ", type="), this.f81598c, ", imageUrl=", this.f81599d, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f81597a);
        parcel.writeString(this.b);
        parcel.writeString(this.f81598c);
        parcel.writeString(this.f81599d);
    }
}
