package in.swiggy.android.widget.primaryfilters.vegmode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/widget/primaryfilters/vegmode/VegModeState;", "Landroid/os/Parcelable;", "widget-primaryfilters"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class VegModeState implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<VegModeState> CREATOR = new in.swiggy.android.trackkit.models.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final VegModeToggleState f76473a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76475d;

    public VegModeState(VegModeToggleState vegModeToggleState, String str, int i2, int i3) {
        vegModeToggleState.getClass();
        str.getClass();
        this.f76473a = vegModeToggleState;
        this.b = str;
        this.f76474c = i2;
        this.f76475d = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VegModeState)) {
            return false;
        }
        VegModeState vegModeState = (VegModeState) obj;
        return this.f76473a == vegModeState.f76473a && Intrinsics.e(this.b, vegModeState.b) && this.f76474c == vegModeState.f76474c && this.f76475d == vegModeState.f76475d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f76475d) + l.b(this.f76474c, w.b(this.f76473a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VegModeState(toggleState=");
        sb.append(this.f76473a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", verticalMargin=");
        return androidx.compose.ui.unit.a.h(this.f76474c, this.f76475d, ", neighbouringImageHeight=", ")", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f76473a.name());
        parcel.writeString(this.b);
        parcel.writeInt(this.f76474c);
        parcel.writeInt(this.f76475d);
    }
}
