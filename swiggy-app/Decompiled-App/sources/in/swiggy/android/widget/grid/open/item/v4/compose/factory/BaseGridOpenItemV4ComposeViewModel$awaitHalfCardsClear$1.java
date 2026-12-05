package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.factory.BaseGridOpenItemV4ComposeViewModel", f = "GridOpenItemV4ComposeViewModel.kt", l = {490}, m = "awaitHalfCardsClear", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class BaseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f72476a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f72477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f72478d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f72477c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f72478d |= Integer.MIN_VALUE;
        return i.g(this.f72477c, 0, this);
    }
}
