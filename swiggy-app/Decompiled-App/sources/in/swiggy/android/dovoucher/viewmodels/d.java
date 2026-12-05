package in.swiggy.android.dovoucher.viewmodels;

import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Badge;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47523a;
    public final /* synthetic */ SkuData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f47524c;

    public /* synthetic */ d(SkuData skuData, b bVar, int i2) {
        this.f47523a = i2;
        this.b = skuData;
        this.f47524c = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DealInformation deal;
        Badge badge;
        DealInformation deal2;
        Badge badge2;
        int i2 = this.f47523a;
        b bVar = this.f47524c;
        SkuData skuData = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) bVar;
                SkuInfoData info = skuData.getInfo();
                Timer expiryTimer = (info == null || (deal = info.getDeal()) == null || (badge = deal.getBadge()) == null) ? null : badge.getExpiryTimer();
                if (expiryTimer == null || !Intrinsics.e(expiryTimer.getIsTimerEnabled(), Boolean.TRUE)) {
                    return null;
                }
                long expiresInSeconds = (expiryTimer.getExpiresInSeconds() * 1000) + System.currentTimeMillis();
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(expiryTimer.getColor(), "text_color_high_emphasis");
                LabelFont font = expiryTimer.getFont();
                DlsFontV2 dlsFontV2B0 = font != null ? in.swiggy.android.instamart_widgets.di.b.b0(font, null) : null;
                return new ExpiryTimerDataModel(fVar.P0(0, expiryTimer.getIcon()), expiryTimer.getPrefixText(), Long.valueOf(expiresInSeconds), textColorC, dlsFontV2B0 != null ? androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0) : null, expiryTimer.getIsTimerEnabled());
            default:
                j jVar = (j) bVar;
                SkuInfoData info2 = skuData.getInfo();
                Timer expiryTimer2 = (info2 == null || (deal2 = info2.getDeal()) == null || (badge2 = deal2.getBadge()) == null) ? null : badge2.getExpiryTimer();
                if (expiryTimer2 == null || !Intrinsics.e(expiryTimer2.getIsTimerEnabled(), Boolean.TRUE)) {
                    return null;
                }
                long expiresInSeconds2 = (expiryTimer2.getExpiresInSeconds() * 1000) + System.currentTimeMillis();
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(expiryTimer2.getColor(), "text_color_high_emphasis");
                LabelFont font2 = expiryTimer2.getFont();
                DlsFontV2 dlsFontV2B1 = font2 != null ? in.swiggy.android.instamart_widgets.di.b.b0(font2, null) : null;
                return new ExpiryTimerDataModel(jVar.Q0(0, expiryTimer2.getIcon()), expiryTimer2.getPrefixText(), Long.valueOf(expiresInSeconds2), textColorC2, dlsFontV2B1 != null ? androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1) : null, expiryTimer2.getIsTimerEnabled());
        }
    }
}
