package in.swiggy.android.tejas.feature.irctc.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/feature/irctc/model/c;", "", "", "id", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "backgroundColor", "b", "Lin/swiggy/android/tejas/feature/irctc/model/a;", "address", "Lin/swiggy/android/tejas/feature/irctc/model/a;", "a", "()Lin/swiggy/android/tejas/feature/irctc/model/a;", "Lin/swiggy/android/tejas/feature/irctc/model/b;", "headerCta", "Lin/swiggy/android/tejas/feature/irctc/model/b;", "c", "()Lin/swiggy/android/tejas/feature/irctc/model/b;", "Lin/swiggy/android/tejas/feature/irctc/model/g;", "irctcOrderMetainfo", "Lin/swiggy/android/tejas/feature/irctc/model/g;", "e", "()Lin/swiggy/android/tejas/feature/irctc/model/g;", "viewType", "g", "", "Lin/swiggy/android/tejas/feature/irctc/model/h;", "stationList", "Ljava/util/List;", "f", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("address")
    private final a address;

    @SerializedName("background_color")
    @NotNull
    private final String backgroundColor;

    @SerializedName("action")
    private final b headerCta;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("irctc_order_metainfo")
    private final g irctcOrderMetainfo;

    @SerializedName("station_list")
    @NotNull
    private final List<h> stationList;

    @SerializedName("view_type")
    @NotNull
    private final String viewType;

    public c(String str, String str2, a aVar, b bVar, g gVar, String str3, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.backgroundColor = str2;
        this.address = aVar;
        this.headerCta = bVar;
        this.irctcOrderMetainfo = gVar;
        this.viewType = str3;
        this.stationList = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getHeaderCta() {
        return this.headerCta;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final g getIrctcOrderMetainfo() {
        return this.irctcOrderMetainfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.id, cVar.id) && Intrinsics.e(this.backgroundColor, cVar.backgroundColor) && Intrinsics.e(this.address, cVar.address) && Intrinsics.e(this.headerCta, cVar.headerCta) && Intrinsics.e(this.irctcOrderMetainfo, cVar.irctcOrderMetainfo) && Intrinsics.e(this.viewType, cVar.viewType) && Intrinsics.e(this.stationList, cVar.stationList);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getStationList() {
        return this.stationList;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getViewType() {
        return this.viewType;
    }

    public final int hashCode() {
        int iB = w.b(this.id.hashCode() * 31, 31, this.backgroundColor);
        a aVar = this.address;
        int iHashCode = (iB + (aVar == null ? 0 : aVar.hashCode())) * 31;
        b bVar = this.headerCta;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        g gVar = this.irctcOrderMetainfo;
        return this.stationList.hashCode() + w.b((iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31, 31, this.viewType);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.backgroundColor;
        a aVar = this.address;
        b bVar = this.headerCta;
        g gVar = this.irctcOrderMetainfo;
        String str3 = this.viewType;
        List<h> list = this.stationList;
        StringBuilder sbW = w.w("IrctcHeaderData(id=", str, ", backgroundColor=", str2, ", address=");
        sbW.append(aVar);
        sbW.append(", headerCta=");
        sbW.append(bVar);
        sbW.append(", irctcOrderMetainfo=");
        sbW.append(gVar);
        sbW.append(", viewType=");
        sbW.append(str3);
        sbW.append(", stationList=");
        return a1.m(sbW, list, ")");
    }
}
