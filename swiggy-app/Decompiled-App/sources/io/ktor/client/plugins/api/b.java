package io.ktor.client.plugins.api;

import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.client.a f85979a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f85980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.klytics.transformer.b f85981d;

    public b(io.ktor.util.a aVar, io.ktor.client.a aVar2, Object obj) {
        aVar.getClass();
        aVar2.getClass();
        obj.getClass();
        this.f85979a = aVar2;
        this.b = obj;
        this.f85980c = new ArrayList();
        this.f85981d = new in.swiggy.klytics.transformer.b(23);
    }

    public final void a(a aVar, SuspendLambda suspendLambda) {
        this.f85980c.add(new e(aVar, suspendLambda));
    }
}
