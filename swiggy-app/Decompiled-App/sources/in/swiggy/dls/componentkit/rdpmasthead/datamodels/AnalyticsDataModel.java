package in.swiggy.dls.componentkit.rdpmasthead.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/AnalyticsDataModel;", "Landroid/os/Parcelable;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AnalyticsDataModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AnalyticsDataModel> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81590a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81593e;

    public AnalyticsDataModel(String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.f81590a = str;
        this.b = str2;
        this.f81591c = str3;
        this.f81592d = str4;
        this.f81593e = str5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnalyticsDataModel)) {
            return false;
        }
        AnalyticsDataModel analyticsDataModel = (AnalyticsDataModel) obj;
        return Intrinsics.e(this.f81590a, analyticsDataModel.f81590a) && Intrinsics.e(this.b, analyticsDataModel.b) && Intrinsics.e(this.f81591c, analyticsDataModel.f81591c) && Intrinsics.e(this.f81592d, analyticsDataModel.f81592d) && Intrinsics.e(this.f81593e, analyticsDataModel.f81593e);
    }

    public final int hashCode() {
        return this.f81593e.hashCode() + w.b(w.b(w.b(this.f81590a.hashCode() * 31, 31, this.b), 31, this.f81591c), 31, this.f81592d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("AnalyticsDataModel(screenName=", this.f81590a, ", impressionObjectName=", this.b, ", clickObjectName=");
        androidx.compose.ui.unit.a.z(sbW, this.f81591c, ", objectValue=", this.f81592d, ", context=");
        return l.v(sbW, this.f81593e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f81590a);
        parcel.writeString(this.b);
        parcel.writeString(this.f81591c);
        parcel.writeString(this.f81592d);
        parcel.writeString(this.f81593e);
    }
}
