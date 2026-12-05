package in.swiggy.android.searchlanding;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.PreSearchOverlayDataHolder", f = "PreSearchOverlayDataHolder.kt", l = {65}, m = "init", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PreSearchOverlayDataHolder$init$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f63594a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f63595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63596d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreSearchOverlayDataHolder$init$1(g gVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63595c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f63596d |= Integer.MIN_VALUE;
        return this.f63595c.d(this);
    }
}
