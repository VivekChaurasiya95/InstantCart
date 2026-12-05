package in.swiggy.android.feature.home;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.home.HomeConfigViewModel", f = "HomeConfigViewModel.kt", l = {325}, m = "showMultiCTAPopupDialog", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HomeConfigViewModel$showMultiCTAPopupDialog$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48960a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48961c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeConfigViewModel$showMultiCTAPopupDialog$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48960a = obj;
        this.f48961c |= Integer.MIN_VALUE;
        return this.b.o(this);
    }
}
