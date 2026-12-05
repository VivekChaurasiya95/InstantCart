package in.swiggy.android.mxn.feature.reels;

import android.net.Uri;
import defpackage.w;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodBytesViewModel$asDataModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String str2;
        String str3;
        String requestId;
        String str4;
        String str5;
        String str6;
        d dVar = (d) this.receiver;
        ReelListingEntity reelListingEntity = dVar.f59126i;
        String strK = w.k("swiggy://share?text=", Uri.encode(reelListingEntity.getData().k()));
        in.swiggy.android.mxn.feature.reels.analytics.b bVar = dVar.q;
        if (bVar != null) {
            Restaurant restaurantJ = reelListingEntity.getData().j();
            String str7 = "";
            if (restaurantJ == null || (str = restaurantJ.mId) == null) {
                str = "";
            }
            MenuItem menuItemG = reelListingEntity.getData().g();
            if (menuItemG == null || (str2 = menuItemG.mId) == null) {
                str2 = "";
            }
            int i2 = dVar.f59127j;
            String strB = reelListingEntity.getData().b();
            in.swiggy.android.mxn.feature.reels.usecase.a aVar = dVar.f59128k;
            if (aVar == null || (str3 = aVar.f59134a) == null) {
                str3 = "";
            }
            RequestContextMetadata contextMetadata = reelListingEntity.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "";
            }
            RequestContextMetadata contextMetadata2 = reelListingEntity.getContextMetadata();
            if (contextMetadata2 == null || (str4 = contextMetadata2.getMetaData().get("veg_mode_state")) == null) {
                str4 = "";
            }
            RequestContextMetadata contextMetadata3 = reelListingEntity.getContextMetadata();
            if (contextMetadata3 == null || (str5 = contextMetadata3.getMetaData().get("filter_applied")) == null) {
                str5 = "";
            }
            RequestContextMetadata contextMetadata4 = reelListingEntity.getContextMetadata();
            if (contextMetadata4 != null && (str6 = contextMetadata4.getMetaData().get("filter_state")) != null) {
                str7 = str6;
            }
            strB.getClass();
            in.swiggy.android.analytics.interfaces.a aVar2 = bVar.b;
            aVar2.d(aVar2.s(bVar.f59124a, "click-swiggy-bites-video-share", w.m(str, "~", str2), i2, "-", p0.g(new Pair("video_id", strB), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, str3), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId), new Pair("veg_mode_state", str4), new Pair("filter_applied", str5), new Pair("filter_state", str7))));
        }
        k.v(dVar.f59130m, "deeplink", strK, null, 4);
        return Unit.f87273a;
    }
}
