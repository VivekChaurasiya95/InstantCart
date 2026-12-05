package in.swiggy.android.reels.viewmodel;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BytesViewModel$asDataModel$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strB;
        String strD;
        String strC;
        b bVar = (b) this.receiver;
        in.swiggy.android.mxn.feature.reels.analytics.b bVar2 = bVar.q;
        ReelListingEntity reelListingEntity = bVar.f62513i;
        String strE = reelListingEntity.getData().e();
        int i2 = bVar.f62514j;
        String strQ = reelListingEntity.getData().q();
        in.swiggy.android.tejas.commons.feature.reels.a aVar = bVar.x;
        if (aVar == null || (strB = aVar.b()) == null) {
            strB = "";
        }
        in.swiggy.android.tejas.commons.feature.reels.a aVar2 = bVar.x;
        if (aVar2 == null || (strD = aVar2.d()) == null) {
            strD = "";
        }
        in.swiggy.android.tejas.commons.feature.reels.a aVar3 = bVar.x;
        if (aVar3 == null || (strC = aVar3.c()) == null) {
            strC = "";
        }
        String str = bVar.f62516l.f59134a;
        bVar2.getClass();
        strE.getClass();
        strQ.getClass();
        str.getClass();
        in.swiggy.android.analytics.gtm.b.c(bVar2.f59124a);
        String str2 = strB;
        in.swiggy.android.analytics.interfaces.a aVar4 = bVar2.b;
        aVar4.d(aVar4.s(bVar2.f59124a, "reels_click_name", strE, i2, "-", p0.g(new Pair("reel_id", strQ), new Pair("source", str), new Pair("offer_title", strD), new Pair("offer_deal_category", strC), new Pair("offer_id", str2))));
        String link = reelListingEntity.getData().c().getLink();
        k.v(bVar.n, "deeplink", b.j(link != null ? link : "", bVar.f62517m), null, 4);
        return Unit.f87273a;
    }
}
