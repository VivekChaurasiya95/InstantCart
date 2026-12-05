package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel", f = "HomeActivityViewModel.kt", l = {4225}, m = "initJuspaySdk", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HomeActivityViewModel$initJuspaySdk$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.payment.utility.placeorder.f f57752a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f57753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$initJuspaySdk$1(w wVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f57753c = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f57754d |= Integer.MIN_VALUE;
        return w.X3(this.f57753c, null, this);
    }
}
