package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import defpackage.w;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public class k implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59270a;
    public final Tab b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f59271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f59272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f59274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a f59275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f59276h;

    public k(in.swiggy.android.analytics.interfaces.a aVar, Tab tab, AnalyticsData analyticsData, boolean z, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2, Function1 function1) {
        aVar.getClass();
        tab.getClass();
        kVar.getClass();
        hVar.getClass();
        this.f59270a = aVar;
        this.b = tab;
        this.f59271c = analyticsData;
        this.f59272d = z;
        this.f59273e = kVar;
        this.f59274f = hVar;
        this.f59275g = aVar2;
        this.f59276h = function1;
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public Tab E() {
        return this.b;
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final void N(boolean z) {
        E().setSelected(z);
    }

    public in.swiggy.dls.componentkit.tabs.k a() {
        TextStyleV2 textStyleV2L0;
        TextStyleV2 textStyleV2L1;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        TextStyleV2 textStyleV2L2;
        TextStyleV2 textStyleV2L3;
        TextStyleV2 textStyleV2L4;
        TextStyleV2 textStyleV2L5;
        DlsFontV2 dlsFontV2B2;
        DlsFontV2 dlsFontV2B3;
        DlsFontV2 dlsFontV2B4;
        DlsFontV2 dlsFontV2B5;
        boolean z = this.f59272d;
        in.swiggy.android.mvvm.services.k kVar = this.f59273e;
        final int i2 = 1;
        if (!z) {
            String title = E().getTitle();
            TextColor textColorP = in.swiggy.android.instamart_widgets.di.a.P(E().getSelectedTextColor(), TextColor.COLOR_PRIMARY);
            String unselectedTextColor = E().getUnselectedTextColor();
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b(textColorP, in.swiggy.android.instamart_widgets.di.a.P(unselectedTextColor, textColor));
            LabelFont titleSelectedFont = E().getTitleSelectedFont();
            if (titleSelectedFont == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleSelectedFont, DlsFontV2.V2Body3NeutralBold)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                textStyleV2L0 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            }
            LabelFont titleUnselectedFont = E().getTitleUnselectedFont();
            if (titleUnselectedFont == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleUnselectedFont, DlsFontV2.V2Body3NeutralMedium)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                textStyleV2L1 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            }
            in.swiggy.dls.componentkit.tabs.o oVar = new in.swiggy.dls.componentkit.tabs.o(title, bVar, new com.google.net.cronet.okhttptransport.b(textStyleV2L0, textStyleV2L1));
            in.swiggy.dls.componentkit.tabs.l lVar = new in.swiggy.dls.componentkit.tabs.l(in.swiggy.android.instamart_widgets.di.a.P(E().getSelectedBgColor(), TextColor.COLOR_BACKGROUND_PRIMARY), null, in.swiggy.android.instamart_widgets.di.a.P(E().getUnselectedBgColor(), textColor), null, null, null, new in.swiggy.android.dls.a(String.format(kVar.getString(in.swiggy.android.mxn.n.a11y_segment_chip), Arrays.copyOf(new Object[]{E().getTitle()}, 1)), kVar.getString(in.swiggy.android.mxn.n.a11y_cta_segment_chip)), 58);
            boolean zIsSelected = E().isSelected();
            final int i3 = 2;
            Function0 function0 = new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.j
                public final /* synthetic */ k b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    k kVar2 = this.b;
                    switch (i4) {
                        case 0:
                            kVar2.f59276h.invoke(kVar2.E().getId());
                            break;
                        case 1:
                            kVar2.onClick();
                            break;
                        case 2:
                            kVar2.f59276h.invoke(kVar2.E().getId());
                            break;
                        default:
                            kVar2.onClick();
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            final int i4 = 3;
            return new in.swiggy.dls.componentkit.tabs.i(oVar, lVar, zIsSelected, function0, new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.j
                public final /* synthetic */ k b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    k kVar2 = this.b;
                    switch (i5) {
                        case 0:
                            kVar2.f59276h.invoke(kVar2.E().getId());
                            break;
                        case 1:
                            kVar2.onClick();
                            break;
                        case 2:
                            kVar2.f59276h.invoke(kVar2.E().getId());
                            break;
                        default:
                            kVar2.onClick();
                            break;
                    }
                    return Unit.f87273a;
                }
            }, null, 96);
        }
        String title2 = E().getTitle();
        String selectedTextColor = E().getSelectedTextColor();
        TextColor textColor2 = TextColor.COLOR_PRIMARY;
        TextColor textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(selectedTextColor, textColor2);
        String unselectedTextColor2 = E().getUnselectedTextColor();
        TextColor textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS;
        com.google.net.cronet.okhttptransport.b bVar2 = new com.google.net.cronet.okhttptransport.b(textColorP2, in.swiggy.android.instamart_widgets.di.a.P(unselectedTextColor2, textColor3));
        LabelFont titleSelectedFont2 = E().getTitleSelectedFont();
        if (titleSelectedFont2 == null || (dlsFontV2B5 = in.swiggy.android.instamart_widgets.di.b.b0(titleSelectedFont2, DlsFontV2.V2CaptionNeutralBold)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B5)) == null) {
            textStyleV2L2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        }
        LabelFont titleUnselectedFont2 = E().getTitleUnselectedFont();
        if (titleUnselectedFont2 == null || (dlsFontV2B4 = in.swiggy.android.instamart_widgets.di.b.b0(titleUnselectedFont2, DlsFontV2.V2CaptionNeutralBold)) == null || (textStyleV2L3 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B4)) == null) {
            textStyleV2L3 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        }
        in.swiggy.dls.componentkit.tabs.o oVar2 = new in.swiggy.dls.componentkit.tabs.o(title2, bVar2, new com.google.net.cronet.okhttptransport.b(textStyleV2L2, textStyleV2L3));
        String subTitle = E().getSubTitle();
        if (subTitle == null) {
            subTitle = "";
        }
        com.google.net.cronet.okhttptransport.b bVar3 = new com.google.net.cronet.okhttptransport.b(in.swiggy.android.instamart_widgets.di.a.P(E().getSelectedTextColor(), textColor2), in.swiggy.android.instamart_widgets.di.a.P(E().getUnselectedTextColor(), textColor3));
        LabelFont subTitleSelectedFont = E().getSubTitleSelectedFont();
        if (subTitleSelectedFont == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(subTitleSelectedFont, DlsFontV2.V2Body2NeutralBold)) == null || (textStyleV2L4 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) {
            textStyleV2L4 = TextStyleV2.OVERLINE_NEUTRAL_BLACK;
        }
        LabelFont subTitleSelectedFont2 = E().getSubTitleSelectedFont();
        if (subTitleSelectedFont2 == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(subTitleSelectedFont2, DlsFontV2.V2Body2NeutralBold)) == null || (textStyleV2L5 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) {
            textStyleV2L5 = TextStyleV2.OVERLINE_NEUTRAL_BLACK;
        }
        in.swiggy.dls.componentkit.tabs.o oVar3 = new in.swiggy.dls.componentkit.tabs.o(subTitle, bVar3, new com.google.net.cronet.okhttptransport.b(textStyleV2L4, textStyleV2L5));
        final int i5 = 0;
        return new in.swiggy.dls.componentkit.tabs.j(oVar2, oVar3, new in.swiggy.dls.componentkit.tabs.l(in.swiggy.android.instamart_widgets.di.a.P(E().getSelectedBgColor(), TextColor.COLOR_BACKGROUND_PRIMARY), null, in.swiggy.android.instamart_widgets.di.a.P(E().getUnselectedBgColor(), TextColor.TEXT_COLOR_HIGH_EMPHASIS), null, null, null, new in.swiggy.android.dls.a(String.format(kVar.getString(in.swiggy.android.mxn.n.a11y_segment_chip), Arrays.copyOf(new Object[]{w.m(E().getTitle(), " ", E().getSubTitle())}, 1)), kVar.getString(in.swiggy.android.mxn.n.a11y_cta_segment_chip)), 58), b(E().getSelectedMediaDetails()), b(E().getUnselectedMediaDetails()), E().isSelected(), new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                k kVar2 = this.b;
                switch (i6) {
                    case 0:
                        kVar2.f59276h.invoke(kVar2.E().getId());
                        break;
                    case 1:
                        kVar2.onClick();
                        break;
                    case 2:
                        kVar2.f59276h.invoke(kVar2.E().getId());
                        break;
                    default:
                        kVar2.onClick();
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.tabs.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i2;
                k kVar2 = this.b;
                switch (i6) {
                    case 0:
                        kVar2.f59276h.invoke(kVar2.E().getId());
                        break;
                    case 1:
                        kVar2.onClick();
                        break;
                    case 2:
                        kVar2.f59276h.invoke(kVar2.E().getId());
                        break;
                    default:
                        kVar2.onClick();
                        break;
                }
                return Unit.f87273a;
            }
        }, null);
    }

    public final in.swiggy.dls.componentkit.tabs.g b(MediaItem mediaItem) {
        in.swiggy.android.lottieloader.m mVar;
        if (mediaItem instanceof MediaItem.ImageMediaItem) {
            return new in.swiggy.dls.componentkit.tabs.e(((MediaItem.ImageMediaItem) mediaItem).getAssetId(), new in.swiggy.android.dls.imageloading.a(this.f59274f, this.f59275g), in.swiggy.android.mxn.j.tab_placeholder);
        }
        if (!(mediaItem instanceof MediaItem.LottieMediaItem)) {
            return in.swiggy.dls.componentkit.tabs.d.f82132a;
        }
        MediaItem.LottieMediaItem lottieMediaItem = (MediaItem.LottieMediaItem) mediaItem;
        LottieRepeatMode repeatMode = lottieMediaItem.getRepeatMode();
        int repeatCount = lottieMediaItem.getRepeatCount();
        repeatMode.getClass();
        int i2 = in.swiggy.android.lottieloader.i.f55611a[repeatMode.ordinal()];
        if (i2 != 1) {
            mVar = i2 != 2 ? new in.swiggy.android.lottieloader.m(repeatCount, 1) : new in.swiggy.android.lottieloader.m(Integer.MAX_VALUE, 2);
        } else {
            mVar = new in.swiggy.android.lottieloader.m(-1, 1);
        }
        return new in.swiggy.dls.componentkit.tabs.f(lottieMediaItem.getResource(), mVar.f55624a, mVar.b, in.swiggy.android.mxn.j.tab_placeholder);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public in.swiggy.android.analytics.interfaces.a k() {
        return this.f59270a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public AnalyticsData l() {
        return this.f59271c;
    }
}
