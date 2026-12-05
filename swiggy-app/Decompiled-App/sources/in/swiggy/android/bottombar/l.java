package in.swiggy.android.bottombar;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.navigation.p0;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarLottieDynamicConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f30816a = LazyKt.lazy(new com.moengage.pushamp.internal.e(28));
    public static final androidx.collection.g b = new androidx.collection.g(0);

    public static in.swiggy.android.analytics.attribution.b a(String str, String str2, boolean z) {
        str2.getClass();
        return new in.swiggy.android.analytics.attribution.b(str, (String) null, (String) null, "image_card", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, null, !z ? "bottom_bar_widget" : "bottom_bar_widget_category_bar", null, null, null, str2, null, null, null, 15295), 32);
    }

    public static j b(BottomBarInfo bottomBarInfo, BusinessLine businessLine, kotlin.jvm.functions.c cVar, in.swiggy.android.mvvm.services.k kVar, i iVar, boolean z, boolean z2, boolean z3, Function0 function0) {
        in.swiggy.android.dls.a aVar;
        Layout.Theme.ThemeInfo.ThemeType themeType;
        bottomBarInfo.getClass();
        businessLine.getClass();
        kVar.getClass();
        iVar.getClass();
        BottomBarType type = bottomBarInfo.getType();
        String title = bottomBarInfo.getTitle();
        if (title == null) {
            title = "";
        }
        String unSelectedTextColor = bottomBarInfo.getUnSelectedTextColor();
        if (unSelectedTextColor == null) {
            unSelectedTextColor = "";
        }
        String selectedTextColor = bottomBarInfo.getSelectedTextColor();
        if (selectedTextColor == null) {
            selectedTextColor = "";
        }
        String unSelectedAssetId = bottomBarInfo.getUnSelectedAssetId();
        String selectedAssetId = bottomBarInfo.getSelectedAssetId();
        Drawable drawableF = kVar.f(z2 ? p.dynamic_bottom_bar_placeholder_dark : p.dynamic_bottom_bar_placeholder_light);
        h hVarB = i.b(businessLine, z, z3);
        g gVarA = i.a();
        AccessibilityData accessibility = bottomBarInfo.getAccessibility();
        if (accessibility != null) {
            aVar = new in.swiggy.android.dls.a(accessibility.getAltText(), accessibility.getAltTextCta());
            themeType = null;
        } else {
            aVar = null;
            themeType = null;
        }
        boolean defaultL1Tab = bottomBarInfo.getDefaultL1Tab();
        Layout.Theme.ThemeInfo.ThemeType theme = themeType;
        boolean preSelectedTab = bottomBarInfo.getPreSelectedTab();
        CreativeType assetType = bottomBarInfo.getAssetType();
        if (assetType == null) {
            assetType = CreativeType.IMAGE;
        }
        String selectedPlaceholderImageId = bottomBarInfo.getSelectedPlaceholderImageId();
        if (selectedPlaceholderImageId == null) {
            selectedPlaceholderImageId = "";
        }
        String unselectedPlaceholderImageId = bottomBarInfo.getUnselectedPlaceholderImageId();
        String str = unselectedPlaceholderImageId != null ? unselectedPlaceholderImageId : "";
        LottieStyle selectedLotteStyle = bottomBarInfo.getSelectedLotteStyle();
        LottieStyle unselectedLotteStyle = bottomBarInfo.getUnselectedLotteStyle();
        String brandOfTheDayImageId = bottomBarInfo.getBrandOfTheDayImageId();
        String link = bottomBarInfo.getCta().getLink();
        BottomBarItemThemeConfig darkThemeConfigs = bottomBarInfo.getDarkThemeConfigs();
        BottomBarItemThemeConfig lightThemeConfigs = bottomBarInfo.getLightThemeConfigs();
        ItemStyle itemStyle = bottomBarInfo.getItemStyle();
        LabelFont selectedTextStyle = bottomBarInfo.getSelectedTextStyle();
        LabelFont unselectedTextStyle = bottomBarInfo.getUnselectedTextStyle();
        String blIdentifier = bottomBarInfo.getBlIdentifier();
        List<BottomBarLottieDynamicConfig> dynamicInfoV2 = bottomBarInfo.getDynamicInfoV2();
        AnalyticsData analytics = bottomBarInfo.getAnalytics();
        Layout.Theme.ThemeInfo bottomBarTheme = bottomBarInfo.getBottomBarTheme();
        if (bottomBarTheme != null) {
            theme = bottomBarTheme.getTheme();
        }
        return new j(title, unSelectedTextColor, selectedTextColor, unSelectedAssetId, selectedAssetId, drawableF, hVarB, gVarA, aVar, defaultL1Tab, preSelectedTab, assetType, selectedPlaceholderImageId, str, new p0(10, bottomBarInfo, cVar), selectedLotteStyle, unselectedLotteStyle, brandOfTheDayImageId, type, link, darkThemeConfigs, lightThemeConfigs, itemStyle, selectedTextStyle, unselectedTextStyle, blIdentifier, (List) dynamicInfoV2, analytics, theme, function0, bottomBarInfo.getThemeVariant());
    }

    public static int d(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        return com.facebook.appevents.j.S(com.facebook.appevents.j.S(5, "5"), iFeatureFlags.getValue("bottom_bar_tab_max_count"));
    }

    public static boolean e(SharedPreferences sharedPreferences, String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        sharedPreferences.getClass();
        boolean z = false;
        if (str != null && !StringsKt.T(str)) {
            if (x.x(str, "swiggy://", false)) {
                strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
            } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (x.x(str, "toing://", false)) {
                strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
            }
            HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
            String strSubstring = "";
            if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                try {
                    int length = str.length();
                    int iQ = StringsKt.Q(str, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = str.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            }
                            i4++;
                        }
                        strSubstring = str.substring(i3, i4);
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
                strSubstring = host;
            }
            if (httpUrlV != null) {
                httpUrlV.query();
            }
            if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            androidx.collection.g gVar = b;
            if (gVar.get(strSubstring) == null) {
                gVar.put(strSubstring, Integer.valueOf(sharedPreferences.getInt(strSubstring, 0)));
            }
            Integer num = (Integer) gVar.get(strSubstring);
            z = (num != null ? num.intValue() : 0) < 4;
            if (z) {
                Integer num2 = (Integer) gVar.get(strSubstring);
                gVar.put(strSubstring, num2 != null ? Integer.valueOf(num2.intValue() + 1) : null);
                kotlinx.coroutines.n.w((d0) f30816a.getF87262a(), null, null, new BottomBarUtils$shouldAnimateBottomBar$1$1(sharedPreferences, strSubstring, null), 3);
            }
        }
        return z;
    }

    public static boolean f(String str) {
        str.getClass();
        try {
            return Intrinsics.e(Uri.parse(str).getQueryParameter("excludeTab"), "true");
        } catch (Exception unused) {
            return false;
        }
    }
}
