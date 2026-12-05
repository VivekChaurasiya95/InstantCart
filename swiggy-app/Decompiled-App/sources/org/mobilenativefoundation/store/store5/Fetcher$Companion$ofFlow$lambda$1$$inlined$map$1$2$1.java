package org.mobilenativefoundation.store.store5;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.Fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2", f = "Fetcher.kt", l = {219}, m = "emit")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f90504a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.crouton.compose.g f90505c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fetcher$Companion$ofFlow$lambda$1$$inlined$map$1$2$1(in.swiggy.android.imCart.crouton.compose.g gVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f90505c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f90504a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f90505c.emit(null, this);
    }
}
