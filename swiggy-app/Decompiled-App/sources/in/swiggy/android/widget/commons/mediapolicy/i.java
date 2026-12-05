package in.swiggy.android.widget.commons.mediapolicy;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.k;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69601a;
    public final VideoAutoplayPolicyTelemetry$Surface b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f69602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f69603d;

    public i(in.swiggy.android.analytics.interfaces.a aVar, VideoAutoplayPolicyTelemetry$Surface videoAutoplayPolicyTelemetry$Surface) {
        aVar.getClass();
        videoAutoplayPolicyTelemetry$Surface.getClass();
        this.f69601a = aVar;
        this.b = videoAutoplayPolicyTelemetry$Surface;
        this.f69602c = new AtomicBoolean(false);
        this.f69603d = new AtomicBoolean(false);
    }

    public final void a(boolean z) {
        if (z || !this.f69602c.compareAndSet(false, true)) {
            return;
        }
        b("autoplay_blocked", true);
    }

    public final void b(String str, boolean z) {
        VideoAutoplayPolicyTelemetry$Surface videoAutoplayPolicyTelemetry$Surface = this.b;
        try {
            k kVar = Result.b;
            in.swiggy.android.analytics.gtm.c cVarV = this.f69601a.v(-1, videoAutoplayPolicyTelemetry$Surface.getAnalyticsValue(), "video_autoplay_policy", str, p0.g(new Pair("surface", videoAutoplayPolicyTelemetry$Surface.getAnalyticsValue()), new Pair("media_policy_action", str), new Pair("adaptive_policy_video_enabled", "true"), new Pair("framePerformanceLevel", "LOW")));
            if (cVarV == null) {
                return;
            }
            in.swiggy.android.analytics.interfaces.a aVar = this.f69601a;
            if (z) {
                aVar.a(cVarV);
            } else {
                aVar.d(cVarV);
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }
}
