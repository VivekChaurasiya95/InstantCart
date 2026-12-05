package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.tasks.q;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import com.google.android.play.core.install.InstallException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f22623a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f22625d = new Handler(Looper.getMainLooper());

    public e(j jVar, c cVar, Context context) {
        this.f22623a = jVar;
        this.b = cVar;
        this.f22624c = context;
    }

    public final q a() {
        String packageName = this.f22624c.getPackageName();
        j jVar = this.f22623a;
        com.google.android.play.core.appupdate.internal.q qVar = jVar.f22663a;
        if (qVar == null) {
            com.google.android.play.core.appupdate.internal.l lVar = j.f22661e;
            Object[] objArr = {-9};
            lVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                LogInstrumentation.e("PlayCore", com.google.android.play.core.appupdate.internal.l.f(lVar.b, "onError(%d)", objArr));
            }
            return com.bumptech.glide.d.I(new InstallException(-9));
        }
        j.f22661e.d("requestUpdateInfo(%s)", packageName);
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
        f fVar = new f(jVar, iVar, packageName, iVar);
        qVar.a().post(new f(qVar, fVar.b(), iVar, fVar, 2));
        return iVar.f21802a;
    }

    public final void b(a aVar, Activity activity, m mVar) {
        if (aVar == null || activity == null || aVar.e()) {
            com.bumptech.glide.d.I(new InstallException(-4));
            return;
        }
        if (!aVar.b(mVar)) {
            com.bumptech.glide.d.I(new InstallException(-6));
            return;
        }
        aVar.d();
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", aVar.c(mVar));
        intent.putExtra("result_receiver", new zze(this.f22625d, new com.google.android.gms.tasks.i()));
        activity.startActivity(intent);
    }
}
