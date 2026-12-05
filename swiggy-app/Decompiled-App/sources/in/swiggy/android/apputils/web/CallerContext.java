package in.swiggy.android.apputils.web;

import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.tejas.feature.home.model.k;
import kotlin.Metadata;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/apputils/web/CallerContext;", "", "", LogCategory.CONTEXT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getContext", "()Ljava/lang/String;", "setContext", "(Ljava/lang/String;)V", "Companion", "in/swiggy/android/apputils/web/a", "NPS", "LAZYPAY", k.OTHER, "WEBLINK", "DELIVERY_INSTRUCTIONS", "SUPER_LANDING", "SUPER_PLAN", "MENU_HYGIENE", "MENU_STORY", "SUPER_TNC", "SWIGGY_PWA", "SWIGGY_PAY", "PAYMENT_HISTORY", "GAMIFICATION", "RESTAURANT_INFO", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum CallerContext {
    NPS("NPS"),
    LAZYPAY("LAZYPAY"),
    OTHER(k.OTHER),
    WEBLINK("WEBLINK"),
    DELIVERY_INSTRUCTIONS("DELIVERY_INSTRUCTIONS"),
    SUPER_LANDING("SUPER_LANDING"),
    SUPER_PLAN("SUPER_PLAN"),
    MENU_HYGIENE("MENU_HYGIENE"),
    MENU_STORY("MENU_STORY"),
    SUPER_TNC("SUPER_TNC"),
    SWIGGY_PWA("SWIGGY_PWA"),
    SWIGGY_PAY("SWIGGY_PAY"),
    PAYMENT_HISTORY("PAYMENT_HISTORY"),
    GAMIFICATION("GAMIFICATION"),
    RESTAURANT_INFO("RESTAURANT_INFO");


    @NotNull
    private String context;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static final a Companion = new a();

    CallerContext(String str) {
        this.context = str;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getContext() {
        return this.context;
    }

    public final void setContext(@NotNull String str) {
        str.getClass();
        this.context = str;
    }
}
