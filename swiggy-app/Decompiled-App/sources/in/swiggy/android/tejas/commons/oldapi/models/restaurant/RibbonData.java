package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.Serializable;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class RibbonData implements Serializable {
    public static final int BOTTOM_DECOR_MODE_CORNER = 1000;
    public static final int BOTTOM_DECOR_MODE_MIDDLE = 2000;
    public static final int CONTENT_MODE_IMAGE = 1005;
    public static final int CONTENT_MODE_TEXT = 1004;
    public static final int DISPLAY_MODE_CENTER = 3;
    public static final int DISPLAY_MODE_LEFT = 1;
    public static final int DISPLAY_MODE_NO_BOTTOM_DECOR = 100;
    public static final int DISPLAY_MODE_RIGHT = 2;

    @SerializedName("topBackgroundColor")
    public String mBackgroundColor;

    @SerializedName("imageId")
    public String mImageId;

    @SerializedName("bottomBackgroundColor")
    public String mTailBackgroundColor;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    public String mText;

    @SerializedName("textColor")
    public String mTextColorHex;
    private int displayMode = 1;
    private int contentMode = CONTENT_MODE_TEXT;
    private int bottomDecorMode = 1000;

    public final void a() {
        this.bottomDecorMode = 2000;
    }

    public final void b() {
        this.contentMode = CONTENT_MODE_TEXT;
    }

    public final void c(int i2) {
        this.displayMode = i2;
    }

    public final String toString() {
        return m.t().c(this);
    }
}
