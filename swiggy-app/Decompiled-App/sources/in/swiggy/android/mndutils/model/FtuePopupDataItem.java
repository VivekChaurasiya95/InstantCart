package in.swiggy.android.mndutils.model;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/mndutils/model/FtuePopupDataItem;", "Landroid/os/Parcelable;", "Companion", "in/swiggy/android/mndutils/model/a", "in/swiggy/android/mndutils/model/b", "mndutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class FtuePopupDataItem implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57185a;
    public final Integer b;

    @NotNull
    public static final b Companion = new b();

    @NotNull
    public static final Parcelable.Creator<FtuePopupDataItem> CREATOR = new com.google.android.material.internal.e(22);

    public /* synthetic */ FtuePopupDataItem(int i2, Integer num, String str) {
        if ((i2 & 1) == 0) {
            this.f57185a = null;
        } else {
            this.f57185a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FtuePopupDataItem)) {
            return false;
        }
        FtuePopupDataItem ftuePopupDataItem = (FtuePopupDataItem) obj;
        return Intrinsics.e(this.f57185a, ftuePopupDataItem.f57185a) && Intrinsics.e(this.b, ftuePopupDataItem.b);
    }

    public final int hashCode() {
        String str = this.f57185a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "FtuePopupDataItem(title=" + this.f57185a + ", icon=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f57185a);
        Integer num = this.b;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
    }

    public FtuePopupDataItem(String str, Integer num) {
        this.f57185a = str;
        this.b = num;
    }
}
