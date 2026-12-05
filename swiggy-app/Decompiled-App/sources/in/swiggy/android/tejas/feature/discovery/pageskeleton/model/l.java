package in.swiggy.android.tejas.feature.discovery.pageskeleton.model;

import com.swiggy.gandalf.widgets.v2.BottomBar;
import com.swiggy.gandalf.widgets.v2.SkeletonAPISuccessResponse;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final BottomBarInfo a(k kVar, h hVar) {
        BottomBarType bottomBarType;
        hVar.getClass();
        BottomBar.Options.Type type = hVar.getType();
        if (Intrinsics.e(type, BottomBar.Options.Type.TYPE_EXPANDABLE.INSTANCE)) {
            bottomBarType = BottomBarType.TYPE_EXPANDABLE;
        } else if (Intrinsics.e(type, BottomBar.Options.Type.TYPE_INLINE.INSTANCE)) {
            bottomBarType = BottomBarType.TYPE_INLINE;
        } else {
            bottomBarType = Intrinsics.e(type, BottomBar.Options.Type.TYPE_FLICKER.INSTANCE) ? BottomBarType.TYPE_FLICKER : BottomBarType.TYPE_INVALID;
        }
        BottomBarType bottomBarType2 = bottomBarType;
        ArrayList arrayList = new ArrayList();
        List options = hVar.getOptions();
        if (options != null) {
            Iterator it = options.iterator();
            while (it.hasNext()) {
                arrayList.add(a(kVar, (h) it.next()));
            }
        }
        return new BottomBarInfo(bottomBarType2, hVar.getTitle(), hVar.getSubtitle(), hVar.getSelectedTextColor(), hVar.getUnselectedTextColor(), hVar.getSelectedImageId(), hVar.getUnSelectedImageId(), new CTA(hVar.getCta().getLink(), "", hVar.getCta().getType(), null, null, null, null, null, null, null, null, null, 4088, null), arrayList, hVar.getUnselectedBackgroundColor(), hVar.getSelectedBackgroundColor(), hVar.getSelectedImageTint(), hVar.getAccessibilityData(), hVar.getDefaultL1Tab(), hVar.getPreSelectedTab(), hVar.getAssetType(), hVar.getSelectedPlaceholderImageId(), hVar.getUnselectedPlaceholderImageId(), hVar.getSelectedLotteStyle(), hVar.getUnselectedLotteStyle(), hVar.getId(), hVar.getSelectedTextStyle(), hVar.getUnselectedTextStyle(), hVar.getBlIdentifier(), hVar.getDarkThemeConfigs(), hVar.getLightThemeConfigs(), null, null, hVar.getAnalyticsData(), hVar.getBrandOfTheDayAssetId(), null, null, null, null, -872415232, 3, null);
    }

    public static final i b(k kVar) {
        UxVersion uxVersion;
        ArrayList arrayList = new ArrayList();
        List cardInfoList = kVar.getCardInfoList();
        if (cardInfoList != null) {
            Iterator it = cardInfoList.iterator();
            while (it.hasNext()) {
                e card = ((f) it.next()).getCard().getCard();
                String type = card.getType();
                if (Intrinsics.e(type, CardType.TYPE_BOTTOM_BAR.getType())) {
                    List options = card.getOptions();
                    if (options != null) {
                        Iterator it2 = options.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(new BottomBarEntity(a(kVar, (h) it2.next()), null, null, null, null, 30, null));
                        }
                    }
                } else if (Intrinsics.e(type, CardType.TYPE_SEARCH_BAR.getType())) {
                    String placeholder = card.getPlaceholder();
                    if (placeholder == null) {
                        placeholder = "";
                    }
                    String category = card.getCategory();
                    arrayList.add(new SearchBarEntity(new SearchBarItem(placeholder, category != null ? category : "", null, null, null, null, null, null, 252, null), null, 2, null));
                }
            }
        }
        SkeletonAPISuccessResponse.UXVersion version = kVar.getVersion();
        if (Intrinsics.e(version, SkeletonAPISuccessResponse.UXVersion.UX_VERSION_UX3.INSTANCE)) {
            uxVersion = UxVersion.UX_VERSION_UX3;
        } else {
            uxVersion = Intrinsics.e(version, SkeletonAPISuccessResponse.UXVersion.UX_VERSION_UX4.INSTANCE) ? UxVersion.UX_VERSION_UX4 : UxVersion.UX_VERSION_INVALID;
        }
        UxVersion uxVersion2 = uxVersion;
        Boolean enableFoodPrefetch = kVar.getEnableFoodPrefetch();
        boolean zBooleanValue = enableFoodPrefetch != null ? enableFoodPrefetch.booleanValue() : false;
        String requestId = kVar.getRequestId();
        Map dineoutRnStack = kVar.getDineoutRnStack();
        if (dineoutRnStack == null) {
            dineoutRnStack = p0.c();
        }
        Map map = dineoutRnStack;
        Map dineoutScenes = kVar.getDineoutScenes();
        if (dineoutScenes == null) {
            dineoutScenes = p0.c();
        }
        Map map2 = dineoutScenes;
        Map experimentMap = kVar.getExperimentMap();
        if (experimentMap == null) {
            experimentMap = p0.c();
        }
        Map map3 = experimentMap;
        Map imStack = kVar.getImStack();
        if (imStack == null) {
            imStack = p0.c();
        }
        Map map4 = imStack;
        Boolean showSearchBarOnHomePage = kVar.getShowSearchBarOnHomePage();
        boolean zBooleanValue2 = showSearchBarOnHomePage != null ? showSearchBarOnHomePage.booleanValue() : true;
        Map imL2Stack = kVar.getImL2Stack();
        if (imL2Stack == null) {
            imL2Stack = p0.c();
        }
        return new i(arrayList, uxVersion2, zBooleanValue, requestId, map, map2, map3, map4, imL2Stack, zBooleanValue2);
    }
}
