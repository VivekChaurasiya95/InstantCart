package in.swiggy.android.feature.groupcart;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u001b\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/feature/groupcart/d;", "", "", "a", "Z", "getLoggedInCheck", "()Z", "loggedInCheck", "b", "isHomeOrFoodPage", "c", "getHasSplashEnded", "hasSplashEnded", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getTrackCroutonVisibility", "trackCroutonVisibility", "e", "getShowFeedBack", "showFeedBack", "f", "getShowFYI", "showFYI", "", "g", "Ljava/lang/String;", "getSelectedTabHost", "()Ljava/lang/String;", "selectedTabHost", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("loggedInCheck")
    private final boolean loggedInCheck;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("isHomeOrFoodPage")
    private final boolean isHomeOrFoodPage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("hasSplashEnded")
    private final boolean hasSplashEnded;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("trackCroutonVisibility")
    private final boolean trackCroutonVisibility;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("showFeedBack")
    private final boolean showFeedBack;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("showFYI")
    private final boolean showFYI;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("selectedTabHost")
    @NotNull
    private final String selectedTabHost;

    public d(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str) {
        this.loggedInCheck = z;
        this.isHomeOrFoodPage = z2;
        this.hasSplashEnded = z3;
        this.trackCroutonVisibility = z4;
        this.showFeedBack = z5;
        this.showFYI = z6;
        this.selectedTabHost = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.loggedInCheck == dVar.loggedInCheck && this.isHomeOrFoodPage == dVar.isHomeOrFoodPage && this.hasSplashEnded == dVar.hasSplashEnded && this.trackCroutonVisibility == dVar.trackCroutonVisibility && this.showFeedBack == dVar.showFeedBack && this.showFYI == dVar.showFYI && Intrinsics.e(this.selectedTabHost, dVar.selectedTabHost);
    }

    public final int hashCode() {
        return this.selectedTabHost.hashCode() + w.c(w.c(w.c(w.c(w.c(Boolean.hashCode(this.loggedInCheck) * 31, 31, this.isHomeOrFoodPage), 31, this.hasSplashEnded), 31, this.trackCroutonVisibility), 31, this.showFeedBack), 31, this.showFYI);
    }

    public final String toString() {
        boolean z = this.loggedInCheck;
        boolean z2 = this.isHomeOrFoodPage;
        boolean z3 = this.hasSplashEnded;
        boolean z4 = this.trackCroutonVisibility;
        boolean z5 = this.showFeedBack;
        boolean z6 = this.showFYI;
        String str = this.selectedTabHost;
        StringBuilder sbQ = x0.q("VisibilityConditionLogger(loggedInCheck=", ", isHomeOrFoodPage=", ", hasSplashEnded=", z, z2);
        com.airbnb.lottie.compose.a.A(sbQ, z3, ", trackCroutonVisibility=", z4, ", showFeedBack=");
        com.airbnb.lottie.compose.a.A(sbQ, z5, ", showFYI=", z6, ", selectedTabHost=");
        return l.v(sbQ, str, ")");
    }
}
