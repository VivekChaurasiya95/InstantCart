package in.swiggy.android.instamart_base.store.data;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0017\u0018R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u0012\u0004\b\f\u0010\b\u001a\u0004\b\u000b\u0010\u0006R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u0012\u0004\b\u0010\u0010\b\u001a\u0004\b\u000f\u0010\u0006R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\u0006¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/instamart_base/store/data/k;", "", "", "a", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText$annotations", "()V", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "b", "getAvailMsg", "getAvailMsg$annotations", "availMsg", "c", "getPrevMovText", "getPrevMovText$annotations", "prevMovText", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getPostMovText", "getPostMovText$annotations", "postMovText", "Companion", "in/swiggy/android/instamart_base/store/data/i", "in/swiggy/android/instamart_base/store/data/j", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class k {

    @NotNull
    public static final j Companion = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("avail_msg")
    private final String availMsg;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("prev_mov_text")
    private final String prevMovText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("post_mov_text")
    private final String postMovText;

    public /* synthetic */ k(int i2, String str, String str2, String str3, String str4) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, i.f54226a.getDescriptor());
            throw null;
        }
        this.text = str;
        this.availMsg = str2;
        this.prevMovText = str3;
        this.postMovText = str4;
    }

    public static final /* synthetic */ void a(k kVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 0, z1Var, kVar.text);
        bVar.i(serialDescriptor, 1, z1Var, kVar.availMsg);
        bVar.i(serialDescriptor, 2, z1Var, kVar.prevMovText);
        bVar.i(serialDescriptor, 3, z1Var, kVar.postMovText);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.text, kVar.text) && Intrinsics.e(this.availMsg, kVar.availMsg) && Intrinsics.e(this.prevMovText, kVar.prevMovText) && Intrinsics.e(this.postMovText, kVar.postMovText);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.availMsg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.prevMovText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.postMovText;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.availMsg;
        return androidx.camera.camera2.internal.l.w(w.w("InclusiveOfferTag(text=", str, ", availMsg=", str2, ", prevMovText="), this.prevMovText, ", postMovText=", this.postMovText, ")");
    }

    public k(String str, String str2, String str3, String str4) {
        this.text = str;
        this.availMsg = str2;
        this.prevMovText = str3;
        this.postMovText = str4;
    }
}
