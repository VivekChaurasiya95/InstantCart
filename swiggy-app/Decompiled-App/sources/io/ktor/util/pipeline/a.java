package io.ktor.util.pipeline;

import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends d {
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoroutineContext f86282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f86283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86284e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Object obj, List list, Object obj2, CoroutineContext coroutineContext) {
        super(obj);
        obj.getClass();
        list.getClass();
        obj2.getClass();
        this.b = list;
        this.f86282c = coroutineContext;
        this.f86283d = obj2;
    }

    @Override // io.ktor.util.pipeline.d
    public final Object a(Object obj, ContinuationImpl continuationImpl) {
        this.f86284e = 0;
        obj.getClass();
        this.f86283d = obj;
        return c(continuationImpl);
    }

    @Override // io.ktor.util.pipeline.d
    public final Object b() {
        return this.f86283d;
    }

    @Override // io.ktor.util.pipeline.d
    public final Object c(kotlin.coroutines.d dVar) {
        int i2 = this.f86284e;
        if (i2 < 0) {
            return this.f86283d;
        }
        if (i2 < this.b.size()) {
            return e(dVar);
        }
        this.f86284e = -1;
        return this.f86283d;
    }

    @Override // io.ktor.util.pipeline.d
    public final Object d(Object obj, kotlin.coroutines.d dVar) {
        obj.getClass();
        this.f86283d = obj;
        return c(dVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(kotlin.coroutines.d dVar) {
        DebugPipelineContext$proceedLoop$1 debugPipelineContext$proceedLoop$1;
        kotlin.jvm.functions.c cVar;
        Object obj;
        if (dVar instanceof DebugPipelineContext$proceedLoop$1) {
            debugPipelineContext$proceedLoop$1 = (DebugPipelineContext$proceedLoop$1) dVar;
            int i2 = debugPipelineContext$proceedLoop$1.f86281c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                debugPipelineContext$proceedLoop$1.f86281c = i2 - Integer.MIN_VALUE;
            } else {
                debugPipelineContext$proceedLoop$1 = new DebugPipelineContext$proceedLoop$1(this, dVar);
            }
        } else {
            debugPipelineContext$proceedLoop$1 = new DebugPipelineContext$proceedLoop$1(this, dVar);
        }
        Object obj2 = debugPipelineContext$proceedLoop$1.f86280a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = debugPipelineContext$proceedLoop$1.f86281c;
        if (i3 != 0 && i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj2);
        do {
            int i4 = this.f86284e;
            if (i4 != -1) {
                List list = this.b;
                if (i4 >= list.size()) {
                    this.f86284e = -1;
                } else {
                    cVar = (kotlin.jvm.functions.c) list.get(i4);
                    this.f86284e = i4 + 1;
                    obj = this.f86283d;
                    debugPipelineContext$proceedLoop$1.f86281c = 1;
                }
            }
            return this.f86283d;
        } while (cVar.invoke(this, obj, debugPipelineContext$proceedLoop$1) != coroutineSingletons);
        return coroutineSingletons;
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.f86282c;
    }
}
