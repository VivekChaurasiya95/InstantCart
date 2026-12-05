package in.swiggy.android.dash.view;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/dash/view/Transition;", "Landroid/os/Parcelable;", "CREATOR", "in/swiggy/android/dash/view/a", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Transition implements Parcelable {

    @NotNull
    public static final a CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f41368a;
    public final int b;

    public Transition(int i2, int i3) {
        this.f41368a = i2;
        this.b = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF41368a() {
        return this.f41368a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Transition)) {
            return false;
        }
        Transition transition = (Transition) obj;
        return this.f41368a == transition.f41368a && this.b == transition.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f41368a) * 31);
    }

    public final String toString() {
        return w.l("Transition(entryAnimation=", ", exitAnimation=", this.f41368a, this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.f41368a);
        parcel.writeInt(this.b);
    }
}
