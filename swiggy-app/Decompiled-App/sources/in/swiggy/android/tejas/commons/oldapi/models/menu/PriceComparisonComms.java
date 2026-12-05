package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonComms;", "Ljava/io/Serializable;", "<init>", "()V", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonCommsItem;", "data", "Ljava/util/ArrayList;", "a", "()Ljava/util/ArrayList;", "setData", "(Ljava/util/ArrayList;)V", "", "isAnimationEnabled", "Z", "b", "()Z", "c", "(Z)V", "", "lottieText", "Ljava/lang/String;", "getLottieText", "()Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/lang/String;)V", "showReinforcementLottie", "getShowReinforcementLottie", "f", "", "savings", "D", "getSavings", "()D", "e", "(D)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PriceComparisonComms implements Serializable {
    private boolean isAnimationEnabled;
    private double savings;
    private boolean showReinforcementLottie;

    @NotNull
    private ArrayList<PriceComparisonCommsItem> data = new ArrayList<>();

    @NotNull
    private String lottieText = "";

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ArrayList getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsAnimationEnabled() {
        return this.isAnimationEnabled;
    }

    public final void c(boolean z) {
        this.isAnimationEnabled = z;
    }

    public final void d(String str) {
        str.getClass();
        this.lottieText = str;
    }

    public final void e(double d2) {
        this.savings = d2;
    }

    public final void f(boolean z) {
        this.showReinforcementLottie = z;
    }
}
