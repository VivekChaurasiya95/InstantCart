package in.swiggy.android.widget.grid.dish.first.compose.factory;

import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.android.tejas.commons.oldapi.models.menu.LayoutStyleType;
import in.swiggy.android.widget.dynamic.widget.compose.kit.DwBadgeSeparatorUi$Kind;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstBadgeSlotPosition;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f71928f = kotlin.collections.a0.j(new Pair(GridDishFirstBadgeSlotPosition.ABOVE_TITLE, BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME), new Pair(GridDishFirstBadgeSlotPosition.IMAGE_TOP_LEFT, BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT), new Pair(GridDishFirstBadgeSlotPosition.IMAGE_TOP_RIGHT, BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT), new Pair(GridDishFirstBadgeSlotPosition.BELOW_DISH_TITLE, BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE), new Pair(GridDishFirstBadgeSlotPosition.ABOVE_DESCRIPTION, BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f71929a;
    public final ThemeType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.dynamic.widget.compose.factory.c f71930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f71932e;

    public d(List list, ThemeType themeType, in.swiggy.android.widget.dynamic.widget.compose.factory.c cVar, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData) {
        list.getClass();
        themeType.getClass();
        aVar.getClass();
        this.f71929a = list;
        this.b = themeType;
        this.f71930c = cVar;
        this.f71931d = aVar;
        this.f71932e = analyticsData;
    }

    public final Map a() {
        Object next;
        in.swiggy.android.widget.dynamic.widget.compose.kit.b bVar;
        TextStyleV2 textStyleV2L0;
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        in.swiggy.android.widget.dynamic.widget.compose.kit.a aVar;
        List list = this.f71929a;
        if (list.isEmpty()) {
            return p0.c();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : f71928f) {
            GridDishFirstBadgeSlotPosition gridDishFirstBadgeSlotPosition = (GridDishFirstBadgeSlotPosition) pair.f87263a;
            BadgePosition badgePosition = (BadgePosition) pair.b;
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) next).b() != badgePosition);
            in.swiggy.android.tejas.commons.oldapi.models.menu.d dVar = (in.swiggy.android.tejas.commons.oldapi.models.menu.d) next;
            if (dVar != null && !dVar.a().isEmpty()) {
                HashSet hashSet = new HashSet();
                List listA = dVar.a();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = listA.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    in.swiggy.android.tejas.commons.oldapi.models.menu.e eVar = (in.swiggy.android.tejas.commons.oldapi.models.menu.e) it2.next();
                    if (hashSet.add(eVar.c())) {
                        AnalyticsData analyticsDataA = eVar.a();
                        if (analyticsDataA != null) {
                            String screenName = analyticsDataA.getScreenName();
                            String impressionObjectName = analyticsDataA.getImpressionObjectName();
                            String value = analyticsDataA.getValue();
                            Integer position = analyticsDataA.getPosition();
                            int iIntValue = position != null ? position.intValue() : 0;
                            String context = analyticsDataA.getContext();
                            Map<String, String> extraData = analyticsDataA.getExtraData();
                            if (extraData == null) {
                                extraData = this.f71932e.getExtraData();
                            }
                            this.f71931d.a(this.f71931d.s(screenName, impressionObjectName, value, iIntValue, context, extraData));
                        }
                        in.swiggy.android.widget.dynamic.widget.compose.factory.i iVarA = this.f71930c.a(eVar.b(), this.b);
                        aVar = new in.swiggy.android.widget.dynamic.widget.compose.kit.a(eVar.c(), iVarA.p, new GridDishFirstBadgeSlotsResolver$resolve$1$badges$1$2(1, iVarA, in.swiggy.android.widget.dynamic.widget.compose.factory.i.class, "getViewContext", "getViewContext(Lcom/swiggy/android/dw/renderer/compose/utils/res/ImageLoader;)Lcom/swiggy/android/dw/renderer/compose/ViewContext;", 0), eVar.b().getTemplatingConfig(), new b(iVarA, 0));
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
                        if (c.f71926a[aVarC.c().ordinal()] == 1) {
                            DwBadgeSeparatorUi$Kind dwBadgeSeparatorUi$Kind = DwBadgeSeparatorUi$Kind.TEXT;
                            TextInfoV2 textInfoV2B = aVarC.b();
                            String title = textInfoV2B != null ? textInfoV2B.getTitle() : null;
                            if (title == null) {
                                title = "";
                            }
                            String str = title;
                            TextInfoV2 textInfoV2B2 = aVarC.b();
                            TextColor textColorC = in.swiggy.android.dlsutils.e.c(textInfoV2B2 != null ? textInfoV2B2.getColor() : null, "text_color_high_emphasis");
                            TextInfoV2 textInfoV2B3 = aVarC.b();
                            if (textInfoV2B3 == null || (font = textInfoV2B3.getFont()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                            }
                            bVar = new in.swiggy.android.widget.dynamic.widget.compose.kit.b(dwBadgeSeparatorUi$Kind, str, textColorC, textStyleV2L0, f2);
                        } else {
                            bVar = new in.swiggy.android.widget.dynamic.widget.compose.kit.b(DwBadgeSeparatorUi$Kind.SPACER, f2);
                        }
                    } else {
                        bVar = null;
                    }
                    in.swiggy.android.tejas.commons.oldapi.models.menu.c cVarD = dVar.d();
                    linkedHashMap.put(gridDishFirstBadgeSlotPosition, new in.swiggy.android.widget.dynamic.widget.compose.kit.c(arrayList, bVar, (cVarD != null ? cVarD.a() : null) == LayoutStyleType.LAYOUT_STYLE_TYPE_FLEX));
                }
            }
        }
        return linkedHashMap;
    }
}
