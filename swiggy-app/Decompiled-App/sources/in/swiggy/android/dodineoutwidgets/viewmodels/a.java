package in.swiggy.android.dodineoutwidgets.viewmodels;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ContentBlockV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetEntity;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CollapseConfig;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.listingkit.widgets.d implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f46675a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f46676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f46677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f46678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f46679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BalanceSummaryWidgetData f46680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ContentBlockV2 f46681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ContentBlockV2 f46682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f46683j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f46684k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.clusterwidget.d f46685l;

    public a(BalanceSummaryWidgetEntity balanceSummaryWidgetEntity, AnalyticsData analyticsData, BusinessLine businessLine) {
        balanceSummaryWidgetEntity.getClass();
        businessLine.getClass();
        this.f46675a = analyticsData;
        this.b = businessLine;
        BalanceSummaryWidgetData data = balanceSummaryWidgetEntity.getData();
        this.f46680g = data;
        this.f46681h = data.getContentBlock();
        this.f46682i = data.getInfo();
        CollapseConfig collapseConfig = data.getCollapseConfig();
        boolean z = false;
        if (collapseConfig != null && collapseConfig.getEnabled()) {
            z = true;
        }
        this.f46683j = z;
        this.f46684k = balanceSummaryWidgetEntity.getWidgetId();
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:98:0x0199  */
    /* JADX WARN: Multi-variable type inference failed */
    public final in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a F0() throws Throwable {
        DoTextInfoV2 doTextInfoV2;
        in.swiggy.android.dls.imageloading.e eVarI0;
        CTA cta;
        CtaMetaInfo meta;
        CTA cta2;
        DoTextInfoV2 doTextInfoV3;
        TextStyleV2 textStyleV2;
        TextStyleV2 textStyleV2L0;
        LabelFont ctaTextFont;
        String str;
        in.swiggy.dls.common_component_kit.model.tooltip.a aVar;
        in.swiggy.dls.common_component_kit.model.tooltip.b bVar;
        in.swiggy.android.dls.imageloading.e eVar;
        Throwable th;
        String str2 = "https://media-assets.swiggy.com/swiggy/image/upload/";
        ContentBlockV2 contentBlockV2 = this.f46682i;
        List<ContentBlockV2> contentInfoList = contentBlockV2 != null ? contentBlockV2.getContentInfoList() : null;
        if (contentInfoList == null) {
            contentInfoList = EmptyList.f87280a;
        }
        List<ContentBlockV2> list = contentInfoList;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (ContentBlockV2 contentBlockV3 : list) {
            DoTextInfoV2 doTextInfoV2C = g0.c(contentBlockV3.getText());
            DoTextInfoV2 doTextInfoV2C2 = g0.c(contentBlockV3.getSubText());
            DynamicTooltipV2Entity tooltip = contentBlockV3.getTooltip();
            if (tooltip != null) {
                TextInfoV2 title = tooltip.getTitle();
                DoTextInfoV2 doTextInfoV2C3 = title != null ? g0.c(title) : null;
                TextInfoV2 description = tooltip.getDescription();
                DoTextInfoV2 doTextInfoV2C4 = description != null ? g0.c(description) : null;
                String thumbnailImage = tooltip.getThumbnailImage();
                if (thumbnailImage == null) {
                    str = str2;
                    bVar = 0;
                    eVar = null;
                } else {
                    if (StringsKt.T(thumbnailImage)) {
                        thumbnailImage = null;
                    }
                    if (thumbnailImage != null) {
                        try {
                            if (StringsKt.K(thumbnailImage, str2, false)) {
                                th = null;
                                try {
                                    str = str2;
                                    try {
                                        thumbnailImage = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(thumbnailImage, str2, "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                                    } catch (Exception unused) {
                                    }
                                } catch (Exception unused2) {
                                    str = str2;
                                }
                            } else {
                                str = str2;
                                th = null;
                            }
                        } catch (Exception unused3) {
                        }
                        j jVar = this.f46676c;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw th;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                        i iVar = this.f46677d;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw th;
                        }
                        eVar = new in.swiggy.android.dls.imageloading.e(thumbnailImage, aVarA, i.c(iVar, 0, false, BucketKey$BucketKeyValue.PASSIVE, false, 27));
                        bVar = th;
                    } else {
                        str = str2;
                        bVar = 0;
                        eVar = null;
                    }
                }
                aVar = new in.swiggy.dls.common_component_kit.model.tooltip.a(doTextInfoV2C3, doTextInfoV2C4, eVar, bVar);
            } else {
                str = str2;
                aVar = null;
            }
            arrayList.add(new in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.b(doTextInfoV2C, doTextInfoV2C2, aVar, K0(contentBlockV3.getMedia())));
            str2 = str;
        }
        BalanceSummaryWidgetData balanceSummaryWidgetData = this.f46680g;
        CollapseConfig collapseConfig = balanceSummaryWidgetData.getCollapseConfig();
        DoTextInfoV2 doTextInfoV2C5 = g0.c(balanceSummaryWidgetData.getHeaderText());
        ContentBlockV2 contentBlockV4 = this.f46681h;
        DoTextInfoV2 doTextInfoV2C6 = g0.c(contentBlockV4 != null ? contentBlockV4.getText() : null);
        in.swiggy.android.dls.imageloading.e eVarK0 = K0(contentBlockV4 != null ? contentBlockV4.getMedia() : null);
        DoTextInfoV2 doTextInfoV2C7 = g0.c(contentBlockV4 != null ? contentBlockV4.getSubText() : null);
        in.swiggy.android.dls.imageloading.e eVarK1 = K0(contentBlockV4 != null ? contentBlockV4.getSubTextIcon() : null);
        DoTextInfoV2 doTextInfoV2C8 = g0.c(contentBlockV2 != null ? contentBlockV2.getText() : null);
        if (contentBlockV2 == null || (cta2 = contentBlockV2.getCta()) == null) {
            doTextInfoV2 = null;
        } else {
            String text = cta2.getText();
            if (text == null) {
                doTextInfoV3 = null;
            } else {
                if (StringsKt.T(text)) {
                    text = null;
                }
                if (text == null) {
                    doTextInfoV3 = null;
                } else {
                    CtaMetaInfo meta2 = cta2.getMeta();
                    TextColor textColorC = in.swiggy.android.dlsutils.e.c(meta2 != null ? meta2.getCtaTextColor() : null, "text_color_high_emphasis");
                    CtaMetaInfo meta3 = cta2.getMeta();
                    if (meta3 == null || (ctaTextFont = meta3.getCtaTextFont()) == null) {
                        textStyleV2 = null;
                    } else {
                        textStyleV2 = null;
                        DlsFontV2 dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(ctaTextFont, null);
                        if (dlsFontV2B0 != null) {
                            textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
                        }
                        doTextInfoV3 = new DoTextInfoV2(8, textColorC, textStyleV2L0, text);
                    }
                    textStyleV2L0 = textStyleV2;
                    doTextInfoV3 = new DoTextInfoV2(8, textColorC, textStyleV2L0, text);
                }
            }
            doTextInfoV2 = doTextInfoV3;
        }
        String ctaImage = (contentBlockV2 == null || (cta = contentBlockV2.getCta()) == null || (meta = cta.getMeta()) == null) ? null : meta.getCtaImage();
        if (ctaImage == null) {
            eVarI0 = null;
        } else {
            if (StringsKt.T(ctaImage)) {
                ctaImage = null;
            }
            if (ctaImage != null) {
                eVarI0 = I0(ctaImage);
            } else {
                eVarI0 = null;
            }
        }
        BalanceSummaryWidgetViewModel$asDataModel$1 balanceSummaryWidgetViewModel$asDataModel$1 = new BalanceSummaryWidgetViewModel$asDataModel$1(0, this, a.class, "onVideoGuideClick", "onVideoGuideClick()V", 0);
        ContentBlockV2 footer = balanceSummaryWidgetData.getFooter();
        return new in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a(doTextInfoV2C5, doTextInfoV2C6, eVarK0, doTextInfoV2C7, eVarK1, doTextInfoV2C8, doTextInfoV2, eVarI0, arrayList, balanceSummaryWidgetViewModel$asDataModel$1, g0.c(footer != null ? footer.getText() : null), collapseConfig != 0 && collapseConfig.getEnabled(), this.f46683j, new in.swiggy.android.dodigitalmenu.navigator.b(this, 2));
    }

    public final in.swiggy.android.dls.imageloading.e I0(String str) {
        j jVar = this.f46676c;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(jVar, this.b, null, null, false, false, 958);
        i iVar = this.f46677d;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.g gVarC = i.c(iVar, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
        try {
            if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        return new in.swiggy.android.dls.imageloading.e(str, aVarA, gVarC);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025  */
    /* JADX WARN: Code duplicated, block: B:21:0x0028 A[RETURN] */
    public final in.swiggy.android.dls.imageloading.e K0(Media media) {
        String id;
        String url;
        if (media == null || (id = media.getId()) == null) {
            if (media != null || (url = media.getUrl()) == null) {
                id = null;
            } else {
                if (StringsKt.T(url)) {
                    url = null;
                }
                id = url;
            }
            if (id == null) {
                return null;
            }
        } else {
            if (StringsKt.T(id)) {
                id = null;
            }
            if (id == null) {
                if (media != null) {
                    id = null;
                } else {
                    id = null;
                }
                if (id == null) {
                    return null;
                }
            }
        }
        return I0(id);
    }

    public final void M0() {
        AnalyticsData analytics = this.f46675a;
        if (analytics == null && (analytics = this.f46680g.getAnalytics()) == null) {
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f46679f;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        String screenName = analytics.getScreenName();
        String clickObjectName = analytics.getClickObjectName();
        String value = analytics.getValue();
        Integer position = analytics.getPosition();
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, clickObjectName, value, position != null ? position.intValue() : -1, analytics.getContext(), analytics.getExtraData());
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f46679f;
        if (aVar2 != null) {
            aVar2.d(cVarS);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        AnalyticsData analytics = this.f46675a;
        if (analytics == null && (analytics = this.f46680g.getAnalytics()) == null) {
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f46679f;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        String screenName = analytics.getScreenName();
        String impressionObjectName = analytics.getImpressionObjectName();
        String value = analytics.getValue();
        Integer position = analytics.getPosition();
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, impressionObjectName, value, position != null ? position.intValue() : -1, analytics.getContext(), analytics.getExtraData());
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f46679f;
        if (aVar2 != null) {
            aVar2.a(cVarS);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.f46685l = null;
        super.onRelease();
    }
}
