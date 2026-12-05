package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/PersonalMessageCard;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PersonalMessageCard implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PersonalMessageCard> CREATOR = new a(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Header f34552a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34553c;

    public PersonalMessageCard(Header header, int i2, boolean z) {
        header.getClass();
        this.f34552a = header;
        this.b = i2;
        this.f34553c = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonalMessageCard)) {
            return false;
        }
        PersonalMessageCard personalMessageCard = (PersonalMessageCard) obj;
        return Intrinsics.e(this.f34552a, personalMessageCard.f34552a) && this.b == personalMessageCard.b && this.f34553c == personalMessageCard.f34553c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f34553c) + androidx.camera.camera2.internal.l.b(this.b, this.f34552a.f33938a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersonalMessageCard(header=");
        sb.append(this.f34552a);
        sb.append(", maxLength=");
        sb.append(this.b);
        sb.append(", isOptional=");
        return defpackage.w.q(sb, this.f34553c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        this.f34552a.writeToParcel(parcel, i2);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f34553c ? 1 : 0);
    }
}
