package in.swiggy.android.tejas.oldapi.models.help;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    @SerializedName("ackText")
    public String ackText;

    @SerializedName("conversationId")
    public String conversationId;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    public String description;

    @SerializedName("hyperLinkText")
    public String hyperLinkText;

    @SerializedName("hyperLink")
    public String hyperlink;

    @SerializedName("id")
    public String id;

    @SerializedName("isBackupNode")
    public boolean isBackupNode;

    @SerializedName("isLeaf")
    public boolean isLeaf;

    @SerializedName("isResolutionNode")
    public boolean isResolutionNode;

    @SerializedName("layerConversationId")
    public String layerConversationId;

    @SerializedName("options")
    public List<a> options;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String title;

    public class a {
        public static final String TYPE_CALL = "call";
        public static final String TYPE_CHAT = "chat";
        public static final String TYPE_EMAIL = "email";

        @SerializedName("emailId")
        public String emailId;

        @SerializedName("phoneNumber")
        public String phoneNumber;

        @SerializedName("provider")
        public String provider;
        final /* synthetic */ e this$0;

        @SerializedName("type")
        public String type;

        @SerializedName("waitTime")
        public String waitTime;
    }
}
