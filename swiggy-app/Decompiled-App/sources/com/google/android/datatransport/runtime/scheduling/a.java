package com.google.android.datatransport.runtime.scheduling;

import androidx.work.impl.model.z;
import com.google.android.datatransport.runtime.backends.e;
import com.google.android.datatransport.runtime.r;
import com.google.android.datatransport.runtime.scheduling.persistence.j;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f16774f = Logger.getLogger(r.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f16775a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f16776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f16777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f16778e;

    public a(Executor executor, e eVar, z zVar, j jVar, j jVar2) {
        this.b = executor;
        this.f16776c = eVar;
        this.f16775a = zVar;
        this.f16777d = jVar;
        this.f16778e = jVar2;
    }
}
