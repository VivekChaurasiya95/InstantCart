package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/ActionButton;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ActionButton implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ActionButton> CREATOR = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33851a;
    public final ActionType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33852c;

    public ActionButton(boolean z, ActionType actionType, String str) {
        actionType.getClass();
        str.getClass();
        this.f33851a = z;
        this.b = actionType;
        this.f33852c = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionButton)) {
            return false;
        }
        ActionButton actionButton = (ActionButton) obj;
        return this.f33851a == actionButton.f33851a && this.b == actionButton.b && Intrinsics.e(this.f33852c, actionButton.f33852c);
    }

    public final int hashCode() {
        return this.f33852c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.f33851a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionButton(isEnabled=");
        sb.append(this.f33851a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", text=");
        return androidx.camera.camera2.internal.l.v(sb, this.f33852c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.f33851a ? 1 : 0);
        parcel.writeString(this.b.name());
        parcel.writeString(this.f33852c);
    }
}
