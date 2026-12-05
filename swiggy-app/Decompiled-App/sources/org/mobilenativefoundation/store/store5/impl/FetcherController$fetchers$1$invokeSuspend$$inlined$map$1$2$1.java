package org.mobilenativefoundation.store.store5.impl;

import androidx.compose.animation.n;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.FetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2", f = "FetcherController.kt", l = {225, 219}, m = "emit")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f90526a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlinx.coroutines.flow.h f90527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f90528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.mobilenativefoundation.store.store5.b f90529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f90530f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1(n nVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f90528d = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f90526a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f90528d.emit(null, this);
    }
}
