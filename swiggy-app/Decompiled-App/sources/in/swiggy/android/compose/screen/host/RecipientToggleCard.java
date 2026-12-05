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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/RecipientToggleCard;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RecipientToggleCard implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RecipientToggleCard> CREATOR = new a(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Header f34563a;
    public final ArrayList b;

    public RecipientToggleCard(Header header, ArrayList arrayList) {
        header.getClass();
        this.f34563a = header;
        this.b = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecipientToggleCard)) {
            return false;
        }
        RecipientToggleCard recipientToggleCard = (RecipientToggleCard) obj;
        return Intrinsics.e(this.f34563a, recipientToggleCard.f34563a) && this.b.equals(recipientToggleCard.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f34563a.f33938a.hashCode() * 31);
    }

    public final String toString() {
        return "RecipientToggleCard(header=" + this.f34563a + ", options=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Header header = this.f34563a;
        header.getClass();
        parcel.writeString(header.f33938a);
        ArrayList arrayList = this.b;
        parcel.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((RecipientOption) it.next()).writeToParcel(parcel, i2);
        }
    }
}
