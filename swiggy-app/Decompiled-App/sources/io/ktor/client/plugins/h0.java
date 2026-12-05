package io.ktor.client.plugins;

import io.ktor.util.pipeline.InvalidPhaseException;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 implements io.ktor.client.plugins.api.a, m {
    public static final h0 b = new h0(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h0 f86013c = new h0(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h0 f86014d = new h0(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h0 f86015e = new h0(5);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h0 f86016f = new h0(6);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h0 f86017g = new h0(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86018a;

    public /* synthetic */ h0(int i2) {
        this.f86018a = i2;
    }

    @Override // io.ktor.client.plugins.m
    public Object A(Function1 function1) {
        function1.invoke(new h0(8));
        return new d0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.client.plugins.api.a
    public void a(io.ktor.client.a aVar, SuspendLambda suspendLambda) throws InvalidPhaseException {
        in.swiggy.android.utils.toolargetool.d dVar;
        androidx.camera.camera2.internal.compat.workaround.b bVar;
        switch (this.f86018a) {
            case 1:
                aVar.getClass();
                aVar.f85796g.f(io.ktor.client.statement.b.f86090i, new AfterReceiveHook$install$1((Function2) suspendLambda, null));
                return;
            case 2:
                kotlin.jvm.functions.c cVar = (kotlin.jvm.functions.c) suspendLambda;
                aVar.getClass();
                androidx.camera.camera2.internal.compat.workaround.b bVar2 = new androidx.camera.camera2.internal.compat.workaround.b("ObservableContent", 6, false);
                io.ktor.client.request.e eVar = aVar.f85793d;
                androidx.camera.camera2.internal.compat.workaround.b bVar3 = io.ktor.client.request.e.f86057j;
                ArrayList arrayList = eVar.f86289a;
                bVar3.getClass();
                if (!eVar.e(bVar2)) {
                    int iC = eVar.c(bVar3);
                    if (iC == -1) {
                        throw new InvalidPhaseException("Phase " + bVar3 + " was not registered for this pipeline");
                    }
                    int i2 = iC + 1;
                    int i3 = kotlin.collections.a0.i(arrayList);
                    if (i2 <= i3) {
                        while (true) {
                            Object obj = arrayList.get(i2);
                            io.ktor.util.pipeline.b bVar4 = obj instanceof io.ktor.util.pipeline.b ? (io.ktor.util.pipeline.b) obj : null;
                            if (bVar4 != null && (dVar = bVar4.b) != null) {
                                io.ktor.util.pipeline.f fVar = dVar instanceof io.ktor.util.pipeline.f ? (io.ktor.util.pipeline.f) dVar : null;
                                if (fVar != null && (bVar = fVar.f86294c) != null && bVar == bVar3) {
                                    iC = i2;
                                }
                                if (i2 != i3) {
                                    i2++;
                                }
                            }
                        }
                    }
                    arrayList.add(iC + 1, new io.ktor.util.pipeline.b(bVar2, new io.ktor.util.pipeline.f(bVar3)));
                }
                eVar.f(bVar2, new AfterRenderHook$install$1(cVar, null));
                return;
            case 3:
            default:
                aVar.getClass();
                aVar.f85793d.f(io.ktor.client.request.e.f86054g, new SetupRequestContext$install$1((kotlin.jvm.functions.c) suspendLambda, null));
                return;
            case 4:
                kotlin.jvm.functions.c cVar2 = (kotlin.jvm.functions.c) suspendLambda;
                aVar.getClass();
                androidx.camera.camera2.internal.compat.workaround.b bVar5 = new androidx.camera.camera2.internal.compat.workaround.b("BeforeReceive", 6, false);
                io.ktor.client.statement.b bVar6 = aVar.f85794e;
                androidx.camera.camera2.internal.compat.workaround.b bVar7 = io.ktor.client.statement.b.f86091j;
                bVar6.getClass();
                bVar7.getClass();
                if (!bVar6.e(bVar5)) {
                    int iC2 = bVar6.c(bVar7);
                    if (iC2 == -1) {
                        throw new InvalidPhaseException("Phase " + bVar7 + " was not registered for this pipeline");
                    }
                    bVar6.f86289a.add(iC2, new io.ktor.util.pipeline.b(bVar5, new io.ktor.util.pipeline.g()));
                }
                bVar6.f(bVar5, new ReceiveError$install$1(cVar2, null));
                return;
            case 5:
                aVar.getClass();
                aVar.f85793d.f(io.ktor.client.request.e.f86057j, new RenderRequestHook$install$1((kotlin.jvm.functions.c) suspendLambda, null));
                return;
            case 6:
                aVar.getClass();
                aVar.f85793d.f(io.ktor.client.request.e.f86054g, new RequestError$install$1((kotlin.jvm.functions.c) suspendLambda, null));
                return;
        }
    }

    @Override // io.ktor.client.plugins.m
    public void c(Object obj, io.ktor.client.a aVar) {
        d0 d0Var = (d0) obj;
        d0Var.getClass();
        aVar.getClass();
        aVar.f85793d.f(io.ktor.client.request.e.f86058k, new HttpSend$Plugin$install$1(d0Var, aVar, null));
    }

    @Override // io.ktor.client.plugins.m
    public io.ktor.util.a getKey() {
        return d0.f86002c;
    }
}
