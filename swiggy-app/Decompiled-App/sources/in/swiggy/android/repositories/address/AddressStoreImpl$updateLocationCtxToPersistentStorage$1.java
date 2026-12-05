package in.swiggy.android.repositories.address;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.repositories.address.AddressStoreImpl$updateLocationCtxToPersistentStorage$1", f = "AddressStoreImpl.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressStoreImpl$updateLocationCtxToPersistentStorage$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f62727a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressStoreImpl$updateLocationCtxToPersistentStorage$1(a aVar, d dVar) {
        super(2, dVar);
        this.f62727a = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new AddressStoreImpl$updateLocationCtxToPersistentStorage$1(this.f62727a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressStoreImpl$updateLocationCtxToPersistentStorage$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.f62727a;
        SharedPreferences.Editor editorEdit = aVar.d().edit();
        editorEdit.putString("LOCATION_CONTEXT", in.swiggy.android.tejas.commons.utils.a.a().c(aVar.f62736j));
        editorEdit.apply();
        return Unit.f87273a;
    }
}
