package in.swiggy.dls.common_component_kit.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/common_component_kit/model/DoTextInfoV2;", "Landroid/os/Parcelable;", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DoTextInfoV2 implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DoTextInfoV2> CREATOR = new in.swiggy.android.trackkit.models.a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79601a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f79602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f79603d;

    public DoTextInfoV2(String str, TextColor textColor, TextStyleV2 textStyleV2, boolean z) {
        str.getClass();
        textColor.getClass();
        this.f79601a = str;
        this.b = textColor;
        this.f79602c = textStyleV2;
        this.f79603d = z;
    }

    public static DoTextInfoV2 a(DoTextInfoV2 doTextInfoV2, String str, TextColor textColor, TextStyleV2 textStyleV2, int i2) {
        if ((i2 & 1) != 0) {
            str = doTextInfoV2.f79601a;
        }
        if ((i2 & 2) != 0) {
            textColor = doTextInfoV2.b;
        }
        if ((i2 & 4) != 0) {
            textStyleV2 = doTextInfoV2.f79602c;
        }
        boolean z = doTextInfoV2.f79603d;
        doTextInfoV2.getClass();
        str.getClass();
        textColor.getClass();
        return new DoTextInfoV2(str, textColor, textStyleV2, z);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextColor getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextStyleV2 getF79602c() {
        return this.f79602c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getF79601a() {
        return this.f79601a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DoTextInfoV2)) {
            return false;
        }
        DoTextInfoV2 doTextInfoV2 = (DoTextInfoV2) obj;
        return Intrinsics.e(this.f79601a, doTextInfoV2.f79601a) && this.b == doTextInfoV2.b && this.f79602c == doTextInfoV2.f79602c && this.f79603d == doTextInfoV2.f79603d;
    }

    public final int hashCode() {
        int iC = x0.c(this.b, this.f79601a.hashCode() * 31, 31);
        TextStyleV2 textStyleV2 = this.f79602c;
        return Boolean.hashCode(this.f79603d) + ((iC + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("DoTextInfoV2(title=", this.f79601a, ", color=", this.b, ", style=");
        sbS.append(this.f79602c);
        sbS.append(", visibility=");
        sbS.append(this.f79603d);
        sbS.append(")");
        return sbS.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f79601a);
        parcel.writeString(this.b.name());
        TextStyleV2 textStyleV2 = this.f79602c;
        if (textStyleV2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(textStyleV2.name());
        }
        parcel.writeInt(this.f79603d ? 1 : 0);
    }

    public /* synthetic */ DoTextInfoV2(int i2, TextColor textColor, TextStyleV2 textStyleV2, String str) {
        this(str, textColor, (i2 & 4) != 0 ? null : textStyleV2, (i2 & 8) != 0);
    }
}
