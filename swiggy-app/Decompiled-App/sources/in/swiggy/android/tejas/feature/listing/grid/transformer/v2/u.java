package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaPresentation;
import in.swiggy.android.tejas.commons.feature.listing.sharecta.model.ShareCTA;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CollapseConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.SectionIntro;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class u implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final String CTA_TYPE_SHOPPING_LIST = "SHOPPING_LIST";

    @NotNull
    public static final t Companion = new t(0);

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final g collapseConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerStylingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c sectionIntroTransformer;

    public u(s sVar, g gVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.j jVar) {
        cVar.getClass();
        cVar2.getClass();
        this.headerStylingTransformer = sVar;
        this.collapseConfigTransformer = gVar;
        this.analyticsTransformer = cVar;
        this.fontTransformer = cVar2;
        this.sectionIntroTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final GridHeaderData transform(Header header) {
        Cta.CtaMeta ctaMeta;
        CTA cta;
        CtaMetaInfo ctaMetaInfo;
        Analytics analytics;
        Cta.CtaMeta meta_info;
        ShareCTA shareCTA;
        Analytics analytics2;
        header.getClass();
        Cta action = header.getAction();
        if (action == null || (ctaMeta = action.getMeta_info()) == null) {
            ctaMeta = new Cta.CtaMeta(null, null, null, false, false, null, null, 0L, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, Integer.MAX_VALUE, null);
        }
        CtaMetaInfo ctaMetaInfo2 = new CtaMetaInfo(Boolean.valueOf(ctaMeta.getIs_floating()), false, "", (String) null, ctaMeta.getCta_text_color(), "", (String) null, ctaMeta.getCta_image(), (Long) null, (String) null, (PaddingInfo) null, (Float) null, (List) null, (List) null, (LabelFont) this.fontTransformer.transform(ctaMeta.getCta_text_font_name()), (CornerRadius) null, (Dimension) null, (List) null, (CtaPresentation) null, 507722, (DefaultConstructorMarker) null);
        if (Intrinsics.e(header.getAction(), new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null)) || header.getAction() == null) {
            Cta secondary_action = header.getSecondary_action();
            if (!Intrinsics.e(secondary_action != null ? secondary_action.getType() : null, CTA_TYPE_SHOPPING_LIST) || Intrinsics.e(header.getSecondary_action(), new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null))) {
                cta = null;
            } else {
                Cta secondary_action2 = header.getSecondary_action();
                if (secondary_action2 == null || (meta_info = secondary_action2.getMeta_info()) == null) {
                    ctaMetaInfo = null;
                } else {
                    ctaMetaInfo = new CtaMetaInfo(Boolean.valueOf(meta_info.getIs_floating()), false, "", (String) null, meta_info.getCta_text_color(), "", (String) null, (String) null, (Long) null, (String) null, (PaddingInfo) null, (Float) null, (List) null, (List) null, (LabelFont) null, (CornerRadius) null, (Dimension) null, (List) null, (CtaPresentation) null, 524234, (DefaultConstructorMarker) null);
                }
                Cta secondary_action3 = header.getSecondary_action();
                String link = secondary_action3 != null ? secondary_action3.getLink() : null;
                String str = link == null ? "" : link;
                Cta secondary_action4 = header.getSecondary_action();
                String text = secondary_action4 != null ? secondary_action4.getText() : null;
                String str2 = text == null ? "" : text;
                Cta secondary_action5 = header.getSecondary_action();
                String type = secondary_action5 != null ? secondary_action5.getType() : null;
                String str3 = type == null ? "" : type;
                in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
                Cta secondary_action6 = header.getSecondary_action();
                if (secondary_action6 == null || (analytics = secondary_action6.getAnalytics()) == null) {
                    analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                cta = new CTA(str, str2, str3, null, ctaMetaInfo, null, null, null, null, (AnalyticsData) cVar.transform(analytics), null, null, 3560, null);
            }
        } else {
            Cta action2 = header.getAction();
            String link2 = action2 != null ? action2.getLink() : null;
            String str4 = link2 == null ? "" : link2;
            Cta action3 = header.getAction();
            String text2 = action3 != null ? action3.getText() : null;
            String str5 = text2 == null ? "" : text2;
            Cta action4 = header.getAction();
            String type2 = action4 != null ? action4.getType() : null;
            String str6 = type2 == null ? "" : type2;
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
            Cta action5 = header.getAction();
            if (action5 == null || (analytics2 = action5.getAnalytics()) == null) {
                analytics2 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            cta = new CTA(str4, str5, str6, null, ctaMetaInfo2, null, null, null, null, (AnalyticsData) cVar2.transform(analytics2), null, null, 3560, null);
        }
        if (Intrinsics.e(header.getShare_cta(), new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null)) || header.getShare_cta() == null) {
            shareCTA = null;
        } else {
            Cta share_cta = header.getShare_cta();
            String link3 = share_cta != null ? share_cta.getLink() : null;
            if (link3 == null) {
                link3 = "";
            }
            Cta share_cta2 = header.getShare_cta();
            String text3 = share_cta2 != null ? share_cta2.getText() : null;
            if (text3 == null) {
                text3 = "";
            }
            Cta share_cta3 = header.getShare_cta();
            String creative_id = share_cta3 != null ? share_cta3.getCreative_id() : null;
            shareCTA = new ShareCTA(link3, text3, creative_id != null ? creative_id : "");
        }
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.headerStylingTransformer;
        Header.HeaderStyle header_styling = header.getHeader_styling();
        if (header_styling == null) {
            header_styling = new Header.HeaderStyle(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null);
        }
        HeaderStyling headerStyling = (HeaderStyling) cVar3.transform(header_styling);
        boolean is_back_navigation = header.getIs_back_navigation();
        g gVar = this.collapseConfigTransformer;
        Header.CollapseConfig collapse_config = header.getCollapse_config();
        if (collapse_config == null) {
            collapse_config = new Header.CollapseConfig(false, false, null, null, null, 31, null);
        }
        gVar.getClass();
        CollapseConfig collapseConfigA = g.a(collapse_config);
        MediaConfig media_config = header.getMedia_config();
        in.swiggy.android.tejas.commons.listing.grid.model.MediaConfig mediaConfig = media_config != null ? new in.swiggy.android.tejas.commons.listing.grid.model.MediaConfig(media_config.getCreative_id(), media_config.getThumbnail_id(), media_config.getMedia_type()) : null;
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.sectionIntroTransformer;
        Header.SectionIntro section_intro = header.getSection_intro();
        if (section_intro == null) {
            section_intro = new Header.SectionIntro(null, null, null, null, null, null, null, 127, null);
        }
        SectionIntro sectionIntro = (SectionIntro) cVar4.transform(section_intro);
        String title = header.getTitle();
        String subtitle = header.getSubtitle();
        String image_id = header.getImage_id();
        Header.HeaderStyle header_styling2 = header.getHeader_styling();
        return new GridHeaderData(title, subtitle, cta, image_id, headerStyling, header_styling2 != null ? Integer.valueOf(header_styling2.getTitle_size()) : null, header.getLeading_text(), collapseConfigA, shareCTA, is_back_navigation, header.getVisibility(), null, null, null, header.getHide_header(), header.getSubtitle_prefix_icon(), mediaConfig, sectionIntro, header.getSubtitle_suffix_icon(), 14336, null);
    }
}
