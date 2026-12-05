package androidx.room.coroutines;

import androidx.compose.foundation.w;
import androidx.work.impl.WorkDatabase_Impl;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class f implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h f11759a;
    public final /* synthetic */ WorkDatabase_Impl b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f11760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f11761d;

    public f(kotlinx.coroutines.flow.h hVar, WorkDatabase_Impl workDatabase_Impl, boolean z, w wVar) {
        this.f11759a = hVar;
        this.b = workDatabase_Impl;
        this.f11760c = z;
        this.f11761d = wVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r6.emit(r8, r0) == r1) goto L22;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        FlowUtil$createFlow$$inlined$map$1$2$1 flowUtil$createFlow$$inlined$map$1$2$1;
        kotlinx.coroutines.flow.h hVar;
        if (dVar instanceof FlowUtil$createFlow$$inlined$map$1$2$1) {
            flowUtil$createFlow$$inlined$map$1$2$1 = (FlowUtil$createFlow$$inlined$map$1$2$1) dVar;
            int i2 = flowUtil$createFlow$$inlined$map$1$2$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowUtil$createFlow$$inlined$map$1$2$1.b = i2 - Integer.MIN_VALUE;
            } else {
                flowUtil$createFlow$$inlined$map$1$2$1 = new FlowUtil$createFlow$$inlined$map$1$2$1(this, dVar);
            }
        } else {
            flowUtil$createFlow$$inlined$map$1$2$1 = new FlowUtil$createFlow$$inlined$map$1$2$1(this, dVar);
        }
        Object objF = flowUtil$createFlow$$inlined$map$1$2$1.f11708a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flowUtil$createFlow$$inlined$map$1$2$1.b;
        if (i3 != 0) {
            if (i3 == 1) {
                hVar = flowUtil$createFlow$$inlined$map$1$2$1.f11709c;
                kotlin.l.b(objF);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objF);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(objF);
        kotlinx.coroutines.flow.h hVar2 = this.f11759a;
        flowUtil$createFlow$$inlined$map$1$2$1.f11709c = hVar2;
        flowUtil$createFlow$$inlined$map$1$2$1.b = 1;
        objF = androidx.room.util.a.f(this.b, flowUtil$createFlow$$inlined$map$1$2$1, this.f11761d, true, this.f11760c);
        if (objF != coroutineSingletons) {
            hVar = hVar2;
        }
        return coroutineSingletons;
        flowUtil$createFlow$$inlined$map$1$2$1.f11709c = null;
        flowUtil$createFlow$$inlined$map$1$2$1.b = 2;
    }
}
