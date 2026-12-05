package in.swiggy.android.ondevicellm.food;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.ondevicellm.food.TasteProfileGenerator", f = "TasteProfileGenerator.kt", l = {72, 72, 75}, m = "enrichWithLlm", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TasteProfileGenerator$enrichWithLlm$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f61112a;
    public in.swiggy.android.ondevicellm.core.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f61113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f61114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TasteProfileGenerator$enrichWithLlm$1(h hVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61114d = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61113c = obj;
        this.f61115e |= Integer.MIN_VALUE;
        return this.f61114d.a(null, null, this);
    }
}
