package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.tasks.i;
import com.google.android.play.core.review.internal.j;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.google.android.play.core.review.internal.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.b f22723a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f22724c;

    public c(d dVar, i iVar) {
        androidx.camera.camera2.internal.compat.workaround.b bVar = new androidx.camera.camera2.internal.compat.workaround.b("OnRequestInstallCallback", 3);
        this.f22724c = dVar;
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
        this.f22723a = bVar;
        this.b = iVar;
    }

    public final void d(Bundle bundle) {
        j jVar = this.f22724c.f22726a;
        int i2 = 0;
        if (jVar != null) {
            i iVar = this.b;
            synchronized (jVar.f22740f) {
                jVar.f22739e.remove(iVar);
            }
            synchronized (jVar.f22740f) {
                try {
                    if (jVar.f22745k.get() <= 0 || jVar.f22745k.decrementAndGet() <= 0) {
                        jVar.a().post(new com.google.android.play.core.review.internal.i(jVar, i2));
                    } else {
                        jVar.b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f22723a.d("onGetLaunchReviewFlowInfo", new Object[0]);
        this.b.d(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
