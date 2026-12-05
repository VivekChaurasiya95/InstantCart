package in.swiggy.android.widget.dish.compose.factory;

import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.LayoutStyleType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.dish.compose.kit.DishBadgeSlotPosition;
import in.swiggy.android.widget.dish.compose.kit.a0;
import in.swiggy.android.widget.dish.compose.kit.b0;
import in.swiggy.android.widget.dynamic.widget.compose.kit.DwBadgeSeparatorUi$Kind;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70767a;
    public final /* synthetic */ i b;

    public /* synthetic */ a(i iVar, int i2) {
        this.f70767a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a0 a0Var;
        a0 a0Var2;
        in.swiggy.android.widget.dynamic.widget.compose.kit.b bVar;
        TextStyleV2 textStyleV2L0;
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        in.swiggy.android.widget.dynamic.widget.compose.kit.a aVar;
        int i2 = this.f70767a;
        boolean z = false;
        int i3 = 1;
        i iVar = this.b;
        switch (i2) {
            case 0:
                Object value = iVar.C.getValue();
                b0 b0Var = value instanceof b0 ? (b0) value : null;
                if (b0Var == null || (a0Var = b0Var.f70858h) == null || a0Var.p != 0) {
                    iVar.E = DishComposeViewModel$HostCartTransition.Increased;
                } else {
                    iVar.E = DishComposeViewModel$HostCartTransition.Added;
                }
                return Unit.f87273a;
            case 1:
                iVar.E = DishComposeViewModel$HostCartTransition.Increased;
                return Unit.f87273a;
            case 2:
                Object value2 = iVar.C.getValue();
                b0 b0Var2 = value2 instanceof b0 ? (b0) value2 : null;
                if (b0Var2 != null && (a0Var2 = b0Var2.f70858h) != null && a0Var2.p == 1) {
                    iVar.E = DishComposeViewModel$HostCartTransition.Removed;
                }
                return Unit.f87273a;
            case 3:
                if (!((Boolean) iVar.y.getF87262a()).booleanValue()) {
                    return p0.c();
                }
                in.swiggy.android.widget.dynamic.widget.compose.factory.c cVar = iVar.s;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Pair pair : i.F) {
                    DishBadgeSlotPosition dishBadgeSlotPosition = (DishBadgeSlotPosition) pair.f87263a;
                    in.swiggy.android.tejas.commons.oldapi.models.menu.d dVar = (in.swiggy.android.tejas.commons.oldapi.models.menu.d) s.h(s.m(s.f(CollectionsKt.L((List) pair.b), new b(iVar, i3)), new b(iVar, 2)));
                    if (dVar != null && !dVar.a().isEmpty()) {
                        HashSet hashSet = new HashSet();
                        List<in.swiggy.android.tejas.commons.oldapi.models.menu.e> listA = dVar.a();
                        ArrayList arrayList = new ArrayList();
                        for (in.swiggy.android.tejas.commons.oldapi.models.menu.e eVar : listA) {
                            if (hashSet.add(eVar.c())) {
                                AnalyticsData analyticsDataA = eVar.a();
                                if (analyticsDataA != null) {
                                    in.swiggy.android.analytics.interfaces.a aVar2 = iVar.b;
                                    String screenName = analyticsDataA.getScreenName();
                                    String impressionObjectName = analyticsDataA.getImpressionObjectName();
                                    String value3 = analyticsDataA.getValue();
                                    Integer position = analyticsDataA.getPosition();
                                    int iIntValue = position != null ? position.intValue() : iVar.f70778c;
                                    String context = analyticsDataA.getContext();
                                    if (context == null) {
                                        context = "-";
                                    }
                                    String str = context;
                                    Map<String, String> extraData = analyticsDataA.getExtraData();
                                    if (extraData == null) {
                                        extraData = iVar.x;
                                    }
                                    iVar.b.a(aVar2.s(screenName, impressionObjectName, value3, iIntValue, str, extraData));
                                }
                                in.swiggy.android.widget.dynamic.widget.compose.factory.i iVarA = cVar.a(eVar.b(), iVar.f70786k);
                                aVar = new in.swiggy.android.widget.dynamic.widget.compose.kit.a(eVar.c(), iVarA.p, new DishComposeViewModel$resolveBadgeSlots$1$badges$1$2(1, iVarA, in.swiggy.android.widget.dynamic.widget.compose.factory.i.class, "getViewContext", "getViewContext(Lcom/swiggy/android/dw/renderer/compose/utils/res/ImageLoader;)Lcom/swiggy/android/dw/renderer/compose/ViewContext;", 0), eVar.b().getTemplatingConfig(), new b(iVarA, 4));
                            } else {
                                aVar = null;
                            }
                            if (aVar != null) {
                                arrayList.add(aVar);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            in.swiggy.android.tejas.commons.model.a aVarC = dVar.c();
                            if (aVarC != null) {
                                Padding paddingA = aVarC.a();
                                float right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                float left = paddingA != null ? paddingA.getLeft() : 0.0f;
                                Padding paddingA2 = aVarC.a();
                                if (paddingA2 != null) {
                                    right = paddingA2.getRight();
                                }
                                float f2 = left + right;
                                if (h.f70776d[aVarC.c().ordinal()] == 1) {
                                    DwBadgeSeparatorUi$Kind dwBadgeSeparatorUi$Kind = DwBadgeSeparatorUi$Kind.TEXT;
                                    TextInfoV2 textInfoV2B = aVarC.b();
                                    String title = textInfoV2B != null ? textInfoV2B.getTitle() : null;
                                    if (title == null) {
                                        title = "";
                                    }
                                    String str2 = title;
                                    TextInfoV2 textInfoV2B2 = aVarC.b();
                                    TextColor textColorC = in.swiggy.android.dlsutils.e.c(textInfoV2B2 != null ? textInfoV2B2.getColor() : null, "text_color_high_emphasis");
                                    TextInfoV2 textInfoV2B3 = aVarC.b();
                                    if (textInfoV2B3 == null || (font = textInfoV2B3.getFont()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                        textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                                    }
                                    bVar = new in.swiggy.android.widget.dynamic.widget.compose.kit.b(dwBadgeSeparatorUi$Kind, str2, textColorC, textStyleV2L0, f2);
                                } else {
                                    bVar = new in.swiggy.android.widget.dynamic.widget.compose.kit.b(DwBadgeSeparatorUi$Kind.SPACER, f2);
                                }
                            } else {
                                bVar = null;
                            }
                            in.swiggy.android.tejas.commons.oldapi.models.menu.c cVarD = dVar.d();
                            linkedHashMap.put(dishBadgeSlotPosition, new in.swiggy.android.widget.dynamic.widget.compose.kit.c(arrayList, bVar, (cVarD != null ? cVarD.a() : null) == LayoutStyleType.LAYOUT_STYLE_TYPE_FLEX));
                        }
                    }
                }
                return linkedHashMap;
            case 4:
                if (iVar.v.enableWidgetBadges && !iVar.r.isEmpty() && com.facebook.appevents.j.O(iVar.f70785j.getValue("consumer_android_badges_framework_enabled"), true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                if (((Boolean) iVar.y.getF87262a()).booleanValue() && Intrinsics.e(iVar.v.dishType, "DINEOUT_DIGITAL_ITEM")) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                if (com.facebook.appevents.j.O(iVar.f70785j.getValue("consumer_android_badges_framework_enabled"), true)) {
                    MenuItem menuItem = iVar.v;
                    if (menuItem.enableWidgetBadges && Intrinsics.e(menuItem.dishType, "DINEOUT_DIGITAL_ITEM")) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
