package in.swiggy.android.widget.rdp.footer.compose.factory;

import android.net.Uri;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.dls.common_component_kit.model.k;
import java.util.Iterator;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76690a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f76691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.b f76692d;

    public b(in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, in.swiggy.android.repositories.interfaces.a aVar2, dagger.b bVar) {
        aVar.getClass();
        b2Var.getClass();
        aVar2.getClass();
        bVar.getClass();
        this.f76690a = aVar;
        this.b = b2Var;
        this.f76691c = aVar2;
        this.f76692d = bVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(CtaListEntity.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) throws Throwable {
        String str;
        String link;
        Object failure;
        String lastPathSegment;
        listingCardEntity.getClass();
        k kVarF0 = null;
        CtaListEntity ctaListEntity = listingCardEntity instanceof CtaListEntity ? (CtaListEntity) listingCardEntity : null;
        if (ctaListEntity != null) {
            CtaListData data = ctaListEntity.getData();
            if (!data.getCta().isEmpty()) {
                int i2 = hVar.f69877a;
                RequestContextMetadata contextMetadata = ctaListEntity.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                if (requestId == null) {
                    requestId = "";
                }
                String strJ = l.j(i2, "do_rdp_footer_", requestId);
                Iterator<T> it = data.getCta().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = "";
                        break;
                    }
                    CTA cta = (CTA) it.next();
                    if (cta != null && (link = cta.getLink()) != null) {
                        try {
                            kotlin.k kVar = Result.b;
                            failure = Uri.parse(link);
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        Uri uri = (Uri) failure;
                        if (uri != null) {
                            String queryParameter = uri.getQueryParameter(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID);
                            if (queryParameter != null) {
                                if (StringsKt.T(queryParameter)) {
                                    queryParameter = null;
                                }
                                if (queryParameter != null) {
                                    str = queryParameter;
                                    break;
                                }
                            }
                            if (x.x(link, "swiggydiners://pay", false) && (lastPathSegment = uri.getLastPathSegment()) != null) {
                                if (StringsKt.T(lastPathSegment)) {
                                    lastPathSegment = null;
                                }
                                if (lastPathSegment != null) {
                                    str = lastPathSegment;
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
                String str2 = hVar.f69878c;
                NudgeData nudges = data.getNudges();
                if (nudges != null) {
                    in.swiggy.android.dodineoutwidgets.viewmodels.f fVar = new in.swiggy.android.dodineoutwidgets.viewmodels.f(nudges, hVar.f69878c, (BusinessLine) null, 12);
                    this.f76692d.injectMembers(fVar);
                    fVar.n();
                    kVarF0 = fVar.F0();
                }
                a aVar = new a(strJ, data, str, str2, this.f76690a, this.b, this.f76691c, kVarF0);
                return new h0(aVar.f76689i, new RdpFooterComposeWidgetFactory$toItemSlots$1(1, aVar, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RdpFooterComposeWidgetFactory$toItemSlots$2(0, aVar, a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
            }
        }
        return null;
    }
}
