package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/ActionBarCard;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ActionBarCard implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ActionBarCard> CREATOR = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f33850a;

    public ActionBarCard(List list) {
        list.getClass();
        this.f33850a = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ActionBarCard) && Intrinsics.e(this.f33850a, ((ActionBarCard) obj).f33850a);
    }

    public final int hashCode() {
        return this.f33850a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("ActionBarCard(buttons=", ")", this.f33850a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Iterator itR = com.swiggy.assure.v1.x0.r(this.f33850a, parcel);
        while (itR.hasNext()) {
            ((ActionButton) itR.next()).writeToParcel(parcel, i2);
        }
    }
}
