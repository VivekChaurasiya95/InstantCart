package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Tab f59279j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AnalyticsData f59280k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(in.swiggy.android.analytics.interfaces.a aVar, Tab tab, AnalyticsData analyticsData, boolean z, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.utils.dls.a aVar2, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3, o oVar) {
        super(aVar, tab, analyticsData, z, kVar, aVar2, aVar3, oVar);
        aVar.getClass();
        tab.getClass();
        kVar.getClass();
        aVar2.getClass();
        this.f59278i = aVar;
        this.f59279j = tab;
        this.f59280k = analyticsData;
    }

    public static boolean c(String str) {
        Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
        if (str != null) {
            return patternCompile.matcher(str).matches() || patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str)).matches();
        }
        return false;
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.k, in.swiggy.android.mxn.feature.stackedwidget.tabs.s
    public final Tab E() {
        return this.f59279j;
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.k
    public final in.swiggy.dls.componentkit.tabs.k a() {
        TextStyleV2 textStyleV2L0;
        TextStyleV2 textStyleV2L1;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        Tab tab = this.f59279j;
        String title = tab.getTitle();
        TextColor textColorP = in.swiggy.android.instamart_widgets.di.a.P(tab.getSelectedTextColor(), TextColor.COLOR_PRIMARY);
        String unselectedTextColor = tab.getUnselectedTextColor();
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b(textColorP, in.swiggy.android.instamart_widgets.di.a.P(unselectedTextColor, textColor));
        LabelFont titleSelectedFont = tab.getTitleSelectedFont();
        if (titleSelectedFont == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleSelectedFont, DlsFontV2.V2OverlineNeutralBlack)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
            textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_BLACK;
        }
        LabelFont titleUnselectedFont = tab.getTitleUnselectedFont();
        if (titleUnselectedFont == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleUnselectedFont, DlsFontV2.V2OverlineNeutralBold)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        }
        in.swiggy.dls.componentkit.tabs.o oVar = new in.swiggy.dls.componentkit.tabs.o(title, bVar, new com.google.net.cronet.okhttptransport.b(textStyleV2L0, textStyleV2L1));
        TextColor textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(tab.getSelectedBgColor(), TextColor.COLOR_BACKGROUND_PRIMARY);
        String selectedBgColor = c(tab.getSelectedBgColor()) ? tab.getSelectedBgColor() : null;
        TextColor textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(tab.getUnselectedBgColor(), textColor);
        String unselectedBgColor = c(tab.getUnselectedBgColor()) ? tab.getUnselectedBgColor() : null;
        int i2 = in.swiggy.android.mxn.n.a11y_segment_chip;
        in.swiggy.android.mvvm.services.k kVar = this.f59273e;
        return new in.swiggy.dls.componentkit.tabs.i(oVar, new in.swiggy.dls.componentkit.tabs.l(textColorP2, selectedBgColor, textColorP3, unselectedBgColor, null, null, new in.swiggy.android.dls.a(String.format(kVar.getString(i2), Arrays.copyOf(new Object[]{tab.getTitle()}, 1)), kVar.getString(in.swiggy.android.mxn.n.a11y_cta_segment_chip)), 48), tab.isSelected(), new l(this, 0), new l(this, 1), null, 32);
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.k, in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59278i;
    }

    @Override // in.swiggy.android.mxn.feature.stackedwidget.tabs.k, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f59280k;
    }
}
