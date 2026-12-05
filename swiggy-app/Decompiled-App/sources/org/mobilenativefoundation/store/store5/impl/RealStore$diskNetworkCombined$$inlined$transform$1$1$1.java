package org.mobilenativefoundation.store.store5.impl;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.mobilenativefoundation.store.store5.m;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.RealStore$diskNetworkCombined$$inlined$transform$1$1", f = "RealStore.kt", l = {246, 271, 277, 290}, m = "emit")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RealStore$diskNetworkCombined$$inlined$transform$1$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f90551a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f90552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f90553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f90554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f90555f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealStore$diskNetworkCombined$$inlined$transform$1$1$1(b bVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f90552c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f90551a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f90552c.emit(null, this);
    }
}
