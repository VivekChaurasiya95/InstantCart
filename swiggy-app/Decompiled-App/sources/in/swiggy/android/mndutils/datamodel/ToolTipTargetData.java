package in.swiggy.android.mndutils.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/mndutils/datamodel/ToolTipTargetData;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "mndutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ToolTipTargetData implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<ToolTipTargetData> CREATOR = new com.google.android.material.internal.f(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipType f57105a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ToolTipConfig f57107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Function0 f57108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Function0 f57109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f57110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f57111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f57112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient WeakReference f57113j;

    public ToolTipTargetData(ToolTipType toolTipType, String str, String str2, ToolTipConfig toolTipConfig, Function0 function0, Function0 function1, AnalyticsData analyticsData, ArrayList arrayList, boolean z) {
        toolTipType.getClass();
        str.getClass();
        str2.getClass();
        analyticsData.getClass();
        this.f57105a = toolTipType;
        this.b = str;
        this.f57106c = str2;
        this.f57107d = toolTipConfig;
        this.f57108e = function0;
        this.f57109f = function1;
        this.f57110g = analyticsData;
        this.f57111h = arrayList;
        this.f57112i = z;
    }

    public final View a() {
        WeakReference weakReference = this.f57113j;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Function0 getF57108e() {
        return this.f57108e;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ToolTipType getF57105a() {
        return this.f57105a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(View view) {
        this.f57113j = view != null ? new WeakReference(view) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToolTipTargetData)) {
            return false;
        }
        ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
        return this.f57105a == toolTipTargetData.f57105a && Intrinsics.e(this.b, toolTipTargetData.b) && Intrinsics.e(this.f57106c, toolTipTargetData.f57106c) && Intrinsics.e(this.f57107d, toolTipTargetData.f57107d) && Intrinsics.e(this.f57108e, toolTipTargetData.f57108e) && Intrinsics.e(this.f57109f, toolTipTargetData.f57109f) && Intrinsics.e(this.f57110g, toolTipTargetData.f57110g) && Intrinsics.e(this.f57111h, toolTipTargetData.f57111h) && this.f57112i == toolTipTargetData.f57112i;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f57105a.hashCode() * 31, 31, this.b), 31, this.f57106c);
        ToolTipConfig toolTipConfig = this.f57107d;
        int iHashCode = (iB + (toolTipConfig == null ? 0 : toolTipConfig.hashCode())) * 31;
        Function0 function0 = this.f57108e;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function1 = this.f57109f;
        int iHashCode3 = (this.f57110g.hashCode() + ((iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31)) * 31;
        ArrayList arrayList = this.f57111h;
        return Boolean.hashCode(this.f57112i) + ((iHashCode3 + (arrayList != null ? arrayList.hashCode() : 0)) * 31);
    }

    public final String toString() {
        Function0 function0 = this.f57108e;
        StringBuilder sb = new StringBuilder("ToolTipTargetData(toolTipType=");
        sb.append(this.f57105a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", ctaLink=");
        sb.append(this.f57106c);
        sb.append(", toolTipConfig=");
        sb.append(this.f57107d);
        sb.append(", labelAttributes=");
        x0.C(sb, function0, ", horizontalBounds=", this.f57109f, ", analyticsData=");
        sb.append(this.f57110g);
        sb.append(", parentData=");
        sb.append(this.f57111h);
        sb.append(", isResponsiveDimensions=");
        return w.q(sb, this.f57112i, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f57105a.name());
        parcel.writeString(this.b);
        parcel.writeString(this.f57106c);
        parcel.writeParcelable(this.f57107d, i2);
        parcel.writeSerializable((Serializable) this.f57108e);
        parcel.writeSerializable((Serializable) this.f57109f);
        parcel.writeParcelable(this.f57110g, i2);
        ArrayList<HashMap> arrayList = this.f57111h;
        if (arrayList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(arrayList.size());
            for (HashMap map : arrayList) {
                parcel.writeInt(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    parcel.writeString((String) entry.getKey());
                    parcel.writeString((String) entry.getValue());
                }
            }
        }
        parcel.writeInt(this.f57112i ? 1 : 0);
    }

    public /* synthetic */ ToolTipTargetData(ToolTipType toolTipType, String str, String str2, ToolTipConfig toolTipConfig, Function0 function0, Function0 function1, AnalyticsData analyticsData, ArrayList arrayList, boolean z, int i2) {
        this(toolTipType, str, str2, toolTipConfig, (i2 & 16) != 0 ? null : function0, (i2 & 32) != 0 ? null : function1, analyticsData, (i2 & 128) != 0 ? null : arrayList, (i2 & 256) != 0 ? false : z);
    }
}
