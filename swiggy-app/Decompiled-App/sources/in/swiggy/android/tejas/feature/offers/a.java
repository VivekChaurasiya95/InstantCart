package in.swiggy.android.tejas.feature.offers;

import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final c exceptionTransformer;

    @NotNull
    private final IOffersApi offerApi;

    public a(IOffersApi iOffersApi, e eVar) {
        this.offerApi = iOffersApi;
        this.exceptionTransformer = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(PostableOfferRequest postableOfferRequest, double d2, double d3, ContinuationImpl continuationImpl) {
        OfferManager$getOfferDetail$1 offerManager$getOfferDetail$1;
        if (continuationImpl instanceof OfferManager$getOfferDetail$1) {
            offerManager$getOfferDetail$1 = (OfferManager$getOfferDetail$1) continuationImpl;
            int i2 = offerManager$getOfferDetail$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                offerManager$getOfferDetail$1.label = i2 - Integer.MIN_VALUE;
            } else {
                offerManager$getOfferDetail$1 = new OfferManager$getOfferDetail$1(this, continuationImpl);
            }
        } else {
            offerManager$getOfferDetail$1 = new OfferManager$getOfferDetail$1(this, continuationImpl);
        }
        OfferManager$getOfferDetail$1 offerManager$getOfferDetail$2 = offerManager$getOfferDetail$1;
        Object offerDetail = offerManager$getOfferDetail$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = offerManager$getOfferDetail$2.label;
        try {
            if (i3 == 0) {
                l.b(offerDetail);
                IOffersApi iOffersApi = this.offerApi;
                offerManager$getOfferDetail$2.L$0 = null;
                offerManager$getOfferDetail$2.D$0 = d2;
                offerManager$getOfferDetail$2.D$1 = d3;
                offerManager$getOfferDetail$2.label = 1;
                offerDetail = iOffersApi.getOfferDetail(postableOfferRequest, d2, d3, offerManager$getOfferDetail$2);
                if (offerDetail == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(offerDetail);
            }
            r.INSTANCE.getClass();
            return r.g((Response) offerDetail);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }
}
