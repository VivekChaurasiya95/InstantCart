package in.swiggy.android.mndutils.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/mndutils/model/LiteModeConfig;", "Landroid/os/Parcelable;", "mndutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LiteModeConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<LiteModeConfig> CREATOR = new com.google.android.material.internal.f(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57186a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f57188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f57189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f57191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f57192h;

    public LiteModeConfig(String str, String str2, String str3, String str4, Function0 function0, int i2, Function0 function1, Function0 function2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        this.f57186a = str;
        this.b = str2;
        this.f57187c = str3;
        this.f57188d = str4;
        this.f57189e = function0;
        this.f57190f = i2;
        this.f57191g = function1;
        this.f57192h = function2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF57187c() {
        return this.f57187c;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF57188d() {
        return this.f57188d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiteModeConfig)) {
            return false;
        }
        LiteModeConfig liteModeConfig = (LiteModeConfig) obj;
        return Intrinsics.e(this.f57186a, liteModeConfig.f57186a) && Intrinsics.e(this.b, liteModeConfig.b) && Intrinsics.e(this.f57187c, liteModeConfig.f57187c) && Intrinsics.e(this.f57188d, liteModeConfig.f57188d) && Intrinsics.e(this.f57189e, liteModeConfig.f57189e) && this.f57190f == liteModeConfig.f57190f && Intrinsics.e(this.f57191g, liteModeConfig.f57191g) && Intrinsics.e(this.f57192h, liteModeConfig.f57192h);
    }

    public final int hashCode() {
        return this.f57192h.hashCode() + androidx.activity.a.e(this.f57191g, androidx.camera.camera2.internal.l.b(this.f57190f, androidx.activity.a.e(this.f57189e, w.b(w.b(w.b(this.f57186a.hashCode() * 31, 31, this.b), 31, this.f57187c), 31, this.f57188d), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LiteModeConfig(title=", this.f57186a, ", description=", this.b, ", primaryButtonText=");
        androidx.compose.ui.unit.a.z(sbW, this.f57187c, ", secondaryButtonText=", this.f57188d, ", onCrossClick=");
        sbW.append(this.f57189e);
        sbW.append(", image=");
        sbW.append(this.f57190f);
        sbW.append(", onPrimaryButtonClick=");
        sbW.append(this.f57191g);
        sbW.append(", onSecondaryButtonClick=");
        sbW.append(this.f57192h);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f57186a);
        parcel.writeString(this.b);
        parcel.writeString(this.f57187c);
        parcel.writeString(this.f57188d);
        parcel.writeSerializable((Serializable) this.f57189e);
        parcel.writeInt(this.f57190f);
        parcel.writeSerializable((Serializable) this.f57191g);
        parcel.writeSerializable((Serializable) this.f57192h);
    }
}
