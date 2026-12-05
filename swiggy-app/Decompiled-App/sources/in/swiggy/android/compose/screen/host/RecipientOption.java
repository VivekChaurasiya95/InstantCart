package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/RecipientOption;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RecipientOption implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RecipientOption> CREATOR = new a(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecipientType f34559a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f34561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MobileNumberInput f34562e;

    public RecipientOption(RecipientType recipientType, String str, boolean z, ArrayList arrayList, MobileNumberInput mobileNumberInput) {
        recipientType.getClass();
        str.getClass();
        this.f34559a = recipientType;
        this.b = str;
        this.f34560c = z;
        this.f34561d = arrayList;
        this.f34562e = mobileNumberInput;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecipientOption)) {
            return false;
        }
        RecipientOption recipientOption = (RecipientOption) obj;
        return this.f34559a == recipientOption.f34559a && Intrinsics.e(this.b, recipientOption.b) && this.f34560c == recipientOption.f34560c && this.f34561d.equals(recipientOption.f34561d) && Intrinsics.e(this.f34562e, recipientOption.f34562e);
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f34561d, defpackage.w.c(defpackage.w.b(this.f34559a.hashCode() * 31, 31, this.b), 31, this.f34560c), 31);
        MobileNumberInput mobileNumberInput = this.f34562e;
        return iC + (mobileNumberInput == null ? 0 : mobileNumberInput.hashCode());
    }

    public final String toString() {
        return "RecipientOption(value=" + this.f34559a + ", label=" + this.b + ", isSelected=" + this.f34560c + ", textInputs=" + this.f34561d + ", mobileNumber=" + this.f34562e + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34559a.name());
        parcel.writeString(this.b);
        parcel.writeInt(this.f34560c ? 1 : 0);
        ArrayList arrayList = this.f34561d;
        parcel.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((TextInput) it.next()).writeToParcel(parcel, i2);
        }
        MobileNumberInput mobileNumberInput = this.f34562e;
        if (mobileNumberInput == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mobileNumberInput.writeToParcel(parcel, i2);
        }
    }
}
