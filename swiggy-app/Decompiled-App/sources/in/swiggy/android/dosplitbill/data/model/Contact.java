package in.swiggy.android.dosplitbill.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.ui.unit.a;
import com.google.android.material.internal.f;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/dosplitbill/data/model/Contact;", "Landroid/os/Parcelable;", "do-split-bill"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Contact implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Contact> CREATOR = new f(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47278a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f47281e;

    public Contact(String str, String str2, String str3, String str4, Long l2) {
        a.u(str, str2, str3);
        this.f47278a = str;
        this.b = str2;
        this.f47279c = str3;
        this.f47280d = str4;
        this.f47281e = l2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Contact)) {
            return false;
        }
        Contact contact = (Contact) obj;
        return Intrinsics.e(this.f47278a, contact.f47278a) && Intrinsics.e(this.b, contact.b) && Intrinsics.e(this.f47279c, contact.f47279c) && Intrinsics.e(this.f47280d, contact.f47280d) && Intrinsics.e(this.f47281e, contact.f47281e);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f47278a.hashCode() * 31, 31, this.b), 31, this.f47279c);
        String str = this.f47280d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.f47281e;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("Contact(id=", this.f47278a, ", name=", this.b, ", phoneNumber=");
        a.z(sbW, this.f47279c, ", photoUri=", this.f47280d, ", contactId=");
        sbW.append(this.f47281e);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f47278a);
        parcel.writeString(this.b);
        parcel.writeString(this.f47279c);
        parcel.writeString(this.f47280d);
        Long l2 = this.f47281e;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
    }
}
