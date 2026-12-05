package in.swiggy.android.instamartcommons.imReels.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/instamartcommons/imReels/model/ImReelsFragmentBundle;", "Landroid/os/Parcelable;", "instamart-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ImReelsFragmentBundle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ImReelsFragmentBundle> CREATOR = new com.google.android.material.internal.e(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f55176a;
    public final String b;

    public ImReelsFragmentBundle(String str, ArrayList arrayList) {
        str.getClass();
        this.f55176a = arrayList;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImReelsFragmentBundle)) {
            return false;
        }
        ImReelsFragmentBundle imReelsFragmentBundle = (ImReelsFragmentBundle) obj;
        return Intrinsics.e(this.f55176a, imReelsFragmentBundle.f55176a) && Intrinsics.e(this.b, imReelsFragmentBundle.b);
    }

    public final int hashCode() {
        ArrayList arrayList = this.f55176a;
        return this.b.hashCode() + ((arrayList == null ? 0 : arrayList.hashCode()) * 31);
    }

    public final String toString() {
        return "ImReelsFragmentBundle(parentData=" + this.f55176a + ", source=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        ArrayList<HashMap> arrayList = this.f55176a;
        if (arrayList == null) {
            parcel.writeInt(0);
        } else {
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
        parcel.writeString(this.b);
    }
}
