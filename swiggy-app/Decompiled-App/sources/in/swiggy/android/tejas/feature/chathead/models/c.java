package in.swiggy.android.tejas.feature.chathead.models;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/feature/chathead/models/c;", "", "", "id", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "read", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "g", "(Ljava/lang/Boolean;)V", "type", "e", "avatarUrl", "a", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setText", "(Ljava/lang/String;)V", "", "lastReadAt", "Ljava/lang/Long;", "getLastReadAt", "()Ljava/lang/Long;", "createdAt", "getCreatedAt", "updatedAt", "f", "h", "(Ljava/lang/Long;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("id")
    private final String id = null;

    @SerializedName("read")
    private Boolean read = null;

    @SerializedName("type")
    private final String type = null;

    @SerializedName("avatarUrl")
    private final String avatarUrl = null;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private String text = null;

    @SerializedName("lastReadAt")
    private final Long lastReadAt = 0L;

    @SerializedName("createdAt")
    private final Long createdAt = 0L;

    @SerializedName("updatedAt")
    private Long updatedAt = 0L;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getRead() {
        return this.read;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.id, cVar.id) && Intrinsics.e(this.read, cVar.read) && Intrinsics.e(this.type, cVar.type) && Intrinsics.e(this.avatarUrl, cVar.avatarUrl) && Intrinsics.e(this.text, cVar.text) && Intrinsics.e(this.lastReadAt, cVar.lastReadAt) && Intrinsics.e(this.createdAt, cVar.createdAt) && Intrinsics.e(this.updatedAt, cVar.updatedAt);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public final void g(Boolean bool) {
        this.read = bool;
    }

    public final void h(Long l2) {
        this.updatedAt = l2;
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.read;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.avatarUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.text;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l2 = this.lastReadAt;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.createdAt;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.updatedAt;
        return iHashCode7 + (l4 != null ? l4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        Boolean bool = this.read;
        String str2 = this.type;
        String str3 = this.avatarUrl;
        String str4 = this.text;
        Long l2 = this.lastReadAt;
        Long l3 = this.createdAt;
        Long l4 = this.updatedAt;
        StringBuilder sb = new StringBuilder("Conversations(id=");
        sb.append(str);
        sb.append(", read=");
        sb.append(bool);
        sb.append(", type=");
        androidx.compose.ui.unit.a.z(sb, str2, ", avatarUrl=", str3, ", text=");
        sb.append(str4);
        sb.append(", lastReadAt=");
        sb.append(l2);
        sb.append(", createdAt=");
        sb.append(l3);
        sb.append(", updatedAt=");
        sb.append(l4);
        sb.append(")");
        return sb.toString();
    }
}
