package in.swiggy.android.track.v4.usecase.forceRefresh;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import androidx.databinding.ObservableBoolean;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.coroutines.g;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f67336a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f67337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f67338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f67339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f67340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f67341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f67342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f67343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f67344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f67345k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u1 f67346l;

    public b(c0 c0Var, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences) {
        c0Var.getClass();
        iFeatureFlags.getClass();
        sharedPreferences.getClass();
        this.f67336a = c0Var;
        this.b = iFeatureFlags;
        this.f67337c = sharedPreferences;
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        q qVarA = n.a(g.c(w1VarD, d.f88225a));
        this.f67338d = qVarA;
        q0 q0VarA = i.a(Boolean.FALSE);
        this.f67339e = q0VarA;
        this.f67340f = i.d(q0VarA);
        q0 q0VarA2 = i.a(new a(false, a() < j.S(1, iFeatureFlags.getValue("track_force_refresh_freq_cap_key"))));
        this.f67341g = q0VarA2;
        this.f67342h = i.d(q0VarA2);
        this.f67345k = new ObservableBoolean(false);
        this.f67346l = n.w(qVarA, null, null, new TrackForceRefreshUseCase$1(this, null), 3);
    }

    public final int a() {
        Integer num = 0;
        return Integer.valueOf(this.f67337c.getInt("track_force_refresh_ftue_shown_count_key", num.intValue())).intValue();
    }
}
