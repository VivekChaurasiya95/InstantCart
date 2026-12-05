package com.swiggy.instaprint.data.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.juspay.airborne.ota.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/swiggy/instaprint/data/model/c;", "", "", "a", "I", "getCopies", "()I", "copies", "", "b", "Ljava/util/List;", "getPageNumbers", "()Ljava/util/List;", "pageNumbers", "", "c", "Ljava/lang/String;", "getOrientation", "()Ljava/lang/String;", "orientation", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getPrintColor", "printColor", "e", "getPrintSides", "printSides", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("copies")
    private final int copies;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("pageNumbers")
    @NotNull
    private final List<Integer> pageNumbers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("orientation")
    @NotNull
    private final String orientation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("printColor")
    @NotNull
    private final String printColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("printBothSides")
    @NotNull
    private final String printSides;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.copies == cVar.copies && Intrinsics.e(this.pageNumbers, cVar.pageNumbers) && Intrinsics.e(this.orientation, cVar.orientation) && Intrinsics.e(this.printColor, cVar.printColor) && Intrinsics.e(this.printSides, cVar.printSides);
    }

    public final int hashCode() {
        return this.printSides.hashCode() + w.b(w.b(l.d(Integer.hashCode(this.copies) * 31, 31, this.pageNumbers), 31, this.orientation), 31, this.printColor);
    }

    public final String toString() {
        int i2 = this.copies;
        List<Integer> list = this.pageNumbers;
        String str = this.orientation;
        String str2 = this.printColor;
        String str3 = this.printSides;
        StringBuilder sb = new StringBuilder("PrintConfiguration(copies=");
        sb.append(i2);
        sb.append(", pageNumbers=");
        sb.append(list);
        sb.append(", orientation=");
        androidx.compose.ui.unit.a.z(sb, str, ", printColor=", str2, ", printSides=");
        return l.v(sb, str3, ")");
    }
}
