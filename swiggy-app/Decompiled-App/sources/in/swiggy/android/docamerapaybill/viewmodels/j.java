package in.swiggy.android.docamerapaybill.viewmodels;

import in.swiggy.android.apputils.g0;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.AccessInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.ScanBoxEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.ScanWidgetEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.deals.datamodels.CtaType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends in.swiggy.android.landingkit.viewmodels.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScanWidgetEntity f45479a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f45480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f45481d;

    public j(ScanWidgetEntity scanWidgetEntity, String str) {
        str.getClass();
        this.f45479a = scanWidgetEntity;
        this.b = str;
    }

    public final in.swiggy.dls.componentkit.scanwidget.datamodel.c F0() {
        in.swiggy.dls.componentkit.scanwidget.datamodel.b bVar;
        CornerRadius cornerRadius;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar;
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar2;
        in.swiggy.dls.componentkit.deals.datamodels.a aVar3;
        in.swiggy.dls.componentkit.deals.datamodels.a aVar4;
        ScanWidgetEntity scanWidgetEntity = this.f45479a;
        ScanBoxEntity scanBox = scanWidgetEntity.getData().getScanBox();
        in.swiggy.dls.componentkit.scanwidget.datamodel.a aVar5 = null;
        in.swiggy.dls.componentkit.deals.datamodels.a aVar6 = null;
        if (scanBox != null) {
            ContainerStyleV2 containerStyle = scanBox.getContainerStyle();
            if (containerStyle != null) {
                in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius2 = containerStyle.getCornerRadius();
                Float fValueOf = cornerRadius2 != null ? Float.valueOf(cornerRadius2.getTopLeft()) : null;
                in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius3 = containerStyle.getCornerRadius();
                Float fValueOf2 = cornerRadius3 != null ? Float.valueOf(cornerRadius3.getTopRight()) : null;
                in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius4 = containerStyle.getCornerRadius();
                Float fValueOf3 = cornerRadius4 != null ? Float.valueOf(cornerRadius4.getBottomLeft()) : null;
                in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius5 = containerStyle.getCornerRadius();
                cornerRadius = new CornerRadius(fValueOf, fValueOf2, fValueOf3, cornerRadius5 != null ? Float.valueOf(cornerRadius5.getBottomRight()) : null);
            } else {
                cornerRadius = null;
            }
            AccessInfoEntity cameraAccess = scanBox.getCameraAccess();
            if (cameraAccess != null) {
                DoTextInfoV2 doTextInfoV2C = g0.c(cameraAccess.getText());
                DoTextInfoV2 doTextInfoV2C2 = g0.c(cameraAccess.getSubText());
                CTA cta = cameraAccess.getCta();
                if (cta != null) {
                    String text = cta.getText();
                    if (text == null) {
                        text = "";
                    }
                    String link = cta.getLink();
                    if (link == null) {
                        link = "";
                    }
                    aVar4 = new in.swiggy.dls.componentkit.deals.datamodels.a(text, link, CtaType.Secondary, new in.swiggy.android.discovery.utils.cache.c(27));
                } else {
                    aVar4 = null;
                }
                aVar = new in.swiggy.dls.componentkit.scanwidget.datamodel.a(doTextInfoV2C, doTextInfoV2C2, aVar4);
            } else {
                aVar = null;
            }
            AccessInfoEntity cameraAccessV2 = scanBox.getCameraAccessV2();
            if (cameraAccessV2 != null) {
                DoTextInfoV2 doTextInfoV2C3 = g0.c(cameraAccessV2.getText());
                DoTextInfoV2 doTextInfoV2C4 = g0.c(cameraAccessV2.getSubText());
                CTA cta2 = cameraAccessV2.getCta();
                if (cta2 != null) {
                    String text2 = cta2.getText();
                    if (text2 == null) {
                        text2 = "";
                    }
                    String link2 = cta2.getLink();
                    if (link2 == null) {
                        link2 = "";
                    }
                    aVar3 = new in.swiggy.dls.componentkit.deals.datamodels.a(text2, link2, CtaType.Secondary, new in.swiggy.android.discovery.utils.cache.c(28));
                } else {
                    aVar3 = null;
                }
                aVar2 = new in.swiggy.dls.componentkit.scanwidget.datamodel.a(doTextInfoV2C3, doTextInfoV2C4, aVar3);
            } else {
                aVar2 = null;
            }
            bVar = new in.swiggy.dls.componentkit.scanwidget.datamodel.b(cornerRadius, aVar, aVar2);
        } else {
            bVar = null;
        }
        AccessInfoEntity errorState = scanWidgetEntity.getData().getErrorState();
        if (errorState != null) {
            DoTextInfoV2 doTextInfoV2C5 = g0.c(errorState.getText());
            DoTextInfoV2 doTextInfoV2C6 = g0.c(errorState.getSubText());
            CTA cta3 = errorState.getCta();
            if (cta3 != null) {
                String text3 = cta3.getText();
                if (text3 == null) {
                    text3 = "";
                }
                String link3 = cta3.getLink();
                aVar6 = new in.swiggy.dls.componentkit.deals.datamodels.a(text3, link3 != null ? link3 : "", CtaType.Disabled, new in.swiggy.android.discovery.utils.cache.c(29));
            }
            aVar5 = new in.swiggy.dls.componentkit.scanwidget.datamodel.a(doTextInfoV2C5, doTextInfoV2C6, aVar6);
        }
        return new in.swiggy.dls.componentkit.scanwidget.datamodel.c(bVar, aVar5, new i(this, 0), new i(this, 1));
    }

    public final in.swiggy.android.analytics.interfaces.a I0() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f45481d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    @Override // in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String impressionObjectName;
        String value;
        AnalyticsData analyticsData = this.f45479a.getAnalyticsData();
        in.swiggy.android.analytics.interfaces.a aVarI0 = I0();
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "scan-qr-page";
        }
        String str = impressionObjectName;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "scanning_qr_code";
        }
        I0().a(aVarI0.f(0, this.b, str, value, analyticsData != null ? analyticsData.getContext() : null));
    }
}
