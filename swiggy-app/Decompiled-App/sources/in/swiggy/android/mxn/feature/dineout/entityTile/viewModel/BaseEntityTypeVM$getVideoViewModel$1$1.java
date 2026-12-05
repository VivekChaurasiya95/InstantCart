package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BaseEntityTypeVM$getVideoViewModel$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        g gVar = (g) this.receiver;
        VideoCard videoCard = gVar.G;
        in.swiggy.android.analytics.interfaces.a aVarQ0 = gVar.Q0();
        AnalyticsData analyticsData = gVar.f58527c;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        String value = analyticsData != null ? analyticsData.getValue() : null;
        Pair pair = new Pair("videoCount", Integer.valueOf(gVar.I));
        Pair pair2 = new Pair("videoId", videoCard != null ? videoCard.getVideoId() : null);
        Pair pair3 = new Pair("isVideo", Boolean.TRUE);
        Pair pair4 = new Pair("renderFlag", videoCard != null ? Boolean.valueOf(videoCard.getIsLoaded()) : null);
        Media media = gVar.H;
        gVar.Q0().a(aVarQ0.f(1, screenName, "entity_image", value, JSONObjectInstrumentation.toString(new JSONObject(p0.g(pair, pair2, pair3, pair4, new Pair("tag", media != null ? media.getTag() : null))))));
        return Unit.f87273a;
    }
}
