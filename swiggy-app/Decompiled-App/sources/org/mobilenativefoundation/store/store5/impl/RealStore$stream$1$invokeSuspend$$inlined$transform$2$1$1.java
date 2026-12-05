package org.mobilenativefoundation.store.store5.impl;

import androidx.compose.foundation.l0;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.mobilenativefoundation.store.store5.m;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.RealStore$stream$1$invokeSuspend$$inlined$transform$2$1", f = "RealStore.kt", l = {219, 222}, m = "emit")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RealStore$stream$1$invokeSuspend$$inlined$transform$2$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f90566a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0 f90567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l0 f90568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f90569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.flow.h f90570f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealStore$stream$1$invokeSuspend$$inlined$transform$2$1$1(l0 l0Var, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f90567c = l0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f90566a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f90567c.emit(null, this);
    }
}
