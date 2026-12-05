package in.swiggy.address.searchLocation.sources.searchAddress;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "in.swiggy.address.searchLocation.sources.searchAddress.SearchAddressSource", f = "SearchAddressSource.kt", l = {PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE}, m = "search", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchAddressSource$search$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f28603a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28604c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAddressSource$search$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f28603a = obj;
        this.f28604c |= Integer.MIN_VALUE;
        return this.b.e(null, this);
    }
}
