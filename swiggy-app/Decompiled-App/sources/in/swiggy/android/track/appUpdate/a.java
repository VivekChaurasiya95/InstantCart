package in.swiggy.android.track.appUpdate;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.google.android.play.core.appupdate.b;
import in.swiggy.android.config.c;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.track.v4.fragment.j;
import kotlin.time.DurationUnit;
import kotlin.time.e;
import kotlin.time.f;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f66255i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f66256a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f66257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f66258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f66259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f66260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0 f66261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u1 f66262h;

    static {
        e eVar = f.b;
        f66255i = b.J0(3, DurationUnit.SECONDS);
    }

    public a(Context context, dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, in.swiggy.android.navigation.a aVar5, LifecycleCoroutineScope lifecycleCoroutineScope) {
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        lifecycleCoroutineScope.getClass();
        this.f66256a = context;
        this.b = aVar;
        this.f66257c = aVar2;
        this.f66258d = aVar3;
        this.f66259e = aVar4;
        this.f66260f = aVar5;
        this.f66261g = lifecycleCoroutineScope;
    }

    public final void a(j jVar) {
        in.swiggy.android.navigation.a aVar = this.f66260f;
        if (in.swiggy.android.discovery.utils.b.b(aVar.f60186g, true, aVar.f60190k, ((d) aVar.f60192m).a()) && ((c) ((in.swiggy.android.config.d) this.f66257c.get()).f39048a).a("android_in_app_update", false)) {
            u1 u1Var = this.f66262h;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.f66262h = n.w(this.f66261g, null, null, new TrackAppUpdateManager$checkForAppUpdate$1(this, jVar, null), 3);
        }
    }

    public final void b(int i2) {
        if (i2 == 1 || i2 == 2) {
            in.swiggy.android.constants.f.f39055c = true;
        } else {
            if (i2 != 11) {
                return;
            }
            in.swiggy.android.constants.f.f39055c = false;
            in.swiggy.android.constants.f.b = true;
            n.w(this.f66261g, null, null, new TrackAppUpdateManager$onUpdateDownloaded$1(this, null), 3);
        }
    }
}
