package in.swiggy.android.imOverlay.multivariant.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCaseV2", f = "MultivariantMiniMxNUseCaseV2.kt", l = {169, 195}, m = "fetchData", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MultivariantMiniMxNUseCaseV2$fetchData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.koordinates.core.e f52570a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f52571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f52572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f52573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f52574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f52575g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultivariantMiniMxNUseCaseV2$fetchData$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f52574f = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f52573e = obj;
        this.f52575g |= Integer.MIN_VALUE;
        return this.f52574f.m(null, this);
    }
}
