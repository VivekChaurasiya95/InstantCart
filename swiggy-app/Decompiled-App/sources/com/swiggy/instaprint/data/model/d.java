package com.swiggy.instaprint.data.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.juspay.airborne.ota.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0016\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b¨\u0006 "}, d2 = {"Lcom/swiggy/instaprint/data/model/d;", "", "Lcom/swiggy/instaprint/data/model/b;", "a", "Lcom/swiggy/instaprint/data/model/b;", "getInstaprintPrintPreview", "()Lcom/swiggy/instaprint/data/model/b;", "instaprintPrintPreview", "", "b", "D", "getLat", "()D", "lat", "c", "getLng", "lng", "", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "I", "getOffset", "()I", "offset", "", "e", "Ljava/lang/String;", "getPageName", "()Ljava/lang/String;", "pageName", "f", "getPodId", "podId", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("instaprint_print_preview")
    @NotNull
    private final b instaprintPrintPreview;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("lat")
    private final double lat;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("lng")
    private final double lng;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("offset")
    private final int offset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("page_name")
    @NotNull
    private final String pageName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("pod_id")
    @NotNull
    private final String podId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.instaprintPrintPreview, dVar.instaprintPrintPreview) && Double.compare(this.lat, dVar.lat) == 0 && Double.compare(this.lng, dVar.lng) == 0 && this.offset == dVar.offset && Intrinsics.e(this.pageName, dVar.pageName) && Intrinsics.e(this.podId, dVar.podId);
    }

    public final int hashCode() {
        return this.podId.hashCode() + w.b(l.b(this.offset, a1.b(this.lng, a1.b(this.lat, this.instaprintPrintPreview.hashCode() * 31, 31), 31), 31), 31, this.pageName);
    }

    public final String toString() {
        b bVar = this.instaprintPrintPreview;
        double d2 = this.lat;
        double d3 = this.lng;
        int i2 = this.offset;
        String str = this.pageName;
        String str2 = this.podId;
        StringBuilder sb = new StringBuilder("PrintPreviewRequest(instaprintPrintPreview=");
        sb.append(bVar);
        sb.append(", lat=");
        sb.append(d2);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sb, ", lng=", d3, ", offset=");
        androidx.compose.ui.unit.a.x(sb, i2, ", pageName=", str, ", podId=");
        return l.v(sb, str2, ")");
    }
}
