package in.swiggy.android.mxn.feature.dynamicwidget;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel", f = "DynamicWidgetViewModel.kt", l = {215, 220}, m = "fetchJSONWithCacheManager", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DynamicWidgetViewModel$fetchJSONWithCacheManager$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f58756a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f58757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetViewModel$fetchJSONWithCacheManager$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f58757c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f58758d |= Integer.MIN_VALUE;
        return this.f58757c.T3(null, this);
    }
}
