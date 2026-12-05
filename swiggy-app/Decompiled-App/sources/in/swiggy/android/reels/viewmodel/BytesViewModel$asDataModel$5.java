package in.swiggy.android.reels.viewmodel;

import android.net.Uri;
import defpackage.w;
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
final /* synthetic */ class BytesViewModel$asDataModel$5 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strB;
        String strD;
        String strC;
        b bVar = (b) this.receiver;
        ReelListingEntity reelListingEntity = bVar.f62513i;
        String strK = w.k("swiggy://share?text=", Uri.encode(reelListingEntity.getData().k()));
        in.swiggy.android.mxn.feature.reels.analytics.b bVar2 = bVar.q;
        String strE = reelListingEntity.getData().e();
        int i2 = bVar.f62514j;
        String strQ = reelListingEntity.getData().q();
        String str = bVar.f62516l.f59134a;
        in.swiggy.android.tejas.commons.feature.reels.a aVar = bVar.x;
        String str2 = "";
        if (aVar == null || (strB = aVar.b()) == null) {
            strB = "";
        }
        in.swiggy.android.tejas.commons.feature.reels.a aVar2 = bVar.x;
        if (aVar2 == null || (strD = aVar2.d()) == null) {
            strD = "";
        }
        in.swiggy.android.tejas.commons.feature.reels.a aVar3 = bVar.x;
        if (aVar3 != null && (strC = aVar3.c()) != null) {
            str2 = strC;
        }
        bVar2.getClass();
        strE.getClass();
        strQ.getClass();
        str.getClass();
        String str3 = strB;
        in.swiggy.android.analytics.interfaces.a aVar4 = bVar2.b;
        aVar4.d(aVar4.s(bVar2.f59124a, "reels_click_share", strE, i2, "-", p0.g(new Pair("reel_id", strQ), new Pair("source", str), new Pair("offer_title", strD), new Pair("offer_deal_category", str2), new Pair("offer_id", str3))));
        k.v(bVar.n, "deeplink", strK, null, 4);
        return Unit.f87273a;
    }
}
