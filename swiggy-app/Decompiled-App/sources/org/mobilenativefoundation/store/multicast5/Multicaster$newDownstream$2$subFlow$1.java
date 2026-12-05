package org.mobilenativefoundation.store.multicast5;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.multicast5.Multicaster$newDownstream$2$subFlow$1", f = "Multicaster.kt", l = {PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/coroutines/flow/h;", "Lorg/mobilenativefoundation/store/multicast5/e;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 0, 0})
final class Multicaster$newDownstream$2$subFlow$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90442a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.b f90443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f90444d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Multicaster$newDownstream$2$subFlow$1(j jVar, kotlinx.coroutines.channels.b bVar, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f90443c = bVar;
        this.f90444d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new Multicaster$newDownstream$2$subFlow$1(this.b, this.f90443c, this.f90444d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Multicaster$newDownstream$2$subFlow$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90442a;
        kotlinx.coroutines.channels.b bVar = this.f90443c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                n nVar = (n) this.b.f90484d.getF87262a();
                boolean z = this.f90444d;
                this.f90442a = 1;
                m mVar = nVar.f90498c;
                Object objN = mVar.f90489a.n(new b(bVar, z), this);
                if (objN != coroutineSingletons) {
                    objN = Unit.f87273a;
                }
                if (objN != coroutineSingletons) {
                    objN = Unit.f87273a;
                }
                if (objN == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (ClosedSendChannelException unused) {
            bVar.f(null);
        }
        return Unit.f87273a;
    }
}
