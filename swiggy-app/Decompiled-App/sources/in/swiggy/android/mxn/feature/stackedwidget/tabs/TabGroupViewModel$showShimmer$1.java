package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.stackedwidget.tabs.TabGroupViewModel", f = "TabGroupViewModel.kt", l = {559, 624}, m = "showShimmer", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TabGroupViewModel$showShimmer$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f59221a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59222c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabGroupViewModel$showShimmer$1(r rVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f59221a = obj;
        this.f59222c |= Integer.MIN_VALUE;
        return this.b.a4(this);
    }
}
