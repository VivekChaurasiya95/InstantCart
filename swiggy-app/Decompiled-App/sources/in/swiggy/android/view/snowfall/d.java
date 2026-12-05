package in.swiggy.android.view.snowfall;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.b0;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.view.filtergroup.s;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IFeatureFlags f68330a;
    public SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f68331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.apputils.bottombar.d f68332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f68333e = new ObservableBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f68334f = new ObservableBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f68335g = new ObservableBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u1 f68336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f68337i;

    public final ObservableBoolean a() {
        return this.f68334f;
    }

    public final void b() {
        IFeatureFlags iFeatureFlags = this.f68330a;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("snowfall_configs");
        if (value == null) {
            value = "{\"enabled\": \"false\",\"count\": \"6\",\"duration\": \"30\"}";
        }
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f68331c;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        b0 b0Var = new b0(((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a, 11, new s(this, 1));
        p.c(this.f68336h);
        this.f68336h = n.w(in.swiggy.android.commons.utils.f.a(), null, null, new SnowfallHandler$handleSnowFall$1(b0Var, this, value, null), 3);
    }
}
