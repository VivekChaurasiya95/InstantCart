package in.swiggy.android.tejas.commons.feature.referral.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "", "<init>", "()V", "type", "", "getType", "()Ljava/lang/String;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ContactSynWidget {

    @NotNull
    public static final String COMPACT_TRACKER = "COMPACT_TRACKER";

    @NotNull
    public static final String ERROR = "ERROR";

    @NotNull
    public static final String FAQ = "FAQ";

    @NotNull
    public static final String INFO_TEXT = "INFO_TEXT";

    @NotNull
    public static final String INVITE_TYPE_1 = "INVITE_TYPE_1";

    @NotNull
    public static final String INVITE_TYPE_2 = "INVITE_TYPE_2";

    @NotNull
    public static final String INVITE_TYPE_3 = "INVITE_TYPE_3";

    @NotNull
    public static final String MASTHEAD = "MASTHEAD";

    @NotNull
    public static final String MEDIA = "MEDIA";

    @NotNull
    public static final String PAGE_CONFIGS = "PAGE_CONFIGS";

    @NotNull
    public static final String SWIGGY_MONEY = "SWIGGY_MONEY";

    @NotNull
    public static final String TRACKER = "TRACKER";

    @NotNull
    public abstract String getType();
}
