package in.swiggy.android.commonapp.search.compose.result.overlays;

import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.overlays.SearchNextQueryPredictionBridge", f = "SearchNextQueryPredictionBridge.kt", l = {124}, m = APIConstants.HEADER_ACCEPT, v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchNextQueryPredictionBridge$accept$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function0 f31604a;
    public in.swiggy.android.tejas.feature.listing.presearchquery.model.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f31605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f31606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31607e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchNextQueryPredictionBridge$accept$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f31606d = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31605c = obj;
        this.f31607e |= Integer.MIN_VALUE;
        return this.f31606d.a(null, null, this);
    }
}
