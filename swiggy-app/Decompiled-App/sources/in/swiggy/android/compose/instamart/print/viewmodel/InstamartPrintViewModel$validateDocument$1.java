package in.swiggy.android.compose.instamart.print.viewmodel;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintViewModel", f = "InstamartPrintViewModel.kt", l = {in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_VALIDATION_FAILURE, 412, 418, 419}, m = "validateDocument", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartPrintViewModel$validateDocument$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f33646a;
    public Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f33647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f33649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f33650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33651g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintViewModel$validateDocument$1(y yVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f33650f = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33649e = obj;
        this.f33651g |= Integer.MIN_VALUE;
        return y.T3(this.f33650f, this);
    }
}
