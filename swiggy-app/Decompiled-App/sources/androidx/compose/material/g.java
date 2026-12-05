package androidx.compose.material;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.compose.screen.host.fc;
import in.swiggy.android.compose.screen.host.gc;
import in.swiggy.android.compose.screen.host.ne;
import in.swiggy.android.compose.screen.host.sf;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.feature.home.stackedwidget.StackedItemViewPager;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5602a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5605e;

    public /* synthetic */ g(FrameLayout frameLayout, StackedItemViewPager stackedItemViewPager, int i2, in.swiggy.android.feature.home.stackedwidget.e eVar) {
        this.f5602a = 4;
        this.f5603c = frameLayout;
        this.f5604d = stackedItemViewPager;
        this.b = i2;
        this.f5605e = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String screenName;
        String itemId;
        String strValueOf;
        String str;
        String context;
        Map<String, String> extraData;
        String str2;
        String strM;
        Map<String, String> extraData2;
        String str3;
        Map<String, String> extraData3;
        Price price;
        Price price2;
        String value;
        int i2 = this.f5602a;
        int i3 = 0;
        int i4 = 1;
        Object obj2 = this.f5604d;
        int i5 = this.b;
        Object obj3 = this.f5605e;
        Object obj4 = this.f5603c;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) obj4;
                androidx.compose.ui.layout.b1 b1Var = (androidx.compose.ui.layout.b1) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    List list = (List) arrayList.get(i6);
                    int size2 = list.size();
                    int[] iArr = new int[size2];
                    int i7 = 0;
                    while (i7 < size2) {
                        iArr[i7] = ((androidx.compose.ui.layout.t1) list.get(i7)).f7711a + (i7 < list.size() - 1 ? b1Var.S(8.0f) : 0);
                        i7++;
                    }
                    int[] iArr2 = new int[size2];
                    int i8 = 0;
                    for (int i9 = 0; i9 < size2; i9++) {
                        i8 += iArr[i9];
                    }
                    int i10 = i5 - i8;
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < size2) {
                        int i13 = iArr[i11];
                        iArr2[i12] = i10;
                        i10 += i13;
                        i11++;
                        i12++;
                    }
                    int size3 = list.size();
                    for (int i14 = 0; i14 < size3; i14++) {
                        s1Var.f((androidx.compose.ui.layout.t1) list.get(i14), iArr2[i14], ((Number) arrayList2.get(i6)).intValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                }
                return Unit.f87273a;
            case 1:
                kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) obj4;
                androidx.compose.foundation.lazy.grid.h hVar = (androidx.compose.foundation.lazy.grid.h) obj;
                hVar.getClass();
                hVar.n(bVar.size(), new ne(new in.swiggy.android.accounts.components.ui.header.f(28), bVar, 4), new in.swiggy.android.compose.screen.host.b4(new sf(i5, i3), bVar, i4), new fc(bVar, i4), new androidx.compose.runtime.internal.f(new gc(bVar, (in.swiggy.android.widget.compose.factory.a) obj2, (in.swiggy.android.widget.compose.kit.k0) obj3, i4), true, -1942245546));
                return Unit.f87273a;
            case 2:
                String strValueOf2 = (String) obj4;
                Context context2 = (Context) obj2;
                Function0 function0 = (Function0) obj3;
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                if (strValueOf2 == null) {
                    if (i5 == 0) {
                        strValueOf2 = context2.getString(in.swiggy.android.dls.p.add_button_description);
                        strValueOf2.getClass();
                    } else {
                        strValueOf2 = String.valueOf(i5);
                    }
                }
                androidx.compose.ui.semantics.y.h(b0Var, strValueOf2);
                if (i5 == 0) {
                    androidx.compose.ui.semantics.y.e(b0Var, context2.getString(in.swiggy.android.dls.p.add_button_description), new in.swiggy.android.composer.feature.voiceSearch.ui.f(10, function0));
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.android.dls.span.e eVar = (in.swiggy.android.dls.span.e) obj4;
                SpannableStringBuilder spannableStringBuilder = eVar.b;
                ImageSpan imageSpan = (ImageSpan) obj2;
                TextColor textColor = (TextColor) obj3;
                Context context3 = (Context) obj;
                context3.getClass();
                if (textColor != null) {
                    Resources.Theme theme = context3.getTheme();
                    theme.getClass();
                    imageSpan.getDrawable().setColorFilter(context3.getColor(kotlin.jvm.internal.m.O(theme, textColor.getColorAttr())), PorterDuff.Mode.SRC_ATOP);
                }
                eVar.f45195a = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(imageSpan, eVar.f45195a, spannableStringBuilder.length(), i5);
                return Unit.f87273a;
            case 4:
                FrameLayout frameLayout = (FrameLayout) obj4;
                StackedItemViewPager stackedItemViewPager = (StackedItemViewPager) obj2;
                in.swiggy.android.feature.home.stackedwidget.e eVar2 = (in.swiggy.android.feature.home.stackedwidget.e) obj3;
                in.swiggy.android.mxn.databinding.n2 n2Var = (in.swiggy.android.mxn.databinding.n2) obj;
                int i15 = StackedItemViewPager.f49067j;
                n2Var.getClass();
                View view = n2Var.f10142e;
                if (frameLayout.getChildCount() == 0) {
                    frameLayout.addView(view);
                }
                stackedItemViewPager.f49074h.put(String.valueOf(frameLayout.hashCode()), n2Var);
                stackedItemViewPager.d((in.swiggy.android.mvvm.base.a) stackedItemViewPager.f49073g.get(i5), n2Var);
                eVar2.invoke();
                return Unit.f87273a;
            case 5:
                in.swiggy.android.widget.clustercard.itemwidget.r rVar = (in.swiggy.android.widget.clustercard.itemwidget.r) obj4;
                Set set = (Set) obj2;
                String str4 = (String) obj3;
                if (((Boolean) obj).booleanValue()) {
                    String str5 = !set.contains(str4) ? "click-item-select" : "click-item-deselect";
                    AnalyticsData analyticsData = rVar.f69426c.getData().getAnalyticsData();
                    if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                        screenName = rVar.b;
                    }
                    String str6 = screenName;
                    String str7 = (analyticsData == null || (value = analyticsData.getValue()) == null) ? "-" : value;
                    String strValueOf3 = String.valueOf(rVar.f69425a);
                    Variation variation = (Variation) CollectionsKt.firstOrNull(rVar.d1().getVariations());
                    if (variation == null || (itemId = variation.getItemId()) == null) {
                        itemId = "-";
                    }
                    double discounted = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    double actual = (variation == null || (price2 = variation.getPrice()) == null) ? 0.0d : price2.getActual();
                    if (variation != null && (price = variation.getPrice()) != null) {
                        discounted = price.getDiscounted();
                    }
                    in.swiggy.android.imCart.e0 cart = rVar.f69430g.getCart();
                    if (cart instanceof in.swiggy.android.imCart.c0) {
                        Iterator it = ((in.swiggy.android.imCart.c0) cart).f52017a.b.iterator();
                        while (it.hasNext()) {
                            i3 += ((in.swiggy.android.imCart.data.l) it.next()).f52280i;
                        }
                        strValueOf = String.valueOf(i3);
                    } else {
                        strValueOf = "0";
                    }
                    if (analyticsData == null || (extraData3 = analyticsData.getExtraData()) == null || (str = extraData3.get("sla")) == null) {
                        str = "-";
                    }
                    LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("campaignName", "RS_X_DEAL"), new Pair("itemId", itemId), new Pair("items_selected_num", String.valueOf(i5)), new Pair("item_price", String.valueOf(actual)), new Pair("offer_price", String.valueOf(discounted)), new Pair("cartValue", strValueOf), new Pair("sla", str), new Pair("bl", "IM"), new Pair("itemWidgetType", "VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2"));
                    if (analyticsData != null && (extraData2 = analyticsData.getExtraData()) != null && (str3 = extraData2.get("pathwayTabVal")) != null) {
                        linkedHashMapI.put("pathwayTabVal", str3);
                    }
                    if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null && (str2 = extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) != null && (strM = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.m(str2)) != null) {
                        linkedHashMapI.put("l1NodeVal", strM);
                    }
                    rVar.Q0(linkedHashMapI);
                    HashMap map = rVar.n;
                    if (map != null) {
                        linkedHashMapI.putAll(map);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = rVar.f69434k.b;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList3.addAll(arrayList4);
                    Iterator it2 = arrayList3.iterator();
                    it2.getClass();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        next.getClass();
                        ((HashMap) next).remove("itemId");
                    }
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                    String strN = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList3);
                    if (StringsKt.T(strN)) {
                        strN = null;
                    }
                    if (strN != null) {
                        linkedHashMapI.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, strN);
                    }
                    rVar.f69435l.d(rVar.f69435l.i(str6, str5, str7, strValueOf3, (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context, linkedHashMapI));
                }
                return Unit.f87273a;
            default:
                List list2 = (List) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                androidx.compose.ui.layout.s1 s1Var2 = (androidx.compose.ui.layout.s1) obj;
                s1Var2.getClass();
                for (Object obj5 : (ArrayList) obj4) {
                    int i16 = i3 + 1;
                    if (i3 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) obj5;
                    in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a aVar = (in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a) list2.get(i3);
                    int i17 = t1Var.f7711a;
                    int i18 = (i5 - i17) + ((int) aVar.b);
                    int i19 = t1Var.b;
                    double radians = Math.toRadians(aVar.f82489c);
                    androidx.compose.ui.layout.s1.k(s1Var2, t1Var, i18, ((Number) arrayList5.get(i3)).intValue() + ((int) ((((float) ((((double) i17) * Math.abs(Math.sin(radians))) + (((double) i19) * Math.abs(Math.cos(radians))))) - t1Var.b) / 2.0f)));
                    i3 = i16;
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ g(Object obj, int i2, Object obj2, Object obj3, int i3) {
        this.f5602a = i3;
        this.f5603c = obj;
        this.b = i2;
        this.f5604d = obj2;
        this.f5605e = obj3;
    }

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f5602a = i3;
        this.f5603c = obj;
        this.f5604d = obj2;
        this.f5605e = obj3;
        this.b = i2;
    }

    public /* synthetic */ g(ArrayList arrayList, Object obj, int i2, ArrayList arrayList2, int i3) {
        this.f5602a = i3;
        this.f5603c = arrayList;
        this.f5605e = obj;
        this.b = i2;
        this.f5604d = arrayList2;
    }
}
