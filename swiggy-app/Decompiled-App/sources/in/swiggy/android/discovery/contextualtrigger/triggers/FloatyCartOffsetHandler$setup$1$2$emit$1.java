package in.swiggy.android.discovery.contextualtrigger.triggers;

import in.swiggy.android.imCart.e0;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.contextualtrigger.triggers.FloatyCartOffsetHandler$setup$1$2", f = "FloatyCartOffsetHandler.kt", l = {66}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FloatyCartOffsetHandler$setup$1$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f41699a;
    public FloatyOffsetBlockReason b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f41700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f41701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41702e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatyCartOffsetHandler$setup$1$2$emit$1(j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f41701d = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f41700c = obj;
        this.f41702e |= Integer.MIN_VALUE;
        return this.f41701d.emit(null, this);
    }
}
