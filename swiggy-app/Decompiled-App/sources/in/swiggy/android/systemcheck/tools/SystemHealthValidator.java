package in.swiggy.android.systemcheck.tools;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0018\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/systemcheck/tools/SystemHealthValidator;", "Lin/swiggy/android/systemcheck/tools/a;", "", "unixSocketCheckEnabled", "checkSystemStatus", "(Z)Z", "detectapktamper"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SystemHealthValidator extends a {
    public final IFeatureFlags b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemHealthValidator(in.swiggy.android.analytics.newrelic.b bVar, IFeatureFlags iFeatureFlags) {
        super(bVar);
        bVar.getClass();
        iFeatureFlags.getClass();
        this.b = iFeatureFlags;
    }

    private final native boolean checkSystemStatus(boolean unixSocketCheckEnabled);

    @Override // in.swiggy.android.systemcheck.tools.a
    public final boolean a() {
        IFeatureFlags iFeatureFlags = this.b;
        boolean zCheckSystemStatus = false;
        try {
            try {
                System.loadLibrary("system-check");
            } catch (UnsatisfiedLinkError e2) {
                w.l("SystemHealthTool", e2);
            }
            try {
                zCheckSystemStatus = checkSystemStatus(j.O(iFeatureFlags.getValue("check_android_comm_route"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && j.O(iFeatureFlags.getValue("xp_initiate_platform_review"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
            } catch (UnsatisfiedLinkError e3) {
                w.l("SystemHealthTool", e3);
            }
            if (zCheckSystemStatus) {
                this.f66133a.a("system_health_monitor", p0.i(new Pair("system_state_health", Boolean.TRUE)));
            }
        } catch (Exception e4) {
            w.l("SystemHealthTool", e4);
        }
        return zCheckSystemStatus;
    }
}
