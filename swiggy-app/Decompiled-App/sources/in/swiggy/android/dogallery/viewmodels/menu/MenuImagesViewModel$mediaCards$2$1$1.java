package in.swiggy.android.dogallery.viewmodels.menu;

import android.net.Uri;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuImagesViewModel$mediaCards$2$1$1 extends FunctionReferenceImpl implements Function1<MediaCardData, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.analytics.gtm.c cVarA;
        String link;
        Integer intOrNull;
        MediaCardData mediaCardData = (MediaCardData) obj;
        mediaCardData.getClass();
        e eVar = (e) this.receiver;
        BusinessLine businessLine = eVar.f47181a;
        ThemeType themeType = eVar.b;
        CTA cta = mediaCardData.getCta();
        List<Media> mediaFiles = mediaCardData.getMediaFiles();
        in.swiggy.android.discovery.services.d dVar = eVar.f47188i;
        if (dVar == null) {
            Intrinsics.l("dineoutRestaurantDetailNavigatorService");
            throw null;
        }
        businessLine.getClass();
        themeType.getClass();
        mediaFiles.getClass();
        if (cta != null && (link = cta.getLink()) != null) {
            try {
                String queryParameter = Uri.parse(link).getQueryParameter("startIndex");
                intOrNull = queryParameter != null ? StringsKt.toIntOrNull(queryParameter) : null;
            } catch (Exception unused) {
            }
            if (intOrNull != null) {
                in.swiggy.android.discovery.services.d.b(dVar, businessLine, themeType, mediaFiles, intOrNull.intValue(), true, 16);
            }
        }
        c cVar = eVar.f47187h;
        if (cVar == null) {
            Intrinsics.l("analyticsHandler");
            throw null;
        }
        AnalyticsData analyticsInfo = mediaCardData.getAnalyticsInfo();
        if (analyticsInfo != null && (cVarA = cVar.b.a(analyticsInfo)) != null) {
            cVar.f47179a.d(cVarA);
        }
        return Unit.f87273a;
    }
}
