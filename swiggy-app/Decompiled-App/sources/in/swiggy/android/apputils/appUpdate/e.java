package in.swiggy.android.apputils.appUpdate;

import android.app.Activity;
import android.util.Log;
import androidx.compose.foundation.lazy.b0;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.q;
import com.google.android.play.core.appupdate.f;
import com.google.android.play.core.appupdate.internal.l;
import com.google.android.play.core.install.InstallException;
import com.google.android.play.core.install.zza;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.utils.w;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.google.android.play.core.listener.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.moengage.core.internal.repository.e f30281e = new com.moengage.core.internal.repository.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f30282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile e f30283g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.core.appupdate.e f30284a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f30285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f30286d;

    public e(com.google.android.play.core.appupdate.e eVar, in.swiggy.android.analytics.interfaces.a aVar) {
        this.f30284a = eVar;
        this.b = aVar;
        j0 j0VarB = k.b(1, 0, null, 6);
        this.f30285c = j0VarB;
        this.f30286d = i.c(j0VarB);
    }

    @Override // com.google.android.play.core.listener.a
    public final void a(Object obj) {
        zza zzaVar = (zza) obj;
        w.e("SwiggyAppUpdateManagerV2", "onStateUpdate: " + zzaVar.a());
        this.f30285c.a(new a(zzaVar));
        int iA = zzaVar.a();
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (iA == 3) {
            aVar.a(aVar.t("ux4-home-page", "impression-app-update-installed", String.valueOf(1895), 9999));
        } else {
            if (iA != 11) {
                return;
            }
            aVar.a(aVar.t("ux4-home-page", "impression-app-update-downloaded", String.valueOf(1895), 9999));
        }
    }

    public final void b() {
        q qVarA = this.f30284a.a();
        com.google.firebase.crashlytics.internal.concurrency.b bVar = new com.google.firebase.crashlytics.internal.concurrency.b(new coil3.disk.a(this, 20), 24);
        qVarA.getClass();
        qVarA.h(j.f21803a, bVar);
        qVarA.d(new com.google.firebase.crashlytics.internal.concurrency.b(this, 25));
    }

    public final void c() {
        q qVarI;
        com.google.android.play.core.appupdate.e eVar = this.f30284a;
        com.google.android.play.core.appupdate.j jVar = eVar.f22623a;
        String packageName = eVar.f22624c.getPackageName();
        com.google.android.play.core.appupdate.internal.q qVar = jVar.f22663a;
        if (qVar == null) {
            l lVar = com.google.android.play.core.appupdate.j.f22661e;
            Object[] objArr = {-9};
            lVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                LogInstrumentation.e("PlayCore", l.f(lVar.b, "onError(%d)", objArr));
            }
            qVarI = com.bumptech.glide.d.I(new InstallException(-9));
        } else {
            com.google.android.play.core.appupdate.j.f22661e.d("completeUpdate(%s)", packageName);
            com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
            f fVar = new f(jVar, iVar, iVar, packageName, 1);
            qVar.a().post(new f(qVar, fVar.b(), iVar, fVar, 2));
            qVarI = iVar.f21802a;
        }
        com.google.firebase.crashlytics.internal.concurrency.b bVar = new com.google.firebase.crashlytics.internal.concurrency.b(new in.swiggy.android.analytics.thirdparty.moengage.a(11), 21);
        qVarI.getClass();
        qVarI.h(j.f21803a, bVar);
        qVarI.d(new com.squareup.wire.a(5));
    }

    public final void d(Activity activity, int i2) {
        activity.getClass();
        this.f30284a.a().g(new com.google.firebase.crashlytics.internal.concurrency.b(new b0(this, activity, i2), 22));
    }
}
