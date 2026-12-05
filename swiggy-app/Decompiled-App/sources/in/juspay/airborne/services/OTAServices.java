package in.juspay.airborne.services;

import android.content.Context;
import in.juspay.airborne.TrackerCallback;
import in.juspay.hyperutil.constants.LogSubCategory;
import in.juspay.hyperutil.constants.OTAConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0002\u0010\rJ\b\u0010#\u001a\u00020$H\u0002R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lin/juspay/airborne/services/OTAServices;", "", "ctx", "Landroid/content/Context;", "workspace", "Lin/juspay/airborne/services/Workspace;", "cleanUpValue", "", "useBundledAssets", "", "trackerCallback", "Lin/juspay/airborne/TrackerCallback;", "fromAirborne", "(Landroid/content/Context;Lin/juspay/airborne/services/Workspace;Ljava/lang/String;ZLin/juspay/airborne/TrackerCallback;Z)V", "getCleanUpValue", "()Ljava/lang/String;", "clientId", "getClientId", "setClientId", "(Ljava/lang/String;)V", "fileProviderService", "Lin/juspay/airborne/services/FileProviderService;", "getFileProviderService", "()Lin/juspay/airborne/services/FileProviderService;", "getFromAirborne", "()Z", "remoteAssetService", "Lin/juspay/airborne/services/RemoteAssetService;", "getRemoteAssetService", "()Lin/juspay/airborne/services/RemoteAssetService;", "getTrackerCallback", "()Lin/juspay/airborne/TrackerCallback;", "getUseBundledAssets", "getWorkspace", "()Lin/juspay/airborne/services/Workspace;", "firstTimeCleanup", "", "Companion", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OTAServices {

    @NotNull
    public static final String TAG = "OTAServices";

    @NotNull
    private final String cleanUpValue;
    private String clientId;

    @NotNull
    private final Context ctx;

    @NotNull
    private final FileProviderService fileProviderService;
    private final boolean fromAirborne;

    @NotNull
    private final RemoteAssetService remoteAssetService;

    @NotNull
    private final TrackerCallback trackerCallback;
    private final boolean useBundledAssets;

    @NotNull
    private final Workspace workspace;

    public OTAServices(@NotNull Context context, @NotNull Workspace workspace, @NotNull String str, boolean z, @NotNull TrackerCallback trackerCallback, boolean z2) throws JSONException {
        context.getClass();
        workspace.getClass();
        str.getClass();
        trackerCallback.getClass();
        this.ctx = context;
        this.workspace = workspace;
        this.cleanUpValue = str;
        this.useBundledAssets = z;
        this.trackerCallback = trackerCallback;
        this.fromAirborne = z2;
        this.fileProviderService = new FileProviderService(this);
        this.remoteAssetService = new RemoteAssetService(this);
        firstTimeCleanup();
    }

    private final void firstTimeCleanup() throws JSONException {
        if (Intrinsics.e(this.workspace.getFromSharedPreference(OTAConstants.OTA_BUILD_ID, "__failed"), this.cleanUpValue)) {
            return;
        }
        TrackerCallback trackerCallback = this.trackerCallback;
        JSONObject jSONObjectPut = new JSONObject().put("status", "started");
        jSONObjectPut.getClass();
        trackerCallback.track("lifecycle", LogSubCategory.LifeCycle.HYPER_OTA, "info", "first_time_setup", "started", jSONObjectPut);
        this.workspace.writeToSharedPreference(OTAConstants.OTA_BUILD_ID, this.cleanUpValue);
        this.workspace.removeFromSharedPreference("asset_metadata.json");
        try {
            this.workspace.clean(this.ctx);
            TrackerCallback trackerCallback2 = this.trackerCallback;
            JSONObject jSONObjectPut2 = new JSONObject().put("status", "completed");
            jSONObjectPut2.getClass();
            trackerCallback2.track("lifecycle", LogSubCategory.LifeCycle.HYPER_OTA, "info", "first_time_setup", "completed", jSONObjectPut2);
        } catch (Exception e2) {
            this.trackerCallback.trackAndLogException(TAG, "lifecycle", LogSubCategory.LifeCycle.HYPER_OTA, "first_time_setup", "Exception in firstTimeCleanUp", e2);
        }
    }

    @NotNull
    public final String getCleanUpValue() {
        return this.cleanUpValue;
    }

    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final FileProviderService getFileProviderService() {
        return this.fileProviderService;
    }

    public final boolean getFromAirborne() {
        return this.fromAirborne;
    }

    @NotNull
    public final RemoteAssetService getRemoteAssetService() {
        return this.remoteAssetService;
    }

    @NotNull
    public final TrackerCallback getTrackerCallback() {
        return this.trackerCallback;
    }

    public final boolean getUseBundledAssets() {
        return this.useBundledAssets;
    }

    @NotNull
    public final Workspace getWorkspace() {
        return this.workspace;
    }

    public final void setClientId(String str) {
        this.clientId = str;
    }

    public /* synthetic */ OTAServices(Context context, Workspace workspace, String str, boolean z, TrackerCallback trackerCallback, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, workspace, str, z, trackerCallback, (i2 & 32) != 0 ? true : z2);
    }
}
