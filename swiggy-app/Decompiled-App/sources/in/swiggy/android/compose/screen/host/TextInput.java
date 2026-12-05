package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/TextInput;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextInput implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TextInput> CREATOR = new a(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34600a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InputType f34601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34602d;

    public TextInput(String str, String str2, InputType inputType, boolean z) {
        str.getClass();
        str2.getClass();
        inputType.getClass();
        this.f34600a = str;
        this.b = str2;
        this.f34601c = inputType;
        this.f34602d = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextInput)) {
            return false;
        }
        TextInput textInput = (TextInput) obj;
        return Intrinsics.e(this.f34600a, textInput.f34600a) && Intrinsics.e(this.b, textInput.b) && this.f34601c == textInput.f34601c && this.f34602d == textInput.f34602d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f34602d) + ((this.f34601c.hashCode() + defpackage.w.b(this.f34600a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("TextInput(label=", this.f34600a, ", placeholder=", this.b, ", inputType=");
        sbW.append(this.f34601c);
        sbW.append(", isOptional=");
        sbW.append(this.f34602d);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34600a);
        parcel.writeString(this.b);
        parcel.writeString(this.f34601c.name());
        parcel.writeInt(this.f34602d ? 1 : 0);
    }
}
