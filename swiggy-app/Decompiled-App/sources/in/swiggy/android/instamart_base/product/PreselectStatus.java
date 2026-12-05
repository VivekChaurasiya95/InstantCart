package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bj\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/instamart_base/product/PreselectStatus;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "PRESELECT_STATUS_INVALID", "PRESELECT_STATUS_PRESELECTED", "PRESELECT_STATUS_NOT_PRESELECTED", "PRESELECT_STATUS_DISABLED", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum PreselectStatus implements Serializable, Parcelable {
    PRESELECT_STATUS_INVALID,
    PRESELECT_STATUS_PRESELECTED,
    PRESELECT_STATUS_NOT_PRESELECTED,
    PRESELECT_STATUS_DISABLED;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static final Parcelable.Creator<PreselectStatus> CREATOR = new Parcelable.Creator<PreselectStatus>() { // from class: in.swiggy.android.instamart_base.product.PreselectStatus.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PreselectStatus createFromParcel(Parcel parcel) {
            parcel.getClass();
            return PreselectStatus.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PreselectStatus[] newArray(int i2) {
            return new PreselectStatus[i2];
        }
    };

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(name());
    }
}
