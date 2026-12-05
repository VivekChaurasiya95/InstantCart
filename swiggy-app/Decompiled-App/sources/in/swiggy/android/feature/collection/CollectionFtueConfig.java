package in.swiggy.android.feature.collection;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/feature/collection/CollectionFtueConfig;", "Landroid/os/Parcelable;", "foodcommons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CollectionFtueConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CollectionFtueConfig> CREATOR = new l0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47998a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f47999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48000d;

    public CollectionFtueConfig(String str, String str2, String str3, Integer num) {
        this.f47998a = str;
        this.b = str2;
        this.f47999c = num;
        this.f48000d = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionFtueConfig)) {
            return false;
        }
        CollectionFtueConfig collectionFtueConfig = (CollectionFtueConfig) obj;
        return Intrinsics.e(this.f47998a, collectionFtueConfig.f47998a) && Intrinsics.e(this.b, collectionFtueConfig.b) && Intrinsics.e(this.f47999c, collectionFtueConfig.f47999c) && Intrinsics.e(this.f48000d, collectionFtueConfig.f48000d);
    }

    public final int hashCode() {
        String str = this.f47998a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f47999c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.f48000d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("CollectionFtueConfig(lottieUrl=", this.f47998a, ", ctaAssertId=", this.b, ", ftueMaxFrequency=");
        sbW.append(this.f47999c);
        sbW.append(", backgroundColor=");
        sbW.append(this.f48000d);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f47998a);
        parcel.writeString(this.b);
        Integer num = this.f47999c;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        parcel.writeString(this.f48000d);
    }
}
