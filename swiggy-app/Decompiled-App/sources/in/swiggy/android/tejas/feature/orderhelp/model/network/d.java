package in.swiggy.android.tejas.feature.orderhelp.model.network;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\"\u0010 \u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR(\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010*\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR$\u0010-\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0004\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\b¨\u00060"}, d2 = {"Lin/swiggy/android/tejas/feature/orderhelp/model/network/d;", "", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", EntityTileTextContainer.TITLE, "getTitle", "setTitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "setDescription", "conversationId", "getConversationId", "setConversationId", "layerConversationId", "getLayerConversationId", "setLayerConversationId", "ackText", "getAckText", "setAckText", "", "isLeaf", "Z", "()Z", "setLeaf", "(Z)V", "isResolutionNode", "setResolutionNode", "isBackupNode", "setBackupNode", "", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/h;", "options", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "setOptions", "(Ljava/util/List;)V", "hyperlink", "getHyperlink", "setHyperlink", "hyperLinkText", "getHyperLinkText", "setHyperLinkText", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("ackText")
    private String ackText;

    @SerializedName("conversationId")
    private String conversationId;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private String description;

    @SerializedName("hyperLinkText")
    private String hyperLinkText;

    @SerializedName("hyperLink")
    private String hyperlink;

    @SerializedName("id")
    private String id;

    @SerializedName("isBackupNode")
    private boolean isBackupNode;

    @SerializedName("isLeaf")
    private boolean isLeaf;

    @SerializedName("isResolutionNode")
    private boolean isResolutionNode;

    @SerializedName("layerConversationId")
    private String layerConversationId;

    @SerializedName("options")
    @NotNull
    private List<h> options;

    @SerializedName(EntityTileTextContainer.TITLE)
    private String title;

    public d() {
        ArrayList arrayList = new ArrayList();
        this.id = null;
        this.title = null;
        this.description = null;
        this.conversationId = null;
        this.layerConversationId = null;
        this.ackText = null;
        this.isLeaf = false;
        this.isResolutionNode = false;
        this.isBackupNode = false;
        this.options = arrayList;
        this.hyperlink = null;
        this.hyperLinkText = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.id, dVar.id) && Intrinsics.e(this.title, dVar.title) && Intrinsics.e(this.description, dVar.description) && Intrinsics.e(this.conversationId, dVar.conversationId) && Intrinsics.e(this.layerConversationId, dVar.layerConversationId) && Intrinsics.e(this.ackText, dVar.ackText) && this.isLeaf == dVar.isLeaf && this.isResolutionNode == dVar.isResolutionNode && this.isBackupNode == dVar.isBackupNode && Intrinsics.e(this.options, dVar.options) && Intrinsics.e(this.hyperlink, dVar.hyperlink) && Intrinsics.e(this.hyperLinkText, dVar.hyperLinkText);
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.conversationId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.layerConversationId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ackText;
        int iD = androidx.camera.camera2.internal.l.d(w.c(w.c(w.c((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.isLeaf), 31, this.isResolutionNode), 31, this.isBackupNode), 31, this.options);
        String str7 = this.hyperlink;
        int iHashCode6 = (iD + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.hyperLinkText;
        return iHashCode6 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.description;
        String str4 = this.conversationId;
        String str5 = this.layerConversationId;
        String str6 = this.ackText;
        boolean z = this.isLeaf;
        boolean z2 = this.isResolutionNode;
        boolean z3 = this.isBackupNode;
        List<h> list = this.options;
        String str7 = this.hyperlink;
        String str8 = this.hyperLinkText;
        StringBuilder sbW = w.w("Issue(id=", str, ", title=", str2, ", description=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", conversationId=", str4, ", layerConversationId=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", ackText=", str6, ", isLeaf=");
        com.airbnb.lottie.compose.a.A(sbW, z, ", isResolutionNode=", z2, ", isBackupNode=");
        com.airbnb.lottie.compose.a.z(sbW, z3, ", options=", list, ", hyperlink=");
        return androidx.camera.camera2.internal.l.w(sbW, str7, ", hyperLinkText=", str8, ")");
    }
}
