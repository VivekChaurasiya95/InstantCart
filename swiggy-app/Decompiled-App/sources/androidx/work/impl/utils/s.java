package androidx.work.impl.utils;

import android.content.Context;
import androidx.compose.animation.core.j0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.x;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.utils.taskexecutor.a f12771a;
    public final androidx.work.impl.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f12772c;

    static {
        androidx.work.r.g("WMFgUpdater");
    }

    public s(WorkDatabase workDatabase, androidx.work.impl.e eVar, androidx.work.impl.utils.taskexecutor.a aVar) {
        this.b = eVar;
        this.f12771a = aVar;
        this.f12772c = workDatabase.D();
    }

    public final androidx.concurrent.futures.m a(Context context, UUID uuid, androidx.work.j jVar) {
        return com.facebook.appevents.cloudbridge.c.m(((androidx.work.impl.utils.taskexecutor.c) this.f12771a).f12776a, "setForegroundAsync", new j0(this, uuid, jVar, context, 4));
    }
}
