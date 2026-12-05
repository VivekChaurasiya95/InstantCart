package in.swiggy.android.food.pageviewmodels;

import com.swiggy.gandalf.widgets.v2.RequestMode;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel", f = "FoodDiscoveryFragmentViewModel.kt", l = {2874}, m = "parseResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FoodDiscoveryFragmentViewModel$parseResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.h f50887a;
    public in.swiggy.koordinates.core.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RequestMode f50888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.l f50889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f50890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f50891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f50892g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$parseResponse$1(y yVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f50891f = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50890e = obj;
        this.f50892g |= Integer.MIN_VALUE;
        return this.f50891f.u6(null, null, null, null, this);
    }
}
