package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import android.net.Uri;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58524a;
    public final /* synthetic */ g b;

    public /* synthetic */ e(g gVar, int i2) {
        this.f58524a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String type;
        String link;
        int i2 = this.f58524a;
        intOrNull = null;
        Integer intOrNull = null;
        g gVar = this.b;
        switch (i2) {
            case 0:
                d0 d0VarR0 = gVar.R0();
                String str = gVar.f58529e;
                BusinessLine businessLine = gVar.f58528d;
                ThemeType themeTypeE = d0VarR0.e(businessLine, null, str);
                EntityInfoWithMastheadData entityInfoWithMastheadData = gVar.f58526a;
                CTA galleryCta = entityInfoWithMastheadData.getGalleryCta();
                if (Intrinsics.e(galleryCta != null ? galleryCta.getType() : null, "DINEOUT_MENU")) {
                    CTA galleryCta2 = entityInfoWithMastheadData.getGalleryCta();
                    List<Media> mediaFiles = entityInfoWithMastheadData.getMediaFiles();
                    in.swiggy.android.discovery.services.d dVarI0 = gVar.I0();
                    businessLine.getClass();
                    themeTypeE.getClass();
                    mediaFiles.getClass();
                    if (galleryCta2 != null && (link = galleryCta2.getLink()) != null) {
                        try {
                            String queryParameter = Uri.parse(link).getQueryParameter("startIndex");
                            if (queryParameter != null) {
                                intOrNull = StringsKt.toIntOrNull(queryParameter);
                            }
                            break;
                        } catch (Exception unused) {
                        }
                        if (intOrNull != null) {
                            in.swiggy.android.discovery.services.d.b(dVarI0, businessLine, themeTypeE, mediaFiles, intOrNull.intValue(), true, 16);
                        }
                    }
                } else {
                    in.swiggy.android.listingkit.interfaces.k kVar = gVar.f58535k;
                    if (kVar == null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    CTA galleryCta3 = entityInfoWithMastheadData.getGalleryCta();
                    String str2 = "deeplink";
                    if (galleryCta3 != null && (type = galleryCta3.getType()) != null && type.length() != 0) {
                        str2 = type;
                    }
                    CTA galleryCta4 = entityInfoWithMastheadData.getGalleryCta();
                    in.swiggy.android.listingkit.interfaces.k.v(kVar, str2, galleryCta4 != null ? galleryCta4.getLink() : null, null, 4);
                    VideoCard videoCard = gVar.G;
                    if (videoCard != null) {
                        in.swiggy.android.analytics.interfaces.a aVarQ0 = gVar.Q0();
                        AnalyticsData analyticsData = gVar.f58527c;
                        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
                        String value = analyticsData != null ? analyticsData.getValue() : null;
                        Pair pair = new Pair("videoId", videoCard.getVideoId());
                        Pair pair2 = new Pair("volume", gVar.F ? "mute" : "unmute");
                        Pair pair3 = new Pair("isVideo", Boolean.TRUE);
                        Pair pair4 = new Pair("renderFlag", Boolean.valueOf(videoCard.getIsLoaded()));
                        Media media = gVar.H;
                        gVar.Q0().d(aVarQ0.f(1, screenName, "entity_image_view_gallery", value, JSONObjectInstrumentation.toString(new JSONObject(p0.g(pair, pair2, pair3, pair4, new Pair("tag", media != null ? media.getTag() : null))))));
                    }
                }
                return Unit.f87273a;
            case 1:
                gVar.F = in.swiggy.android.mxn.feature.home.video.f.W1;
                VideoCard videoCard2 = gVar.G;
                in.swiggy.android.analytics.interfaces.a aVarQ1 = gVar.Q0();
                AnalyticsData analyticsData2 = gVar.f58527c;
                String screenName2 = analyticsData2 != null ? analyticsData2.getScreenName() : null;
                String value2 = analyticsData2 != null ? analyticsData2.getValue() : null;
                Pair pair5 = new Pair("videoId", videoCard2 != null ? videoCard2.getVideoId() : null);
                Pair pair6 = new Pair("volume", gVar.F ? "mute" : "unmute");
                Pair pair7 = new Pair("isVideo", Boolean.TRUE);
                Pair pair8 = new Pair("renderFlag", videoCard2 != null ? Boolean.valueOf(videoCard2.getIsLoaded()) : null);
                Media media2 = gVar.H;
                gVar.Q0().d(aVarQ1.f(1, screenName2, "entity_image_volume", value2, JSONObjectInstrumentation.toString(new JSONObject(p0.g(pair5, pair6, pair7, pair8, new Pair("tag", media2 != null ? media2.getTag() : null))))));
                return Unit.f87273a;
            default:
                l lVar = gVar instanceof l ? (l) gVar : null;
                if (lVar != null) {
                    lVar.J = true;
                }
                return Unit.f87273a;
        }
    }
}
