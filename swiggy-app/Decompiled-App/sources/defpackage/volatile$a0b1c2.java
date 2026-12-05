package defpackage;

import androidx.datastore.preferences.core.b;
import androidx.datastore.preferences.core.e;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.bureau.devicefingerprint.data.local.datastore.DevicePrefsStorage$commitProxyCookieChainAfterSuccess$2", f = "DevicePrefsStorage.kt", l = {}, m = "invokeSuspend")
public final class volatile$a0b1c2 extends SuspendLambda implements Function2<b, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f91150a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public volatile$a0b1c2(String str, d dVar) {
        super(2, dVar);
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        volatile$a0b1c2 volatile_a0b1c2 = new volatile$a0b1c2(this.b, dVar);
        volatile_a0b1c2.f91150a = obj;
        return volatile_a0b1c2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((volatile$a0b1c2) create((b) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = (b) this.f91150a;
        e eVar = c2.f12954c;
        bVar.getClass();
        eVar.getClass();
        bVar.d(eVar, this.b);
        e eVar2 = c2.f12955d;
        eVar2.getClass();
        bVar.c();
        bVar.f10380a.remove(eVar2);
        return Unit.f87273a;
    }
}
