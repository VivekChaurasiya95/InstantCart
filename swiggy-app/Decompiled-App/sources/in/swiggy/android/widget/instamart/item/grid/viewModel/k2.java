package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.dls.im.componentkit.items.Position;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class k2 extends m1 {
    public final in.swiggy.dls.im.componentkit.items.l r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, ThemeType themeType, int i4, int i5, in.swiggy.dls.im.componentkit.items.l lVar) {
        super(iMProductWithAnalytics, analyticsData, function2, dVar, function1, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, aVar2, cVar, widgetVariant, yVar, kVar2, cVar2, function3, observableInt, aVar3, z, z2, z3, z4, z5, themeType, i4, i5);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        widgetVariant.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        themeType.getClass();
        this.r2 = lVar;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.m1
    public final Pair V2(String str) {
        Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
        if (str == null || !(patternCompile.matcher(str).matches() || patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str)).matches())) {
            return super.V2(str);
        }
        int iW = in.swiggy.android.dish.dishviewmodels.h0.W(0, str);
        return new Pair(new in.swiggy.dls.im.componentkit.models.a(iW), Integer.valueOf(iW));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    public final in.swiggy.dls.im.componentkit.items.o Y2(String str, String str2) {
        Integer numValueOf;
        in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
        if (eVar != null) {
            eVar.f83812j = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        }
        if (str2 != null) {
            Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
            String str3 = (patternCompile.matcher(str2).matches() || patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str2)).matches()) ? str2 : null;
            if (str3 != null) {
                numValueOf = Integer.valueOf(in.swiggy.android.dish.dishviewmodels.h0.W(0, str3));
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        TextColor textColorC = numValueOf == null ? in.swiggy.android.dlsutils.e.c(str2, "text_color_high_emphasis") : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
        return new in.swiggy.dls.im.componentkit.items.o(str, textColorC, eVar2 != null ? eVar2.f83812j : null, numValueOf);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.m1, in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final in.swiggy.dls.im.componentkit.items.n0 l2() {
        List listC;
        String str;
        in.swiggy.dls.im.componentkit.items.n0 n0VarL2 = super.l2();
        String str2 = null;
        in.swiggy.dls.im.componentkit.items.l lVar = this.r2;
        if (lVar != null && (str = lVar.f83893m) != null && !StringsKt.T(str)) {
            str2 = str;
        }
        List list = n0VarL2.f83915e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(((in.swiggy.dls.im.componentkit.items.f0) obj) instanceof in.swiggy.dls.im.componentkit.items.e0)) {
                arrayList.add(obj);
            }
        }
        if (str2 == null || (listC = kotlin.collections.z.c(str2)) == null) {
            listC = n0VarL2.f83913c;
        }
        List list2 = listC;
        GradientDrawable.Orientation orientation = n0VarL2.f83914d;
        if (str2 != null && orientation == null) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        return in.swiggy.dls.im.componentkit.items.n0.a(n0VarL2, null, null, list2, orientation, arrayList, null, null, 0, null, null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, false, null, false, false, null, null, null, null, null, false, null, null, -29, -1, 15);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018f  */
    /* JADX WARN: Code duplicated, block: B:60:0x011b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0131  */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.m1, in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final int p2(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        in.swiggy.dls.im.componentkit.items.e eVar;
        int iN2;
        int iN;
        int iN3;
        TextStyleV2 textStyleV2;
        n0Var.getClass();
        int iP2 = super.p2(n0Var);
        Function0 function0 = n0Var.y;
        if (function0 != null && (eVar = (in.swiggy.dls.im.componentkit.items.e) function0.invoke()) != null) {
            int iN4 = eVar.f83806d != null ? N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) : 0;
            boolean z = n0Var.E;
            in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.A0;
            if ((z || n0Var.F) && n0Var.e0 == null) {
                iN4 += aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_23dp);
            }
            in.swiggy.dls.im.componentkit.items.b1 b1Var = eVar.f83813k;
            int iMax = Math.max(eVar.f83811i != null ? aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp) : 0, eVar.f83810h != null ? N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp) : 0) + iN4 + ((b1Var == null || b1Var.f83764a == null) ? 0 : N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
            in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
            int iN5 = (eVar2 == null || eVar2.f83807e == null) ? 0 : N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
            in.swiggy.dls.im.componentkit.items.e eVar3 = this.A1;
            if (eVar3 == null || (textStyleV2 = eVar3.f83808f) == null) {
                iN2 = 0;
            } else {
                float fS = r2() > 410.0f ? aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp) : aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp);
                in.swiggy.dls.im.componentkit.items.g0 g0Var = n0Var.X;
                String str = g0Var != null ? g0Var.f83828a : null;
                int iV2 = v2() - aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp);
                Typeface typefaceA = ((in.swiggy.android.commonsui.view.fonts.d) aVar.f74127e.get()).a(Font.DLSGilroyBold);
                float fK = aVar.f74130h.k(textStyleV2);
                typefaceA.getClass();
                int lineCount = 1;
                if (iV2 > 0) {
                    TextPaint textPaint = new TextPaint();
                    textPaint.setAntiAlias(true);
                    textPaint.setTextSize(fS);
                    textPaint.setTypeface(typefaceA);
                    textPaint.setLetterSpacing(fK);
                    lineCount = new StaticLayout(str, textPaint, iV2, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
                }
                int iMin = Math.min(2, lineCount);
                if (iMin == 1) {
                    iN2 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
                } else if (iMin != 2) {
                    iN2 = 0;
                } else {
                    iN2 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_24dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_25dp);
                }
            }
            in.swiggy.dls.im.componentkit.items.e eVar4 = this.A1;
            if ((eVar4 != null ? eVar4.f83808f : null) != null) {
                iN = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
            } else {
                if ((eVar4 != null ? eVar4.f83807e : null) != null) {
                    iN = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
                } else {
                    iN = 0;
                }
            }
            int iA = androidx.activity.a.a(iN5, iN2, iN, iMax);
            if (n0Var.j0 == null || n0Var.N != null) {
                iN3 = 0;
            } else {
                int iN6 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_33dp);
                int iN7 = eVar.b != null ? N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_21dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp) : 0;
                in.swiggy.dls.im.componentkit.items.b1 b1Var2 = eVar.f83805c;
                int iN8 = (b1Var2 == null || b1Var2.f83764a == null) ? 0 : N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
                int iMax2 = Math.max(iN7, iN8);
                in.swiggy.dls.im.componentkit.items.b1 b1Var3 = eVar.f83805c;
                if ((b1Var3 != null ? b1Var3.f83765c : null) != Position.BOTTOM) {
                    iN8 = 0;
                }
                iN3 = iN6 - ((iMax2 + iN8) + (iMax2 > 0 ? aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp) : 0));
                if (iN3 < 0) {
                    iN3 = 0;
                }
            }
            int iN9 = iA + iN3;
            if (eVar.f83813k != null && eVar.f83812j == null && eVar.b == null && eVar.f83805c == null && eVar.f83815m == null) {
                iN9 += aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
            }
            iP2 -= iN9;
            if (iP2 < 0) {
                return 0;
            }
        }
        return iP2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.m1, in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final List x2(Variation variation, in.swiggy.dls.im.componentkit.items.a0 a0Var, List list) {
        ArrayList arrayList;
        List list2;
        String listingDescription;
        Price price;
        FlashSalePrice flashSalePrice;
        Price price2;
        MaxSaverPrice maxSaverPrice;
        List<OfferHighlights> offerHighlights;
        if (list != null) {
            List<OfferHighlights> list3 = list;
            arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
            for (OfferHighlights offerHighlights2 : list3) {
                arrayList.add(Y2(offerHighlights2.getText(), offerHighlights2.getTextColor()));
            }
        } else {
            arrayList = null;
        }
        if (variation != null && (price2 = variation.getPrice()) != null && (maxSaverPrice = price2.getMaxSaverPrice()) != null && (offerHighlights = maxSaverPrice.getOfferHighlights()) != null) {
            List<OfferHighlights> list4 = offerHighlights;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list4, 10));
            for (OfferHighlights offerHighlights3 : list4) {
                arrayList2.add(Y2(offerHighlights3.getText(), offerHighlights3.getTextColor()));
            }
            boolean zIsEmpty = arrayList2.isEmpty();
            list2 = arrayList2;
            if (zIsEmpty) {
                list2 = null;
            }
            if (list2 == null) {
                if (a0Var != null) {
                    list2 = a0Var.f83758j;
                } else {
                    list2 = null;
                }
            }
        } else if (a0Var != null) {
            list2 = a0Var.f83758j;
        } else {
            list2 = null;
        }
        if (a0Var == null || !a0Var.f83756h || O2(variation)) {
            if (list2 == null || !(!list2.isEmpty()) || a0Var == null || !a0Var.f83752d) {
                return arrayList;
            }
            in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
            if (eVar != null) {
                eVar.f83812j = TextStyleV2.CAPTION_NEUTRAL_BOLD;
            }
            return list2;
        }
        in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
        if (eVar2 != null) {
            eVar2.f83812j = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        }
        if (variation == null || (price = variation.getPrice()) == null || (flashSalePrice = price.getFlashSalePrice()) == null || (listingDescription = flashSalePrice.getListingDescription()) == null) {
            listingDescription = "";
        }
        TextColor textColor = TextColor.SPECIAL_PRIMARY;
        in.swiggy.dls.im.componentkit.items.e eVar3 = this.A1;
        return kotlin.collections.z.c(new in.swiggy.dls.im.componentkit.items.o(8, textColor, eVar3 != null ? eVar3.f83812j : null, listingDescription));
    }
}
