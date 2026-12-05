package in.swiggy.android.mndutils.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/mndutils/datamodel/LabelViewAttributes;", "Landroid/os/Parcelable;", "Companion", "in/swiggy/android/mndutils/datamodel/c", "in/swiggy/android/mndutils/datamodel/d", "mndutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class LabelViewAttributes implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57102a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57104d;

    @NotNull
    public static final d Companion = new d();

    @NotNull
    public static final Parcelable.Creator<LabelViewAttributes> CREATOR = new com.google.android.material.internal.e(20);

    public /* synthetic */ LabelViewAttributes(int i2, int i3, int i4, int i5, int i6) {
        if ((i2 & 1) == 0) {
            this.f57102a = 0;
        } else {
            this.f57102a = i3;
        }
        if ((i2 & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i4;
        }
        if ((i2 & 4) == 0) {
            this.f57103c = 0;
        } else {
            this.f57103c = i5;
        }
        if ((i2 & 8) == 0) {
            this.f57104d = 0;
        } else {
            this.f57104d = i6;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF57102a() {
        return this.f57102a;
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
        if (!(obj instanceof LabelViewAttributes)) {
            return false;
        }
        LabelViewAttributes labelViewAttributes = (LabelViewAttributes) obj;
        return this.f57102a == labelViewAttributes.f57102a && this.b == labelViewAttributes.b && this.f57103c == labelViewAttributes.f57103c && this.f57104d == labelViewAttributes.f57104d;
    }

    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public final int getF57104d() {
        return this.f57104d;
    }

    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public final int getF57103c() {
        return this.f57103c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57104d) + l.b(this.f57103c, l.b(this.b, Integer.hashCode(this.f57102a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f57103c, this.f57104d, ", height=", ")", w.u("LabelViewAttributes(x=", ", y=", this.f57102a, this.b, ", width="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.f57102a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f57103c);
        parcel.writeInt(this.f57104d);
    }

    public LabelViewAttributes(int i2, int i3, int i4, int i5) {
        this.f57102a = i2;
        this.b = i3;
        this.f57103c = i4;
        this.f57104d = i5;
    }

    public /* synthetic */ LabelViewAttributes() {
        this(0, 0, 0, 0);
    }
}
