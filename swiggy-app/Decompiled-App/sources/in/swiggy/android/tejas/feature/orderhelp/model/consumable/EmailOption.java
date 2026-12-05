package in.swiggy.android.tejas.feature.orderhelp.model.consumable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/orderhelp/model/consumable/EmailOption;", "Lin/swiggy/android/tejas/feature/orderhelp/model/consumable/Option;", "", "emailId", "Ljava/lang/String;", "getEmailId", "()Ljava/lang/String;", "waitTime", "getWaitTime", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EmailOption extends Option {

    @NotNull
    public static final Parcelable.Creator<EmailOption> CREATOR = new a();

    @NotNull
    private final String emailId;
    private final String waitTime;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new EmailOption(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new EmailOption[i2];
        }
    }

    public EmailOption(String str, String str2) {
        str.getClass();
        this.emailId = str;
        this.waitTime = str2;
    }

    @Override // in.swiggy.android.tejas.feature.orderhelp.model.consumable.Option, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmailOption)) {
            return false;
        }
        EmailOption emailOption = (EmailOption) obj;
        return Intrinsics.e(this.emailId, emailOption.emailId) && Intrinsics.e(this.waitTime, emailOption.waitTime);
    }

    public final int hashCode() {
        int iHashCode = this.emailId.hashCode() * 31;
        String str = this.waitTime;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.q("EmailOption(emailId=", this.emailId, ", waitTime=", this.waitTime, ")");
    }

    @Override // in.swiggy.android.tejas.feature.orderhelp.model.consumable.Option, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.emailId);
        parcel.writeString(this.waitTime);
    }
}
