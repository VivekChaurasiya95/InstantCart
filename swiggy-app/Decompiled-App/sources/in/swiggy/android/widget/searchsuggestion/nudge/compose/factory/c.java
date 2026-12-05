package in.swiggy.android.widget.searchsuggestion.nudge.compose.factory;

import androidx.work.impl.model.p;
import com.facebook.appevents.ml.g;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.searchsuggestion.nudge.compose.SearchSuggestionNudgeCategoryPresentation;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;
import kotlin.k;
import kotlin.text.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f78280a;
    public final IFeatureFlags b;

    public c(IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        iFeatureFlags.getClass();
        this.f78280a = cVar;
        this.b = iFeatureFlags;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.search.suggestionnudge.model.b.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.search.suggestionnudge.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestionnudge.model.b ? (in.swiggy.android.tejas.feature.search.suggestionnudge.model.b) listingCardEntity : null;
        if (bVar == null) {
            return null;
        }
        return e(bVar, hVar, new e(BusinessLine.Food, SearchEntryPoint.FOOD, null, null));
    }

    public final h0 e(in.swiggy.android.tejas.feature.search.suggestionnudge.model.b bVar, h hVar, e eVar) {
        Object failure;
        TextColor textColorG;
        String str;
        if (eVar.f78282a != BusinessLine.Food || eVar.b != SearchEntryPoint.FOOD) {
            return null;
        }
        in.swiggy.android.tejas.feature.search.suggestionnudge.model.a aVarA = bVar.a();
        SearchSuggestionNudgeCategoryPresentation searchSuggestionNudgeCategoryPresentation = x.q(aVarA.a(), "Dineout", true) ? SearchSuggestionNudgeCategoryPresentation.DINEOUT : SearchSuggestionNudgeCategoryPresentation.INSTAMART_OR_OTHER;
        String value = this.b.getValue("android_nudge_suggestion_lottie");
        try {
            k kVar = Result.b;
            if (value == null) {
                value = "";
            }
            JSONObject jSONObject = new JSONObject(value);
            failure = new d(g.K("im_lottie", jSONObject), g.K("dineout_lottie", jSONObject));
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object dVar = new d("", "");
        if (failure instanceof Result.Failure) {
            failure = dVar;
        }
        d dVar2 = (d) failure;
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) this.f78280a;
        int iQ = com.google.android.play.core.appupdate.b.Q(48.0f, bVar2.f31949a);
        String strY = bVar2.y(iQ, iQ, aVarA.e(), false, eVar.f78282a, androidx.compose.ui.unit.a.q("widgetId", bVar.getWidgetId()));
        int i2 = hVar.f69877a;
        StringBuilder sb = new StringBuilder("search_suggestion_nudge:");
        sb.append(bVar.getWidgetId());
        sb.append(':');
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        sb.append(requestId);
        sb.append(':');
        sb.append(i2);
        String string = sb.toString();
        String strG = aVarA.g();
        String str2 = strG == null ? "" : strG;
        String strA = aVarA.a();
        String str3 = strA == null ? "" : strA;
        String strF = aVarA.f();
        if (strF == null || (textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
            textColorG = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        TextColor textColor = textColorG;
        String strD = aVarA.d();
        Integer numValueOf = strD != null ? Integer.valueOf(com.facebook.appevents.internal.e.Q(strD, 0)) : null;
        Integer numValueOf2 = Integer.valueOf(com.bumptech.glide.d.Q());
        int i3 = b.f78279a[searchSuggestionNudgeCategoryPresentation.ordinal()];
        if (i3 == 1) {
            str = dVar2.b;
        } else {
            if (i3 != 2) {
                p.j();
                return null;
            }
            str = dVar2.f78281a;
        }
        a aVar = new a(new in.swiggy.android.widget.searchsuggestion.nudge.compose.b(string, str2, str3, searchSuggestionNudgeCategoryPresentation, textColor, numValueOf, strY, numValueOf2, str), aVarA, eVar);
        return new h0(aVar.b, new SearchSuggestionNudgeComposeWidgetFactory$createItemSlot$1(1, aVar, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new SearchSuggestionNudgeComposeWidgetFactory$createItemSlot$2(0, aVar, a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
