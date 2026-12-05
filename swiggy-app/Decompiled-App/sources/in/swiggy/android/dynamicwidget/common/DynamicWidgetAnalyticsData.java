package in.swiggy.android.dynamicwidget.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/dynamicwidget/common/DynamicWidgetAnalyticsData;", "Landroid/os/Parcelable;", "dynamicwidget-common"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DynamicWidgetAnalyticsData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DynamicWidgetAnalyticsData> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47568a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f47570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f47571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f47572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f47573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f47574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f47575i;

    public DynamicWidgetAnalyticsData(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str7.getClass();
        this.f47568a = str;
        this.b = str2;
        this.f47569c = str3;
        this.f47570d = i2;
        this.f47571e = str4;
        this.f47572f = str5;
        this.f47573g = str6;
        this.f47574h = map;
        this.f47575i = str7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicWidgetAnalyticsData)) {
            return false;
        }
        DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData = (DynamicWidgetAnalyticsData) obj;
        return Intrinsics.e(this.f47568a, dynamicWidgetAnalyticsData.f47568a) && Intrinsics.e(this.b, dynamicWidgetAnalyticsData.b) && Intrinsics.e(this.f47569c, dynamicWidgetAnalyticsData.f47569c) && this.f47570d == dynamicWidgetAnalyticsData.f47570d && Intrinsics.e(this.f47571e, dynamicWidgetAnalyticsData.f47571e) && Intrinsics.e(this.f47572f, dynamicWidgetAnalyticsData.f47572f) && Intrinsics.e(this.f47573g, dynamicWidgetAnalyticsData.f47573g) && Intrinsics.e(this.f47574h, dynamicWidgetAnalyticsData.f47574h) && Intrinsics.e(this.f47575i, dynamicWidgetAnalyticsData.f47575i);
    }

    public final int hashCode() {
        int iB = w.b(w.b(l.b(this.f47570d, w.b(w.b(this.f47568a.hashCode() * 31, 31, this.b), 31, this.f47569c), 31), 31, this.f47571e), 31, this.f47572f);
        String str = this.f47573g;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.f47574h;
        return this.f47575i.hashCode() + ((iHashCode + (map != null ? map.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DynamicWidgetAnalyticsData(screenName=", this.f47568a, ", widgetId=", this.b, ", bannerId=");
        androidx.compose.ui.unit.a.y(sbW, this.f47569c, ", position=", this.f47570d, ", source=");
        androidx.compose.ui.unit.a.z(sbW, this.f47571e, ", requestId=", this.f47572f, ", orderId=");
        sbW.append(this.f47573g);
        sbW.append(", extraParams=");
        sbW.append(this.f47574h);
        sbW.append(", objectValue=");
        return l.v(sbW, this.f47575i, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f47568a);
        parcel.writeString(this.b);
        parcel.writeString(this.f47569c);
        parcel.writeInt(this.f47570d);
        parcel.writeString(this.f47571e);
        parcel.writeString(this.f47572f);
        parcel.writeString(this.f47573g);
        Map map = this.f47574h;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry entry : map.entrySet()) {
                parcel.writeString((String) entry.getKey());
                parcel.writeString((String) entry.getValue());
            }
        }
        parcel.writeString(this.f47575i);
    }

    public /* synthetic */ DynamicWidgetAnalyticsData(int i2, int i3, String str, String str2, String str3, String str4, String str5) {
        this(i2, str, "", str2, "", str3, str4, (i3 & 256) != 0 ? "" : str5, null);
    }
}
