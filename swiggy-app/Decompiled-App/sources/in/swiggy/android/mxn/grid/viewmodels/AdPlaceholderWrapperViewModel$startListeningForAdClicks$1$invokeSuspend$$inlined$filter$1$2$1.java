package in.swiggy.android.mxn.grid.viewmodels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.grid.viewmodels.AdPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2", f = "AdPlaceholderWrapperViewModel.kt", l = {217}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AdPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f59489a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.bureau.base.extensions.a f59490c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPlaceholderWrapperViewModel$startListeningForAdClicks$1$invokeSuspend$$inlined$filter$1$2$1(com.bureau.base.extensions.a aVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f59490c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f59489a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f59490c.emit(null, this);
    }
}
