package in.swiggy.android.mxn.grid.basevm;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.mxn.grid.viewmodels.a0;
import in.swiggy.android.mxn.grid.viewmodels.o;
import in.swiggy.android.mxn.grid.viewmodels.q;
import in.swiggy.android.mxn.grid.viewmodels.y;
import in.swiggy.android.mxn.j;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Style;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59349a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f59349a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SeparatorStyle bottom;
        Padding padding;
        SeparatorStyle bottom2;
        Padding padding2;
        SeparatorStyle bottom3;
        WidgetBorder top;
        String color;
        WidgetBorder bottom4;
        String color2;
        WidgetBorder top2;
        WidgetBorder bottom5;
        SeparatorStyle top3;
        SeparatorStyle top4;
        SeparatorStyle top5;
        Padding padding3;
        SeparatorStyle top6;
        Padding padding4;
        SeparatorStyle top7;
        Padding padding5;
        SeparatorStyle top8;
        Padding padding6;
        SeparatorStyle bottom6;
        SeparatorStyle bottom7;
        SeparatorStyle bottom8;
        Padding padding7;
        SeparatorStyle bottom9;
        Padding padding8;
        int i2 = this.f59349a;
        String str = "";
        boolean z = true;
        Style style = null;
        color = null;
        String color3 = null;
        color = null;
        String color4 = null;
        style = null;
        float top9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        d dVar = this.b;
        switch (i2) {
            case 0:
                SeparatorConfig separatorConfig = dVar.T.getSeparatorConfig();
                if (separatorConfig != null && (bottom = separatorConfig.getBottom()) != null && (padding = bottom.getPadding()) != null) {
                    top9 = padding.getTop();
                }
                return Integer.valueOf(dVar.I0(top9));
            case 1:
                SeparatorConfig separatorConfig2 = dVar.T.getSeparatorConfig();
                if (separatorConfig2 != null && (bottom2 = separatorConfig2.getBottom()) != null && (padding2 = bottom2.getPadding()) != null) {
                    top9 = padding2.getBottom();
                }
                return Integer.valueOf(dVar.I0(top9));
            case 2:
                SeparatorConfig separatorConfig3 = dVar.T.getSeparatorConfig();
                if (separatorConfig3 != null && (bottom3 = separatorConfig3.getBottom()) != null) {
                    style = bottom3.getStyle();
                }
                return Boolean.valueOf(style == Style.DASHED);
            case 3:
                WidgetBorderStyle borderStyle = dVar.T.getBorderStyle();
                if (borderStyle != null && (top = borderStyle.getTop()) != null && (color = top.getColor()) != null) {
                    str = color;
                }
                return Integer.valueOf(com.facebook.appevents.internal.e.Q(str, 0));
            case 4:
                WidgetBorderStyle borderStyle2 = dVar.T.getBorderStyle();
                if (borderStyle2 != null && (bottom4 = borderStyle2.getBottom()) != null && (color2 = bottom4.getColor()) != null) {
                    str = color2;
                }
                return Integer.valueOf(com.facebook.appevents.internal.e.Q(str, 0));
            case 5:
                WidgetBorderStyle borderStyle3 = dVar.T.getBorderStyle();
                if (borderStyle3 != null && (top2 = borderStyle3.getTop()) != null) {
                    top9 = top2.getHeight();
                }
                return Integer.valueOf(dVar.I0(top9));
            case 6:
                WidgetBorderStyle borderStyle4 = dVar.T.getBorderStyle();
                if (borderStyle4 != null && (bottom5 = borderStyle4.getBottom()) != null) {
                    top9 = bottom5.getHeight();
                }
                return Integer.valueOf(dVar.I0(top9));
            case 7:
                ObservableInt observableInt = dVar.d2;
                ObservableBoolean observableBoolean = dVar.c2;
                observableInt.f(observableInt.b == 0 ? 8 : 0);
                if (observableBoolean != null && observableBoolean.b) {
                    dVar.f59362m.a(dVar.f59359j);
                }
                if (observableBoolean != null) {
                    observableBoolean.f(!observableBoolean.b);
                }
                return Unit.f87273a;
            case 8:
                return Boolean.valueOf(dVar.C);
            case 9:
                SeparatorConfig separatorConfig4 = dVar.T.getSeparatorConfig();
                if (separatorConfig4 != null && (top3 = separatorConfig4.getTop()) != null) {
                    color4 = top3.getColor();
                }
                return Integer.valueOf(com.facebook.appevents.internal.e.Q(color4, 0));
            case 10:
                return new a0(dVar.T.getScrollDotIndicator(), dVar.f59360k, dVar.I.size(), dVar.p2, dVar.F2, dVar.A2, dVar.k1(), new in.swiggy.android.mvvm.viewmodels.address.e(dVar, 3));
            case 11:
                return new in.swiggy.android.mxn.grid.viewmodels.gridPageIndicator.c(dVar.I.size(), dVar.T.getPageIndicator(), dVar.p2, dVar.f59360k, dVar.f59354e, dVar.s);
            case 12:
                in.swiggy.android.commons.utils.contextservice.c cVar = dVar.f59360k;
                Padding padding9 = dVar.r2;
                String backgroundAsset = dVar.G.getLayout().getBackgroundAsset();
                return in.swiggy.android.commons.utils.contextservice.c.i((((in.swiggy.android.commons.utils.contextservice.b) dVar.f59360k).b.d() - dVar.I0(padding9.getLeft())) - dVar.I0(padding9.getRight()), 0, 192, cVar, dVar.r, backgroundAsset == null ? "" : backgroundAsset, false, false);
            case 13:
                return new in.swiggy.android.mxn.grid.utils.a(dVar.G.getLayout().getForegroundAsset(), dVar.f59360k, dVar.r);
            case 14:
                CTA ctaC = ((in.swiggy.android.mxn.grid.utils.a) dVar.P2.getF87262a()).c();
                if (ctaC != null) {
                    dVar.V0(null, ctaC.getType(), ctaC.getLink());
                }
                return Unit.f87273a;
            case 15:
                dVar.f59355f.getClass();
                return dVar.f59352c.f(j.bg_1dp_offer_v4_grid_border);
            case 16:
                in.swiggy.android.widget.commons.grid.a aVar = dVar.I2;
                if (!(aVar instanceof o) && !(aVar instanceof q)) {
                    ArrayList arrayList = dVar.I;
                    if (arrayList == null || !arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.widget.item.meals.c) {
                            }
                        }
                        z = false;
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 17:
                SeparatorConfig separatorConfig5 = dVar.T.getSeparatorConfig();
                if (separatorConfig5 != null && (top4 = separatorConfig5.getTop()) != null) {
                    top9 = top4.getHeight();
                }
                return Integer.valueOf(dVar.I0(top9));
            case 18:
                SeparatorConfig separatorConfig6 = dVar.T.getSeparatorConfig();
                if (separatorConfig6 != null && (top5 = separatorConfig6.getTop()) != null && (padding3 = top5.getPadding()) != null) {
                    top9 = padding3.getLeft();
                }
                return Integer.valueOf(dVar.I0(top9));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                SeparatorConfig separatorConfig7 = dVar.T.getSeparatorConfig();
                if (separatorConfig7 != null && (top6 = separatorConfig7.getTop()) != null && (padding4 = top6.getPadding()) != null) {
                    top9 = padding4.getRight();
                }
                return Integer.valueOf(dVar.I0(top9));
            case 20:
                SeparatorConfig separatorConfig8 = dVar.T.getSeparatorConfig();
                if (separatorConfig8 != null && (top7 = separatorConfig8.getTop()) != null && (padding5 = top7.getPadding()) != null) {
                    top9 = padding5.getTop();
                }
                return Integer.valueOf(dVar.I0(top9));
            case 21:
                SeparatorConfig separatorConfig9 = dVar.T.getSeparatorConfig();
                if (separatorConfig9 != null && (top8 = separatorConfig9.getTop()) != null && (padding6 = top8.getPadding()) != null) {
                    top9 = padding6.getBottom();
                }
                return Integer.valueOf(dVar.I0(top9));
            case 22:
                SeparatorConfig separatorConfig10 = dVar.T.getSeparatorConfig();
                if (separatorConfig10 != null && (bottom6 = separatorConfig10.getBottom()) != null) {
                    color3 = bottom6.getColor();
                }
                return Integer.valueOf(com.facebook.appevents.internal.e.Q(color3, 0));
            case 23:
                SeparatorConfig separatorConfig11 = dVar.T.getSeparatorConfig();
                if (separatorConfig11 != null && (bottom7 = separatorConfig11.getBottom()) != null) {
                    top9 = bottom7.getHeight();
                }
                return Integer.valueOf(dVar.I0(top9));
            case 24:
                SeparatorConfig separatorConfig12 = dVar.T.getSeparatorConfig();
                if (separatorConfig12 != null && (bottom8 = separatorConfig12.getBottom()) != null && (padding7 = bottom8.getPadding()) != null) {
                    top9 = padding7.getLeft();
                }
                return Integer.valueOf(dVar.I0(top9));
            case 25:
                int iI0 = dVar.Z1.I0() + dVar.M0() + dVar.w2 + dVar.y2;
                in.swiggy.android.widget.commons.cardheader.c cVar2 = dVar.i2;
                int i3 = cVar2.f69540c + cVar2.b + iI0;
                y yVar = dVar.B2;
                return Integer.valueOf(yVar.q + yVar.p + yVar.f59742l + i3);
            default:
                SeparatorConfig separatorConfig13 = dVar.T.getSeparatorConfig();
                if (separatorConfig13 != null && (bottom9 = separatorConfig13.getBottom()) != null && (padding8 = bottom9.getPadding()) != null) {
                    top9 = padding8.getRight();
                }
                return Integer.valueOf(dVar.I0(top9));
        }
    }
}
