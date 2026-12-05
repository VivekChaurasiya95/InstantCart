package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/r;", "Lin/swiggy/android/tejas/oldapi/models/cart/n;", "<init>", "()V", "", "subTitle", "Ljava/lang/String;", "getSubTitle", "()Ljava/lang/String;", "subTitleColor", "getSubTitleColor", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "getText", "subtext", "getSubtext", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class r extends n {

    @SerializedName("subtitle")
    private final String subTitle;

    @SerializedName("subtitleColor")
    private final String subTitleColor;

    @SerializedName("subtext")
    private final String subtext;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    @Override // in.swiggy.android.tejas.oldapi.models.cart.n
    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
