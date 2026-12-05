package org.mobilenativefoundation.store.store5.impl.extensions;

import in.swiggy.android.imCart.crouton.compose.g;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "org.mobilenativefoundation.store.store5.impl.extensions.StoreKt$get$$inlined$filterNot$1$2", f = "store.kt", l = {219}, m = "emit")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StoreKt$get$$inlined$filterNot$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f90608a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f90609c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreKt$get$$inlined$filterNot$1$2$1(g gVar, d dVar) {
        super(dVar);
        this.f90609c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f90608a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f90609c.emit(null, this);
    }
}
