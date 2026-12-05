package in.swiggy.android.instamart_widgets.infowidget;

import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.home.model.multicreative.LeftToRightLinearGradient;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.infoWidget.data.InfoWidgetEntity;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f54629a;

    public b(dagger.b bVar) {
        bVar.getClass();
        this.f54629a = bVar;
    }

    public final a a(InfoWidgetEntity infoWidgetEntity, BusinessLine businessLine, String str, AnalyticsData analyticsData, Function0 function0, HashMap map, k kVar) {
        infoWidgetEntity.getClass();
        businessLine.getClass();
        str.getClass();
        kVar.getClass();
        a aVar = new a(infoWidgetEntity, businessLine, str, analyticsData, function0, map, kVar);
        this.f54629a.injectMembers(aVar);
        InfoWidgetEntity infoWidgetEntity2 = aVar.f54619d;
        String title = infoWidgetEntity2.getData().getTitle();
        if (title == null) {
            title = "";
        }
        aVar.o.f(title);
        String description = infoWidgetEntity2.getData().getDescription();
        aVar.p.f(description != null ? description : "");
        aVar.q.f(infoWidgetEntity2.getData().getFooterTitle());
        String footerTitle = infoWidgetEntity2.getData().getFooterTitle();
        aVar.r.f(!(footerTitle == null || StringsKt.T(footerTitle)));
        LeftToRightLinearGradient titleGradient = infoWidgetEntity2.getData().getTitleGradient();
        if (titleGradient != null) {
            aVar.s.f(titleGradient.getStartColorHexCode());
            aVar.u.f(titleGradient.getEndColorHexCode());
            String midColorHexCode = titleGradient.getMidColorHexCode();
            if (midColorHexCode == null) {
                midColorHexCode = titleGradient.getEndColorHexCode();
            }
            aVar.t.f(midColorHexCode);
        }
        c cVar = aVar.f54624i;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
        j jVar = aVar.f54623h;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        aVar.f54627l = j.a(jVar, BusinessLine.Instamart, Integer.valueOf(iD), Integer.valueOf(iD), false, false, 992);
        String backgroundImageUrl = infoWidgetEntity2.getData().getBackgroundImageUrl();
        if (backgroundImageUrl == null) {
            return aVar;
        }
        aVar.f54628m.f(backgroundImageUrl);
        in.swiggy.android.commonsui.utils.dls.a aVar2 = aVar.f54627l;
        if (aVar2 != null) {
            aVar.n.f(aVar2.b(iD, iD, backgroundImageUrl));
            return aVar;
        }
        Intrinsics.l("bgImageUrlBuilder");
        throw null;
    }
}
