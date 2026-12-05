package androidx.work.multiprocess;

import android.os.IInterface;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.work.multiprocess.RemoteExecuteKt$execute$1", f = "RemoteExecute.kt", l = {43, 50}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/os/IInterface;", "T", "Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)[B"}, k = 3, mv = {1, 8, 0})
final class RemoteExecuteKt$execute$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super byte[]>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12838a;
    public final /* synthetic */ com.google.common.util.concurrent.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f12839c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteExecuteKt$execute$1(com.google.common.util.concurrent.j jVar, l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f12839c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RemoteExecuteKt$execute$1(this.b, this.f12839c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RemoteExecuteKt$execute$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f12838a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                com.google.common.util.concurrent.j jVar = this.b;
                this.f12838a = 1;
                obj = androidx.concurrent.futures.n.a(jVar, this);
                if (obj == coroutineSingletons) {
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    kotlin.l.b(obj);
                    return obj;
                }
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            IInterface iInterface = (IInterface) obj;
            this.f12838a = 2;
            Serializable serializableB = o.b(iInterface, this.f12839c, this);
            return serializableB == coroutineSingletons ? coroutineSingletons : serializableB;
        } catch (Throwable th) {
            if (!(th instanceof CancellationException)) {
                androidx.work.r.e().d(j.f12866e, "Unable to bind to service", th);
            }
            throw th;
        }
    }
}
