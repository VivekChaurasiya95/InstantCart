package org.mobilenativefoundation.store.store5.impl.operators;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90619a;
    public final /* synthetic */ n b;

    public /* synthetic */ d(n nVar, int i2) {
        this.f90619a = i2;
        this.b = nVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        switch (this.f90619a) {
            case 0:
                Object objN = ((m) this.b).f87766d.n(new a(obj), dVar);
                return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f87273a;
            default:
                Object objN2 = ((m) this.b).f87766d.n(new b(obj), dVar);
                return objN2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objN2 : Unit.f87273a;
        }
    }
}
