package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    @SerializedName("icon")
    public String icon;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    public String text;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String title;
}
