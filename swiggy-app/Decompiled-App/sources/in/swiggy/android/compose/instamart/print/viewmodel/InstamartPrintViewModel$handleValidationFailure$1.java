package in.swiggy.android.compose.instamart.print.viewmodel;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintViewModel", f = "InstamartPrintViewModel.kt", l = {491}, m = "handleValidationFailure", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartPrintViewModel$handleValidationFailure$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f33611a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f33614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33615f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintViewModel$handleValidationFailure$1(y yVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f33614e = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33613d = obj;
        this.f33615f |= Integer.MIN_VALUE;
        return this.f33614e.b4(null, null, this);
    }
}
