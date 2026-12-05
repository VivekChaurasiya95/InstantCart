package in.swiggy.android.feature.print.viewmodels;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.print.viewmodels.PrintPreviewFragmentViewModel", f = "PrintPreviewFragmentViewModel.kt", l = {366}, m = "fetchDataAndUpdateUI", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PrintPreviewFragmentViewModel$fetchDataAndUpdateUI$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Collection f49755a;
    public g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f49756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f49757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f49758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f49759f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintPreviewFragmentViewModel$fetchDataAndUpdateUI$1(z zVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f49758e = zVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49757d = obj;
        this.f49759f |= Integer.MIN_VALUE;
        return this.f49758e.R3(null, null, null, this);
    }
}
