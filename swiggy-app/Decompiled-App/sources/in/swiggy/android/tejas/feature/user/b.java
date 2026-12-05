package in.swiggy.android.tejas.feature.user;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/user/b;", "", "Lin/swiggy/android/tejas/feature/user/CommunicationChannelPreference;", "whatsapp", "Lin/swiggy/android/tejas/feature/user/CommunicationChannelPreference;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/feature/user/CommunicationChannelPreference;", "mail", "a", "pn", "b", "sms", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("mail")
    @NotNull
    private final CommunicationChannelPreference mail;

    @SerializedName("pn")
    @NotNull
    private final CommunicationChannelPreference pn;

    @SerializedName("sms")
    @NotNull
    private final CommunicationChannelPreference sms;

    @SerializedName("whatsapp")
    @NotNull
    private final CommunicationChannelPreference whatsapp;

    public b(CommunicationChannelPreference communicationChannelPreference, CommunicationChannelPreference communicationChannelPreference2, CommunicationChannelPreference communicationChannelPreference3, CommunicationChannelPreference communicationChannelPreference4) {
        this.whatsapp = communicationChannelPreference;
        this.mail = communicationChannelPreference2;
        this.pn = communicationChannelPreference3;
        this.sms = communicationChannelPreference4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CommunicationChannelPreference getMail() {
        return this.mail;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CommunicationChannelPreference getPn() {
        return this.pn;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CommunicationChannelPreference getSms() {
        return this.sms;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final CommunicationChannelPreference getWhatsapp() {
        return this.whatsapp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.whatsapp, bVar.whatsapp) && Intrinsics.e(this.mail, bVar.mail) && Intrinsics.e(this.pn, bVar.pn) && Intrinsics.e(this.sms, bVar.sms);
    }

    public final int hashCode() {
        return this.sms.hashCode() + ((this.pn.hashCode() + ((this.mail.hashCode() + (this.whatsapp.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CommunicationChannels(whatsapp=" + this.whatsapp + ", mail=" + this.mail + ", pn=" + this.pn + ", sms=" + this.sms + ")";
    }
}
