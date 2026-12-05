package in.swiggy.android.widget_item_booking_card;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Deal;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c {
    public final GridHeaderData t;
    public final boolean u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i2, BusinessLine businessLine, Deal deal, GridHeaderData gridHeaderData, String str) {
        CTA action;
        super(i2, businessLine, deal, gridHeaderData, str);
        str.getClass();
        businessLine.getClass();
        this.t = gridHeaderData;
        String link = (gridHeaderData == null || (action = gridHeaderData.getAction()) == null) ? null : action.getLink();
        this.u = !(link == null || StringsKt.T(link));
    }

    public final in.swiggy.android.widget.commons.cardheader.b M0() {
        CTA action;
        GridHeaderData gridHeaderData = this.t;
        if (gridHeaderData == null || (action = gridHeaderData.getAction()) == null) {
            return null;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f79286j;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        ThemeType themeType = ThemeType.THEME_TYPE_LIGHT;
        k kVar = this.f79289m;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        in.swiggy.android.differentialapps.b bVar = this.n;
        if (bVar != null) {
            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar, this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.widget.instamart.item.component.reels.b(this, 26), bVar, kVar, null, null, themeType, null, false, false, 121030);
        }
        Intrinsics.l("differentialAppExperienceProvider");
        throw null;
    }

    @Override // in.swiggy.android.widget_item_booking_card.c, in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
