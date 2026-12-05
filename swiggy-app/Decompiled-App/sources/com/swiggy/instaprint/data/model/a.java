package com.swiggy.instaprint.data.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.juspay.airborne.ota.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/swiggy/instaprint/data/model/a;", "", "", "a", "Ljava/lang/String;", "getDocId", "()Ljava/lang/String;", "docId", "b", "getName", "name", "", "c", "I", "getPageCount", "()I", "pageCount", "Lcom/swiggy/instaprint/data/model/c;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lcom/swiggy/instaprint/data/model/c;", "getConfiguration", "()Lcom/swiggy/instaprint/data/model/c;", CLConstants.INPUT_CONFIGURATION, Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("docId")
    @NotNull
    private final String docId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("name")
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("pageCount")
    private final int pageCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CLConstants.INPUT_CONFIGURATION)
    @NotNull
    private final c configuration;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.docId, aVar.docId) && Intrinsics.e(this.name, aVar.name) && this.pageCount == aVar.pageCount && Intrinsics.e(this.configuration, aVar.configuration);
    }

    public final int hashCode() {
        return this.configuration.hashCode() + l.b(this.pageCount, w.b(this.docId.hashCode() * 31, 31, this.name), 31);
    }

    public final String toString() {
        String str = this.docId;
        String str2 = this.name;
        int i2 = this.pageCount;
        c cVar = this.configuration;
        StringBuilder sbW = w.w("Document(docId=", str, ", name=", str2, ", pageCount=");
        sbW.append(i2);
        sbW.append(", configuration=");
        sbW.append(cVar);
        sbW.append(")");
        return sbW.toString();
    }
}
