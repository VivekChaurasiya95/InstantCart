package in.swiggy.android.compose.instamart.print.viewmodel;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintViewModel", f = "InstamartPrintViewModel.kt", l = {441, 443, 451}, m = "processValidationResults", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartPrintViewModel$processValidationResults$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f33623a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f33626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33627f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintViewModel$processValidationResults$1(y yVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f33626e = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33625d = obj;
        this.f33627f |= Integer.MIN_VALUE;
        return this.f33626e.f4(null, null, this);
    }
}
