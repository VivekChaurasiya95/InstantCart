package in.swiggy.android.track.v4.deeplink.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.f;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/track/v4/deeplink/model/QuickActionLoaderData;", "Landroid/os/Parcelable;", "", "timerProgress", "timerProgressMax", "<init>", "(II)V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class QuickActionLoaderData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<QuickActionLoaderData> CREATOR = new f(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66822a;
    public final int b;

    public QuickActionLoaderData(int i2, int i3) {
        this.f66822a = i2;
        this.b = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuickActionLoaderData)) {
            return false;
        }
        QuickActionLoaderData quickActionLoaderData = (QuickActionLoaderData) obj;
        return this.f66822a == quickActionLoaderData.f66822a && this.b == quickActionLoaderData.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f66822a) * 31);
    }

    public final String toString() {
        return w.l("QuickActionLoaderData(timerProgress=", ", timerProgressMax=", this.f66822a, this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.f66822a);
        parcel.writeInt(this.b);
    }
}
