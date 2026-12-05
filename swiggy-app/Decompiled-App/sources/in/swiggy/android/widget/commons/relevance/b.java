package in.swiggy.android.widget.commons.relevance;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f69622a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f69623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f69624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f69625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f69626f;

    public b(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f69622a = iFeatureFlags;
        this.b = j.S(j.S(3, LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), iFeatureFlags.getValue("similar_rest_unique_count"));
        this.f69625e = new HashMap();
        this.f69626f = new HashMap();
    }

    public final void a() {
        this.f69625e.clear();
        this.f69623c = 0;
    }
}
