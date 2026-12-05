package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", l = {169}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DataStoreImpl$updateData$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10246a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f10247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f10248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$updateData$2(k kVar, Function2 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f10247c = kVar;
        this.f10248d = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DataStoreImpl$updateData$2 dataStoreImpl$updateData$2 = new DataStoreImpl$updateData$2(this.f10247c, this.f10248d, dVar);
        dataStoreImpl$updateData$2.b = obj;
        return dataStoreImpl$updateData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataStoreImpl$updateData$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f10246a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        d0 d0Var = (d0) this.b;
        kotlinx.coroutines.t tVar = new kotlinx.coroutines.t();
        k kVar = this.f10247c;
        q qVar = new q(this.f10248d, tVar, kVar.f10312h.r(), d0Var.getCoroutineContext());
        i iVar = kVar.f10316l;
        Object objG = ((kotlinx.coroutines.channels.b) iVar.f10303c).g(qVar);
        if (objG instanceof kotlinx.coroutines.channels.f) {
            Throwable thA = kotlinx.coroutines.channels.h.a(objG);
            if (thA == null) {
                throw new ClosedSendChannelException("Channel was closed normally");
            }
            throw thA;
        }
        if (objG instanceof kotlinx.coroutines.channels.g) {
            defpackage.e.f("Check failed.");
            return null;
        }
        if (((AtomicInteger) ((androidx.appcompat.app.v) iVar.f10304d).b).getAndIncrement() == 0) {
            kotlinx.coroutines.n.w((d0) iVar.f10302a, null, null, new SimpleActor$offer$2(iVar, null), 3);
        }
        this.f10246a = 1;
        Object objW = tVar.w(this);
        return objW == coroutineSingletons ? coroutineSingletons : objW;
    }
}
