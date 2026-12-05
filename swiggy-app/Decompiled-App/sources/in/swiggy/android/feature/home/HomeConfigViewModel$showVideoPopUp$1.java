package in.swiggy.android.feature.home;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.home.HomeConfigViewModel", f = "HomeConfigViewModel.kt", l = {208}, m = "showVideoPopUp", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HomeConfigViewModel$showVideoPopUp$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48973a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f48974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeConfigViewModel$showVideoPopUp$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f48974c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f48975d |= Integer.MIN_VALUE;
        return this.f48974c.q(0, 0, this);
    }
}
