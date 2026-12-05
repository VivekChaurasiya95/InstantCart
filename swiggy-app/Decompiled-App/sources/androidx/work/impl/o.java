package androidx.work.impl;

import android.content.Context;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements androidx.sqlite.db.c, OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f12696a;

    public /* synthetic */ o(Context context) {
        this.f12696a = context;
    }

    @Override // androidx.sqlite.db.c
    public androidx.sqlite.db.d j(androidx.sqlite.db.b bVar) {
        String str = bVar.b;
        androidx.sqlite.db.a aVar = bVar.f11992c;
        aVar.getClass();
        if (str != null && str.length() != 0) {
            return new androidx.sqlite.db.framework.f(this.f12696a, str, aVar, true, true);
        }
        com.google.gson.internal.c.t("Must set a non-null database name to a configuration that uses the no backup directory.");
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        Context context = this.f12696a;
        task.getClass();
        try {
            com.bumptech.glide.d.o0(task, context);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(17), 4);
            com.bumptech.glide.d.t0(context);
        }
    }
}
