package in.swiggy.android.overlays.groupOrderCrouton.store;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlays.groupOrderCrouton.store.GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1", f = "GroupCartStoreImpl.kt", l = {50, 51}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61352a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.bureau.base.extensions.a f61353c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartStoreImpl$getGroupCartCrouton$$inlined$transform$1$1$1(com.bureau.base.extensions.a aVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f61353c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61352a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f61353c.emit(null, this);
    }
}
