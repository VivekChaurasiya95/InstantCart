package in.swiggy.android.clusterwidget.masthead;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.clusterwidget.masthead.MastheadViewInflationHandler", f = "MastheadViewInflationHandler.kt", l = {144}, m = "startFetchingMastheadAssets", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MastheadViewInflationHandler$startFetchingMastheadAssets$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f31220a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f31221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MastheadViewInflationHandler$startFetchingMastheadAssets$1(k kVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f31221c = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f31222d |= Integer.MIN_VALUE;
        return k.a(this.f31221c, null, null, this);
    }
}
