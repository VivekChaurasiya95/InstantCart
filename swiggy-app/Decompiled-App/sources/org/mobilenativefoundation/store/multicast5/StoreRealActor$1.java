package org.mobilenativefoundation.store.multicast5;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.multicast5.StoreRealActor$1", f = "StoreRealActor.kt", l = {42, SkeinParameters.PARAM_TYPE_MESSAGE}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlinx/coroutines/channels/e;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/d0;Lkotlinx/coroutines/channels/e;)V"}, k = 3, mv = {2, 0, 0})
final class StoreRealActor$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90469a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f90470c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreRealActor$1(m mVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f90470c = mVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StoreRealActor$1 storeRealActor$1 = new StoreRealActor$1(this.f90470c, (kotlin.coroutines.d) obj3);
        storeRealActor$1.b = (kotlinx.coroutines.channels.e) obj2;
        return storeRealActor$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0012, B:18:0x0033, B:22:0x0041, B:24:0x0049, B:26:0x0051, B:27:0x0055, B:14:0x0024, B:17:0x002f), top: B:34:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0012, B:18:0x0033, B:22:0x0041, B:24:0x0049, B:26:0x0051, B:27:0x0055, B:14:0x0024, B:17:0x002f), top: B:34:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0055 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0012, B:18:0x0033, B:22:0x0041, B:24:0x0049, B:26:0x0051, B:27:0x0055, B:14:0x0024, B:17:0x002f), top: B:34:0x0008 }] */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        if (r4.g(r8, r7) == r0) goto L29;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x005d -> B:8:0x0015). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.channels.a it;
        kotlinx.coroutines.channels.a aVar;
        Object objC;
        Object objB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90469a;
        m mVar = this.f90470c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                it = ((kotlinx.coroutines.channels.e) this.b).iterator();
                this.b = it;
                this.f90469a = 1;
                objB = it.b(this);
                if (objB == coroutineSingletons) {
                    aVar = it;
                    obj = objB;
                    if (((Boolean) obj).booleanValue()) {
                        objC = aVar.c();
                        if (objC == m.f90488j) {
                            m.a(mVar);
                        } else {
                            this.b = aVar;
                            this.f90469a = 2;
                        }
                    }
                    m.a(mVar);
                    return Unit.f87273a;
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                aVar = (kotlinx.coroutines.channels.a) this.b;
                kotlin.l.b(obj);
                if (((Boolean) obj).booleanValue()) {
                    objC = aVar.c();
                    if (objC == m.f90488j) {
                        m.a(mVar);
                    } else {
                        this.b = aVar;
                        this.f90469a = 2;
                    }
                }
                m.a(mVar);
                return Unit.f87273a;
            }
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aVar = (kotlinx.coroutines.channels.a) this.b;
            kotlin.l.b(obj);
            it = aVar;
            this.b = it;
            this.f90469a = 1;
            objB = it.b(this);
            if (objB == coroutineSingletons) {
                aVar = it;
                obj = objB;
                if (((Boolean) obj).booleanValue()) {
                    objC = aVar.c();
                    if (objC == m.f90488j) {
                        m.a(mVar);
                    } else {
                        this.b = aVar;
                        this.f90469a = 2;
                    }
                }
                m.a(mVar);
                return Unit.f87273a;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            m.a(mVar);
            throw th;
        }
    }
}
