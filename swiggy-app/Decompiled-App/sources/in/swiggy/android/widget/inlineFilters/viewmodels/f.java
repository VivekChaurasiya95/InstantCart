package in.swiggy.android.widget.inlineFilters.viewmodels;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73603a;
    public final /* synthetic */ g b;

    public /* synthetic */ f(g gVar, int i2) {
        this.f73603a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HeaderStyling headerStyling;
        Padding padding;
        HeaderStyling headerStyling2;
        Padding padding2;
        HeaderStyling headerStyling3;
        Padding padding3;
        HeaderStyling headerStyling4;
        Padding padding4;
        HeaderStyling headerStyling5;
        Padding padding5;
        String title;
        String subtitle;
        String imageId;
        HeaderStyling headerStyling6;
        HeaderStyling headerStyling7;
        HeaderStyling headerStyling8;
        HeaderStyling headerStyling9;
        HeaderStyling headerStyling10;
        HeaderStyling headerStyling11;
        HeaderStyling headerStyling12;
        HeaderStyling headerStyling13;
        String leadingText;
        HeaderStyling headerStyling14;
        int i2 = this.f73603a;
        boolean showSeparator = false;
        ItemStyle imageStyle = null;
        g gVar = this.b;
        switch (i2) {
            case 0:
                g gVar2 = this.b;
                in.swiggy.android.tejas.instamart.inlineFilters.data.a aVarB = gVar2.f73604a.b();
                GridHeaderData gridHeaderDataC = aVarB.c();
                CTA action = gridHeaderDataC != null ? gridHeaderDataC.getAction() : null;
                in.swiggy.android.analytics.interfaces.a aVarK = gVar2.k();
                String str = gVar2.b;
                GridHeaderData gridHeaderDataC2 = aVarB.c();
                float right = (gridHeaderDataC2 == null || (headerStyling = gridHeaderDataC2.getHeaderStyling()) == null || (padding = headerStyling.getPadding()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : padding.getRight();
                InlineFiltersViewModel$headerAction$2$1$1 inlineFiltersViewModel$headerAction$2$1$1 = new InlineFiltersViewModel$headerAction$2$1$1(0, gVar2, g.class, "onGridHeaderCtaClick", "onGridHeaderCtaClick()V", 0);
                ThemeType themeType = gVar2.M0().s;
                dagger.a aVar = gVar2.f73612j;
                if (aVar == null) {
                    Intrinsics.l("differentialAppExperienceProvider");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVarK, str, right, null, null, inlineFiltersViewModel$headerAction$2$1$1, (in.swiggy.android.differentialapps.b) obj, gVar2.f73606d, null, null, themeType, null, false, false, 121030);
            case 1:
                in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar = gVar.f73604a;
                in.swiggy.android.commons.utils.contextservice.c cVar = gVar.f73605c;
                in.swiggy.android.tejas.instamart.inlineFilters.data.a aVarB2 = bVar.b();
                in.swiggy.android.tejas.feature.home.model.f fVar = (in.swiggy.android.tejas.feature.home.model.f) gVar.K.getF87262a();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f73605c;
                k kVar = gVar.f73606d;
                dagger.a aVar2 = gVar.f73611i;
                if (aVar2 == null) {
                    Intrinsics.l("fontService");
                    throw null;
                }
                Object obj2 = aVar2.get();
                obj2.getClass();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) obj2;
                GridHeaderData gridHeaderDataC3 = aVarB2.c();
                int iJ = in.swiggy.android.swiggylynx.utils.f.J(cVar, (gridHeaderDataC3 == null || (headerStyling5 = gridHeaderDataC3.getHeaderStyling()) == null || (padding5 = headerStyling5.getPadding()) == null) ? null : Float.valueOf(padding5.getBottom()));
                GridHeaderData gridHeaderDataC4 = aVarB2.c();
                int iJ2 = in.swiggy.android.swiggylynx.utils.f.J(cVar, (gridHeaderDataC4 == null || (headerStyling4 = gridHeaderDataC4.getHeaderStyling()) == null || (padding4 = headerStyling4.getPadding()) == null) ? null : Float.valueOf(padding4.getLeft()));
                GridHeaderData gridHeaderDataC5 = aVarB2.c();
                int iJ3 = in.swiggy.android.swiggylynx.utils.f.J(cVar, (gridHeaderDataC5 == null || (headerStyling3 = gridHeaderDataC5.getHeaderStyling()) == null || (padding3 = headerStyling3.getPadding()) == null) ? null : Float.valueOf(padding3.getTop()));
                GridHeaderData gridHeaderDataC6 = aVarB2.c();
                int iJ4 = in.swiggy.android.swiggylynx.utils.f.J(cVar, (gridHeaderDataC6 == null || (headerStyling2 = gridHeaderDataC6.getHeaderStyling()) == null || (padding2 = headerStyling2.getPadding()) == null) ? null : Float.valueOf(padding2.getRight()));
                BusinessLine businessLine = gVar.f73609g;
                IFeatureFlags iFeatureFlags = gVar.r;
                if (iFeatureFlags != null) {
                    return new in.swiggy.android.widget.commons.cardheader.g(fVar, cVar2, kVar, dVar, iJ, iJ2, iJ3, iJ4, businessLine, iFeatureFlags, 1024);
                }
                Intrinsics.l("featureFlag");
                throw null;
            case 2:
                if (gVar.M0().q == null && gVar.M0().r == null) {
                    return null;
                }
                return new in.swiggy.android.mxn.f(gVar.M0().q, gVar.M0().r);
            case 3:
                dagger.a aVar3 = gVar.f73615m;
                if (aVar3 != null) {
                    ((in.swiggy.android.listingkit.handlers.a) aVar3.get()).Q0(gVar.f73604a);
                    return Unit.f87273a;
                }
                Intrinsics.l("entityActionHandler");
                throw null;
            case 4:
                return new in.swiggy.android.listingkit.f(gVar.A, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, gVar.o, ((Boolean) gVar.J.getF87262a()).booleanValue(), 62);
            case 5:
                try {
                    IFeatureFlags iFeatureFlags2 = gVar.r;
                    if (iFeatureFlags2 == null) {
                        Intrinsics.l("featureFlag");
                        throw null;
                    }
                    String value = iFeatureFlags2.getValue("inline_filters_config");
                    if (value == null) {
                        value = "{\"maxFacetsForATab\":5,\"multiSelectionEnabled\":false,\"viewAllCtaVisible\": true}";
                    }
                    kotlinx.serialization.json.a aVar4 = kotlinx.serialization.json.b.f88604d;
                    aVar4.getClass();
                    return (in.swiggy.android.widget.inlineFilters.models.c) aVar4.b(value, in.swiggy.android.widget.inlineFilters.models.c.Companion.serializer());
                } catch (Exception e2) {
                    w.l("InlineFiltersViewModel", e2);
                    return new in.swiggy.android.widget.inlineFilters.models.c();
                }
            case 6:
                return Integer.valueOf(gVar.f73606d.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp));
            case 7:
                return new in.swiggy.android.feature.home.stackedwidget.c(gVar);
            case 8:
                return new in.swiggy.android.mxn.grid.nativemxn.c(gVar.f73604a.b().d(), gVar.f73605c);
            case 9:
                IFeatureFlags iFeatureFlags3 = gVar.r;
                if (iFeatureFlags3 == null) {
                    Intrinsics.l("featureFlag");
                    throw null;
                }
                String value2 = iFeatureFlags3.getValue("im_pdp_ard_changes");
                if (value2 == null) {
                    value2 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                return Boolean.valueOf(j.O(value2, false));
            default:
                in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar2 = gVar.f73604a;
                in.swiggy.android.tejas.instamart.inlineFilters.data.a aVarB3 = bVar2.b();
                GridHeaderData gridHeaderDataC7 = aVarB3.c();
                if (gridHeaderDataC7 == null || (title = gridHeaderDataC7.getTitle()) == null) {
                    title = "";
                }
                GridHeaderData gridHeaderDataC8 = aVarB3.c();
                if (gridHeaderDataC8 == null || (subtitle = gridHeaderDataC8.getSubtitle()) == null) {
                    subtitle = "";
                }
                GridHeaderData gridHeaderDataC9 = aVarB3.c();
                if (gridHeaderDataC9 == null || (imageId = gridHeaderDataC9.getImageId()) == null) {
                    imageId = "";
                }
                GridHeaderData gridHeaderDataC10 = bVar2.b().c();
                Padding padding6 = (gridHeaderDataC10 == null || (headerStyling14 = gridHeaderDataC10.getHeaderStyling()) == null) ? null : headerStyling14.getPadding();
                GridHeaderData gridHeaderDataC11 = aVarB3.c();
                Integer titleSize = gridHeaderDataC11 != null ? gridHeaderDataC11.getTitleSize() : null;
                GridHeaderData gridHeaderDataC12 = aVarB3.c();
                String str2 = (gridHeaderDataC12 == null || (leadingText = gridHeaderDataC12.getLeadingText()) == null) ? "" : leadingText;
                GridHeaderData gridHeaderDataC13 = aVarB3.c();
                Integer subtitleSize = (gridHeaderDataC13 == null || (headerStyling13 = gridHeaderDataC13.getHeaderStyling()) == null) ? null : headerStyling13.getSubtitleSize();
                GridHeaderData gridHeaderDataC14 = aVarB3.c();
                String titleColor = (gridHeaderDataC14 == null || (headerStyling12 = gridHeaderDataC14.getHeaderStyling()) == null) ? null : headerStyling12.getTitleColor();
                GridHeaderData gridHeaderDataC15 = aVarB3.c();
                String subtitleColor = (gridHeaderDataC15 == null || (headerStyling11 = gridHeaderDataC15.getHeaderStyling()) == null) ? null : headerStyling11.getSubtitleColor();
                GridHeaderData gridHeaderDataC16 = aVarB3.c();
                LabelFont titleTypography = (gridHeaderDataC16 == null || (headerStyling10 = gridHeaderDataC16.getHeaderStyling()) == null) ? null : headerStyling10.getTitleTypography();
                GridHeaderData gridHeaderDataC17 = aVarB3.c();
                LabelFont subtitleTypography = (gridHeaderDataC17 == null || (headerStyling9 = gridHeaderDataC17.getHeaderStyling()) == null) ? null : headerStyling9.getSubtitleTypography();
                GridHeaderData gridHeaderDataC18 = aVarB3.c();
                Integer subtitleTopPadding = (gridHeaderDataC18 == null || (headerStyling8 = gridHeaderDataC18.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleTopPadding();
                GridHeaderData gridHeaderDataC19 = aVarB3.c();
                if (gridHeaderDataC19 != null && (headerStyling7 = gridHeaderDataC19.getHeaderStyling()) != null) {
                    showSeparator = headerStyling7.getShowSeparator();
                }
                boolean z = showSeparator;
                GridHeaderData gridHeaderDataC20 = aVarB3.c();
                if (gridHeaderDataC20 != null && (headerStyling6 = gridHeaderDataC20.getHeaderStyling()) != null) {
                    imageStyle = headerStyling6.getImageStyle();
                }
                return new in.swiggy.android.tejas.feature.home.model.f(title, subtitle, imageId, padding6, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, z, imageStyle, false, null, 98304);
        }
    }
}
