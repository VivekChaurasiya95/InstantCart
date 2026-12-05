package in.swiggy.android.tejas.commons.cache;

import com.airbnb.lottie.compose.a;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/cache/CacheEvaluateResponseInfo;", "Ljava/io/Serializable;", "", "pageId", "Ljava/lang/String;", "getPageId", "()Ljava/lang/String;", "", "enableCaching", "Z", "b", "()Z", "e", "(Z)V", "performRemoteCaching", "c", "f", "", "byteArray", "[B", "a", "()[B", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "([B)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CacheEvaluateResponseInfo implements Serializable {

    @SerializedName("byteArray")
    private byte[] byteArray;

    @SerializedName("enableCaching")
    private boolean enableCaching = true;

    @SerializedName("pageId")
    @NotNull
    private final String pageId;

    @SerializedName("performRemoteCaching")
    private boolean performRemoteCaching;

    public CacheEvaluateResponseInfo(String str, boolean z, byte[] bArr) {
        this.pageId = str;
        this.performRemoteCaching = z;
        this.byteArray = bArr;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final byte[] getByteArray() {
        return this.byteArray;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEnableCaching() {
        return this.enableCaching;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getPerformRemoteCaching() {
        return this.performRemoteCaching;
    }

    public final void d(byte[] bArr) {
        this.byteArray = bArr;
    }

    public final void e(boolean z) {
        this.enableCaching = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheEvaluateResponseInfo)) {
            return false;
        }
        CacheEvaluateResponseInfo cacheEvaluateResponseInfo = (CacheEvaluateResponseInfo) obj;
        return Intrinsics.e(this.pageId, cacheEvaluateResponseInfo.pageId) && this.enableCaching == cacheEvaluateResponseInfo.enableCaching && this.performRemoteCaching == cacheEvaluateResponseInfo.performRemoteCaching && Intrinsics.e(this.byteArray, cacheEvaluateResponseInfo.byteArray);
    }

    public final void f(boolean z) {
        this.performRemoteCaching = z;
    }

    public final int hashCode() {
        int iC = w.c(w.c(this.pageId.hashCode() * 31, 31, this.enableCaching), 31, this.performRemoteCaching);
        byte[] bArr = this.byteArray;
        return iC + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public final String toString() {
        String str = this.pageId;
        boolean z = this.enableCaching;
        boolean z2 = this.performRemoteCaching;
        String string = Arrays.toString(this.byteArray);
        StringBuilder sbR = a.r("CacheEvaluateResponseInfo(pageId=", str, ", enableCaching=", z, ", performRemoteCaching=");
        sbR.append(z2);
        sbR.append(", byteArray=");
        sbR.append(string);
        sbR.append(")");
        return sbR.toString();
    }
}
