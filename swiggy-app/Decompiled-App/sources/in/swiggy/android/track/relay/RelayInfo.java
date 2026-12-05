package in.swiggy.android.track.relay;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.f;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/track/relay/RelayInfo;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "iconUrl", "buttonText", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RelayInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RelayInfo> CREATOR = new f(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66380a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f66383e;

    public RelayInfo(String str, String str2, String str3, String str4, AnalyticsData analyticsData) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f66380a = str;
        this.b = str2;
        this.f66381c = str3;
        this.f66382d = str4;
        this.f66383e = analyticsData;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelayInfo)) {
            return false;
        }
        RelayInfo relayInfo = (RelayInfo) obj;
        return Intrinsics.e(this.f66380a, relayInfo.f66380a) && Intrinsics.e(this.b, relayInfo.b) && Intrinsics.e(this.f66381c, relayInfo.f66381c) && Intrinsics.e(this.f66382d, relayInfo.f66382d) && Intrinsics.e(this.f66383e, relayInfo.f66383e);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.f66380a.hashCode() * 31, 31, this.b), 31, this.f66381c), 31, this.f66382d);
        AnalyticsData analyticsData = this.f66383e;
        return iB + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("RelayInfo(title=", this.f66380a, ", description=", this.b, ", iconUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f66381c, ", buttonText=", this.f66382d, ", analytics=");
        return x0.m(sbW, this.f66383e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f66380a);
        parcel.writeString(this.b);
        parcel.writeString(this.f66381c);
        parcel.writeString(this.f66382d);
        parcel.writeParcelable(this.f66383e, i2);
    }

    public /* synthetic */ RelayInfo(String str, String str2, String str3, String str4, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? null : analyticsData);
    }
}
