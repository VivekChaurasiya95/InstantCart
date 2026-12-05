package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuSearchViewModel", f = "DoDigitalMenuSearchViewModel.kt", l = {236}, m = "handleLocalSearchResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DoDigitalMenuSearchViewModel$handleLocalSearchResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f46314a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f46315c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuSearchViewModel$handleLocalSearchResponse$1(r rVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46314a = obj;
        this.f46315c |= Integer.MIN_VALUE;
        return r.R3(this.b, null, this);
    }
}
