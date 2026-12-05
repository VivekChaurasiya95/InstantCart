package org.mobilenativefoundation.store.store5.impl;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.RealStore$diskNetworkCombined$$inlined$transform$1", f = "RealStore.kt", l = {36}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/h;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 0, 0})
public final class RealStore$diskNetworkCombined$$inlined$transform$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90542a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.g f90543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f90544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ org.mobilenativefoundation.store.store5.h f90545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f90546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f90547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t f90548h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f90549i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t f90550j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealStore$diskNetworkCombined$$inlined$transform$1(kotlinx.coroutines.flow.g gVar, kotlin.coroutines.d dVar, LinkedHashMap linkedHashMap, org.mobilenativefoundation.store.store5.h hVar, boolean z, Ref$BooleanRef ref$BooleanRef, t tVar, c cVar, t tVar2) {
        super(2, dVar);
        this.f90543c = gVar;
        this.f90544d = linkedHashMap;
        this.f90545e = hVar;
        this.f90546f = z;
        this.f90547g = ref$BooleanRef;
        this.f90548h = tVar;
        this.f90549i = cVar;
        this.f90550j = tVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        RealStore$diskNetworkCombined$$inlined$transform$1 realStore$diskNetworkCombined$$inlined$transform$1 = new RealStore$diskNetworkCombined$$inlined$transform$1(this.f90543c, dVar, this.f90544d, this.f90545e, this.f90546f, this.f90547g, this.f90548h, this.f90549i, this.f90550j);
        realStore$diskNetworkCombined$$inlined$transform$1.b = obj;
        return realStore$diskNetworkCombined$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RealStore$diskNetworkCombined$$inlined$transform$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90542a;
        if (i2 == 0) {
            l.b(obj);
            b bVar = new b((kotlinx.coroutines.flow.h) this.b, this.f90544d, this.f90545e, this.f90546f, this.f90547g, this.f90548h, this.f90549i, this.f90550j);
            this.f90542a = 1;
            if (this.f90543c.collect(bVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
