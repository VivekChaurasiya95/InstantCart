package in.org.npci.commonlibrary;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;

/* JADX INFO: loaded from: classes5.dex */
public enum d {
    KEY_CODE_EMPTY(1001, "Your organization key is empty. Please provide a organization key."),
    KEY_CODE_INVALID(1002, "Your organization key is invalid. Please contact your system administrator or UPI support team."),
    PUBLICKEY_NOT_FOUND(1003, "Public key file not found please contact your system administrator UPI support team"),
    PARSER_MISCONFIG(RibbonData.CONTENT_MODE_TEXT, "XML Parser configuration error.Keys.xml may not be formatted correctly."),
    XML_PATH_ERROR(RibbonData.CONTENT_MODE_IMAGE, "XML File is not found or cannot be read."),
    KEYS_NOT_VALID(1006, "Keys are not valid. Please contact your system administrator UPI support team"),
    UNKNOWN_ERROR(1007, "Unknown error occurred."),
    TRUST_NOT_VALID(1008, "Trust is not valid");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f27788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f27789j;

    d(int i2, String str) {
        this.f27788i = i2;
        this.f27789j = str;
    }

    public String a() {
        return this.f27789j;
    }

    public int b() {
        return this.f27788i;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f27788i + ComposeSessionReplayConstants.Formats.COLON_SPACE + this.f27789j;
    }
}
