package in.juspay.airborne;

import android.content.Context;
import androidx.annotation.Keep;
import in.juspay.airborne.ota.ApplicationManager;
import in.juspay.airborne.services.OTAServices;
import in.juspay.airborne.services.Workspace;
import in.juspay.hyper.constants.LogCategory;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0002\u0010\u0010J,\u0010\u0019\u001a\u00020\u001a2\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lin/juspay/airborne/HyperOTAServices;", "", LogCategory.CONTEXT, "Landroid/content/Context;", "workSpacePath", "", "appVersion", "releaseConfigTemplateUrl", "trackerCallback", "Lin/juspay/airborne/TrackerCallback;", "onBootComplete", "Lkotlin/Function1;", "", "useBundledAssets", "", "fromAirborne", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/juspay/airborne/TrackerCallback;Lkotlin/jvm/functions/Function1;ZZ)V", "otaServices", "Lin/juspay/airborne/services/OTAServices;", "getOtaServices", "()Lin/juspay/airborne/services/OTAServices;", "workspace", "Lin/juspay/airborne/services/Workspace;", "getWorkspace", "()Lin/juspay/airborne/services/Workspace;", "createApplicationManager", "Lin/juspay/airborne/ota/ApplicationManager;", "dimensions", "", "metricsEndpoint", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HyperOTAServices {

    @NotNull
    private final Context context;
    private final boolean fromAirborne;
    private final Function1<String, Unit> onBootComplete;

    @NotNull
    private final OTAServices otaServices;

    @NotNull
    private final String releaseConfigTemplateUrl;

    @NotNull
    private final Workspace workspace;

    /* JADX WARN: Multi-variable type inference failed */
    public HyperOTAServices(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull TrackerCallback trackerCallback, Function1<? super String, Unit> function1, boolean z, boolean z2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        trackerCallback.getClass();
        this.context = context;
        this.releaseConfigTemplateUrl = str3;
        this.onBootComplete = function1;
        this.fromAirborne = z2;
        Workspace workspace = new Workspace(context, str, z2);
        this.workspace = workspace;
        this.otaServices = new OTAServices(context, workspace, str2, z, trackerCallback, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApplicationManager createApplicationManager$default(HyperOTAServices hyperOTAServices, Map map, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return hyperOTAServices.createApplicationManager(map, str);
    }

    @Keep
    @NotNull
    public final ApplicationManager createApplicationManager(Map<String, String> dimensions, String metricsEndpoint) {
        return new ApplicationManager(this.context, this.releaseConfigTemplateUrl, this.otaServices, metricsEndpoint, dimensions, this.onBootComplete, this.fromAirborne);
    }

    @NotNull
    public final OTAServices getOtaServices() {
        return this.otaServices;
    }

    @NotNull
    public final Workspace getWorkspace() {
        return this.workspace;
    }

    public /* synthetic */ HyperOTAServices(Context context, String str, String str2, String str3, TrackerCallback trackerCallback, Function1 function1, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, str3, trackerCallback, (i2 & 32) != 0 ? null : function1, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? true : z2);
    }
}
