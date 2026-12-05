package in.swiggy.android.widget_item_booking_card;

import android.net.Uri;
import androidx.appcompat.widget.a1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Deal;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.home.model.f;
import in.swiggy.android.widget.commons.cardheader.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79277a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f79277a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HeaderStyling headerStyling;
        HeaderStyling headerStyling2;
        HeaderStyling headerStyling3;
        HeaderStyling headerStyling4;
        HeaderStyling headerStyling5;
        HeaderStyling headerStyling6;
        HeaderStyling headerStyling7;
        String leadingText;
        String imageId;
        String subtitle;
        String title;
        int i2 = this.f79277a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                GridHeaderData gridHeaderData = cVar.o;
                return new f((gridHeaderData == null || (title = gridHeaderData.getTitle()) == null) ? "" : title, (gridHeaderData == null || (subtitle = gridHeaderData.getSubtitle()) == null) ? "" : subtitle, (gridHeaderData == null || (imageId = gridHeaderData.getImageId()) == null) ? "" : imageId, cVar.p, gridHeaderData != null ? gridHeaderData.getTitleSize() : null, (gridHeaderData == null || (leadingText = gridHeaderData.getLeadingText()) == null) ? "" : leadingText, (gridHeaderData == null || (headerStyling7 = gridHeaderData.getHeaderStyling()) == null) ? null : headerStyling7.getSubtitleSize(), (gridHeaderData == null || (headerStyling6 = gridHeaderData.getHeaderStyling()) == null) ? null : headerStyling6.getTitleColor(), (gridHeaderData == null || (headerStyling5 = gridHeaderData.getHeaderStyling()) == null) ? null : headerStyling5.getSubtitleColor(), (gridHeaderData == null || (headerStyling4 = gridHeaderData.getHeaderStyling()) == null) ? null : headerStyling4.getTitleTypography(), (gridHeaderData == null || (headerStyling3 = gridHeaderData.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTypography(), (gridHeaderData == null || (headerStyling2 = gridHeaderData.getHeaderStyling()) == null) ? null : headerStyling2.getSubtitleTopPadding(), (gridHeaderData == null || (headerStyling = gridHeaderData.getHeaderStyling()) == null) ? false : headerStyling.getShowSeparator(), null, false, null, 122880);
            case 1:
                f fVar = (f) cVar.q.getF87262a();
                Padding padding = cVar.p;
                in.swiggy.android.commons.utils.contextservice.c cVarI0 = cVar.I0();
                k kVar = cVar.f79289m;
                if (kVar == null) {
                    Intrinsics.l("resourceService");
                    throw null;
                }
                in.swiggy.android.commonsui.view.fonts.d dVar = cVar.f79288l;
                if (dVar != null) {
                    return new g(fVar, cVarI0, kVar, dVar, com.google.android.play.core.appupdate.b.Q(padding.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar.I0()).f31949a), com.google.android.play.core.appupdate.b.Q(padding.getLeft(), ((in.swiggy.android.commons.utils.contextservice.b) cVar.I0()).f31949a), com.google.android.play.core.appupdate.b.Q(padding.getTop(), ((in.swiggy.android.commons.utils.contextservice.b) cVar.I0()).f31949a), com.google.android.play.core.appupdate.b.Q(padding.getRight(), ((in.swiggy.android.commons.utils.contextservice.b) cVar.I0()).f31949a), cVar.f79279c, (IFeatureFlags) null, 1536);
                }
                Intrinsics.l("fontService");
                throw null;
            case 2:
                cVar.K0("call-click", "swiggy://dialer?phone=" + cVar.f79278a.getPhoneDetails().getPhoneNumber());
                return Unit.f87273a;
            default:
                Deal deal = cVar.f79278a;
                double lat = deal.getRestaurantInfo().getLocationInfo().getLat();
                double d2 = deal.getRestaurantInfo().getLocationInfo().getLong();
                StringBuilder sbP = a1.p("https://maps.google.com/maps?q=", ",", lat);
                sbP.append(d2);
                cVar.K0("maps-click", "swiggy://maps?mapLink=" + Uri.encode(sbP.toString()));
                return Unit.f87273a;
        }
    }
}
