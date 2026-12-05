package in.swiggy.android.feature.splash.models;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.SplashConfig;
import in.swiggy.android.tejas.oldapi.models.h;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\"\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0003\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/feature/splash/models/a;", "", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/SplashConfig;", "a", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/SplashConfig;", "c", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/SplashConfig;", "splashConfig", "Lin/swiggy/android/tejas/oldapi/models/h;", "b", "Lin/swiggy/android/tejas/oldapi/models/h;", "()Lin/swiggy/android/tejas/oldapi/models/h;", "simpleLocation", "", "I", "()I", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(I)V", "shownCount", "foodcommons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("splashConfig")
    @NotNull
    private final SplashConfig splashConfig;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("simpleLocation")
    private final h simpleLocation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("shownCount")
    private int shownCount;

    public a(SplashConfig splashConfig, h hVar, int i2) {
        this.splashConfig = splashConfig;
        this.simpleLocation = hVar;
        this.shownCount = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getShownCount() {
        return this.shownCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final h getSimpleLocation() {
        return this.simpleLocation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SplashConfig getSplashConfig() {
        return this.splashConfig;
    }

    public final void d(int i2) {
        this.shownCount = i2;
    }
}
