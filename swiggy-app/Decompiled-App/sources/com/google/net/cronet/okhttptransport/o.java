package com.google.net.cronet.okhttptransport;

import com.google.android.gms.measurement.internal.v;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.chromium.net.CronetEngine;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CronetEngine f23486a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f23487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mndutils.m f23488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f23489e;

    public o(CronetEngine cronetEngine, ExecutorService executorService, in.swiggy.android.mndutils.m mVar, p pVar, v vVar) {
        this.f23486a = cronetEngine;
        this.b = executorService;
        this.f23488d = mVar;
        this.f23487c = pVar;
        this.f23489e = vVar;
    }
}
