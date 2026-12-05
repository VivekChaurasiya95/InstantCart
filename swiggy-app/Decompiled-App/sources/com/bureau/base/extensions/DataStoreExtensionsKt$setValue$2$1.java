package com.bureau.base.extensions;

import androidx.datastore.preferences.core.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.bureau.base.extensions.DataStoreExtensionsKt$setValue$2$1", f = "DataStoreExtensions.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/datastore/preferences/core/b;", "it", "", "<anonymous>", "(Landroidx/datastore/preferences/core/b;)V"}, k = 3, mv = {1, 6, 0})
final class DataStoreExtensionsKt$setValue$2$1 extends SuspendLambda implements Function2<androidx.datastore.preferences.core.b, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15677a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15678c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreExtensionsKt$setValue$2$1(e eVar, Object obj, d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f15678c = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        DataStoreExtensionsKt$setValue$2$1 dataStoreExtensionsKt$setValue$2$1 = new DataStoreExtensionsKt$setValue$2$1(this.b, this.f15678c, dVar);
        dataStoreExtensionsKt$setValue$2$1.f15677a = obj;
        return dataStoreExtensionsKt$setValue$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataStoreExtensionsKt$setValue$2$1) create((androidx.datastore.preferences.core.b) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        androidx.datastore.preferences.core.b bVar = (androidx.datastore.preferences.core.b) this.f15677a;
        bVar.getClass();
        e eVar = this.b;
        eVar.getClass();
        bVar.d(eVar, this.f15678c);
        return Unit.f87273a;
    }
}
