package in.swiggy.android.tejas.commons.home.model.multicreative;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/home/model/multicreative/CallOut;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textColor", "type", "Lin/swiggy/android/tejas/commons/home/model/multicreative/CallOutType;", "backgroundGradient", "Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/home/model/multicreative/CallOutType;Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;)V", "getText", "()Ljava/lang/String;", "getTextColor", "getType", "()Lin/swiggy/android/tejas/commons/home/model/multicreative/CallOutType;", "getBackgroundGradient", "()Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CallOut {

    @NotNull
    private final LeftToRightLinearGradient backgroundGradient;

    @NotNull
    private final String text;

    @NotNull
    private final String textColor;

    @NotNull
    private final CallOutType type;

    public CallOut(@NotNull String str, @NotNull String str2, @NotNull CallOutType callOutType, @NotNull LeftToRightLinearGradient leftToRightLinearGradient) {
        str.getClass();
        str2.getClass();
        callOutType.getClass();
        leftToRightLinearGradient.getClass();
        this.text = str;
        this.textColor = str2;
        this.type = callOutType;
        this.backgroundGradient = leftToRightLinearGradient;
    }

    @NotNull
    public final LeftToRightLinearGradient getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final CallOutType getType() {
        return this.type;
    }
}
