package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model;

import androidx.compose.ui.unit.a;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.Layout;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bY\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bý\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u0005\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000e\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000104¢\u0006\u0004\b5\u00106J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010p\u001a\u00020\fHÆ\u0003J\u0011\u0010q\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000eHÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010v\u001a\u00020\u0015HÆ\u0003J\t\u0010w\u001a\u00020\u0015HÆ\u0003J\t\u0010x\u001a\u00020\u0018HÆ\u0003J\t\u0010y\u001a\u00020\u0005HÆ\u0003J\t\u0010z\u001a\u00020\u0005HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010 HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010 HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010$HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010$HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010'HÆ\u0003J\u0012\u0010\u0084\u0001\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000eHÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u000100HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u000102HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u000104HÆ\u0003J¢\u0003\u0010\u008b\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000e2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u00101\u001a\u0004\u0018\u0001022\n\b\u0002\u00103\u001a\u0004\u0018\u000104HÆ\u0001J\u0016\u0010\u008c\u0001\u001a\u00020\u00152\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001HÖ\u0003J\u000b\u0010\u008f\u0001\u001a\u00030\u0090\u0001HÖ\u0001J\n\u0010\u0091\u0001\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010:R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010:R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010:R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010:R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010:R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010:R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010:R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010:R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0016\u0010\u0014\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0016\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010JR\u0016\u0010\u0017\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0016\u0010\u0019\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010:R\u0016\u0010\u001a\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010:R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010QR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010:R\u0018\u0010\u001f\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010UR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010:R\u0018\u0010#\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010YR\u0018\u0010&\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010CR\u0018\u0010*\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u0018\u0010,\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u0010:R\u0018\u0010-\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0018\u0010/\u001a\u0004\u0018\u0001008\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u0018\u00101\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010fR\u0018\u00103\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bg\u0010h¨\u0006\u0092\u0001"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarInfo;", "Ljava/io/Serializable;", "type", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarType;", EntityTileTextContainer.TITLE, "", "subTitle", "selectedTextColor", "unSelectedTextColor", "selectedAssetId", "unSelectedAssetId", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", FirebaseAnalytics.Param.ITEMS, "", "unselectedBackgroundColor", "selectedBackgroundColor", "selectedImageTint", "accessibility", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "defaultL1Tab", "", "preSelectedTab", "assetType", "Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "selectedPlaceholderImageId", "unselectedPlaceholderImageId", "selectedLotteStyle", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "unselectedLotteStyle", "id", "selectedTextStyle", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "unselectedTextStyle", "blIdentifier", "darkThemeConfigs", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemThemeConfig;", "lightThemeConfigs", "itemStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "dynamicInfoV2", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarLottieDynamicConfig;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "brandOfTheDayImageId", "bottomBarTheme", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;", "overlay", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarOverlay;", "tooltipV2", "Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "themeVariant", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;ZZLin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemThemeConfig;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemThemeConfig;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarOverlay;Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;)V", "getType", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarType;", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getSelectedTextColor", "getUnSelectedTextColor", "getSelectedAssetId", "getUnSelectedAssetId", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getItems", "()Ljava/util/List;", "getUnselectedBackgroundColor", "getSelectedBackgroundColor", "getSelectedImageTint", "getAccessibility", "()Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "getDefaultL1Tab", "()Z", "getPreSelectedTab", "getAssetType", "()Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "getSelectedPlaceholderImageId", "getUnselectedPlaceholderImageId", "getSelectedLotteStyle", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "getUnselectedLotteStyle", "getId", "getSelectedTextStyle", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getUnselectedTextStyle", "getBlIdentifier", "getDarkThemeConfigs", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemThemeConfig;", "getLightThemeConfigs", "getItemStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getDynamicInfoV2", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getBrandOfTheDayImageId", "getBottomBarTheme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;", "getOverlay", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarOverlay;", "getTooltipV2", "()Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "getThemeVariant", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeVariant;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "copy", "equals", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BottomBarInfo implements Serializable {

    @SerializedName("accessibility")
    private final AccessibilityData accessibility;

    @SerializedName("analytics")
    private final AnalyticsData analytics;

    @SerializedName("assetType")
    @NotNull
    private final CreativeType assetType;

    @SerializedName("bl_identifier")
    private final String blIdentifier;

    @SerializedName("bottomBarTheme")
    private final Layout.Theme.ThemeInfo bottomBarTheme;

    @SerializedName("transition_asset_id")
    private final String brandOfTheDayImageId;

    @SerializedName("cta")
    @NotNull
    private final CTA cta;

    @SerializedName("darkTheme")
    private final BottomBarItemThemeConfig darkThemeConfigs;

    @SerializedName("defaultL1Tab")
    private final boolean defaultL1Tab;

    @SerializedName("dynamicInfoV2")
    private final List<BottomBarLottieDynamicConfig> dynamicInfoV2;

    @SerializedName("id")
    private final String id;

    @SerializedName("itemStyle")
    private final ItemStyle itemStyle;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private final List<BottomBarInfo> items;

    @SerializedName("light_theme")
    private final BottomBarItemThemeConfig lightThemeConfigs;

    @SerializedName("overlay")
    private final BottomBarOverlay overlay;

    @SerializedName("preSelectedTab")
    private final boolean preSelectedTab;

    @SerializedName("selectedImageId")
    private final String selectedAssetId;

    @SerializedName("selectedBackgroundColor")
    private final String selectedBackgroundColor;

    @SerializedName("selectedImageTint")
    private final String selectedImageTint;

    @SerializedName("selectedLotteStyle")
    private final LottieStyle selectedLotteStyle;

    @SerializedName("selectedPlaceholderImageId")
    @NotNull
    private final String selectedPlaceholderImageId;

    @SerializedName("selectedTextColor")
    private final String selectedTextColor;

    @SerializedName("selectedTextStyle")
    private final LabelFont selectedTextStyle;

    @SerializedName("subTitle")
    private final String subTitle;

    @SerializedName("themeVariant")
    private final Layout.Theme.ThemeInfo.ThemeVariant themeVariant;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("tooltipV2")
    private final DynamicTooltipV2Entity tooltipV2;

    @SerializedName("type")
    private final BottomBarType type;

    @SerializedName("unselectedImageId")
    private final String unSelectedAssetId;

    @SerializedName("unSelectedTextColor")
    private final String unSelectedTextColor;

    @SerializedName("unselectedBackgroundColor")
    private final String unselectedBackgroundColor;

    @SerializedName("unselectedLotteStyle")
    private final LottieStyle unselectedLotteStyle;

    @SerializedName("unselectedPlaceholderImageId")
    @NotNull
    private final String unselectedPlaceholderImageId;

    @SerializedName("unselectedTextStyle")
    private final LabelFont unselectedTextStyle;

    public /* synthetic */ BottomBarInfo(BottomBarType bottomBarType, String str, String str2, String str3, String str4, String str5, String str6, CTA cta, List list, String str7, String str8, String str9, AccessibilityData accessibilityData, boolean z, boolean z2, CreativeType creativeType, String str10, String str11, LottieStyle lottieStyle, LottieStyle lottieStyle2, String str12, LabelFont labelFont, LabelFont labelFont2, String str13, BottomBarItemThemeConfig bottomBarItemThemeConfig, BottomBarItemThemeConfig bottomBarItemThemeConfig2, ItemStyle itemStyle, List list2, AnalyticsData analyticsData, String str14, Layout.Theme.ThemeInfo themeInfo, BottomBarOverlay bottomBarOverlay, DynamicTooltipV2Entity dynamicTooltipV2Entity, Layout.Theme.ThemeInfo.ThemeVariant themeVariant, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(bottomBarType, str, str2, str3, str4, str5, str6, cta, list, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) != 0 ? "" : str8, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str9, accessibilityData, z, z2, creativeType, str10, str11, lottieStyle, lottieStyle2, (1048576 & i2) != 0 ? null : str12, (2097152 & i2) != 0 ? null : labelFont, (4194304 & i2) != 0 ? null : labelFont2, (8388608 & i2) != 0 ? null : str13, (16777216 & i2) != 0 ? null : bottomBarItemThemeConfig, (33554432 & i2) != 0 ? null : bottomBarItemThemeConfig2, (67108864 & i2) != 0 ? null : itemStyle, (134217728 & i2) != 0 ? null : list2, (268435456 & i2) != 0 ? null : analyticsData, (536870912 & i2) != 0 ? null : str14, (1073741824 & i2) != 0 ? null : themeInfo, (i2 & Integer.MIN_VALUE) != 0 ? null : bottomBarOverlay, (i3 & 1) != 0 ? null : dynamicTooltipV2Entity, (i3 & 2) != 0 ? null : themeVariant);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BottomBarInfo copy$default(BottomBarInfo bottomBarInfo, BottomBarType bottomBarType, String str, String str2, String str3, String str4, String str5, String str6, CTA cta, List list, String str7, String str8, String str9, AccessibilityData accessibilityData, boolean z, boolean z2, CreativeType creativeType, String str10, String str11, LottieStyle lottieStyle, LottieStyle lottieStyle2, String str12, LabelFont labelFont, LabelFont labelFont2, String str13, BottomBarItemThemeConfig bottomBarItemThemeConfig, BottomBarItemThemeConfig bottomBarItemThemeConfig2, ItemStyle itemStyle, List list2, AnalyticsData analyticsData, String str14, Layout.Theme.ThemeInfo themeInfo, BottomBarOverlay bottomBarOverlay, DynamicTooltipV2Entity dynamicTooltipV2Entity, Layout.Theme.ThemeInfo.ThemeVariant themeVariant, int i2, int i3, Object obj) {
        Layout.Theme.ThemeInfo.ThemeVariant themeVariant2;
        DynamicTooltipV2Entity dynamicTooltipV2Entity2;
        BottomBarType bottomBarType2 = (i2 & 1) != 0 ? bottomBarInfo.type : bottomBarType;
        String str15 = (i2 & 2) != 0 ? bottomBarInfo.title : str;
        String str16 = (i2 & 4) != 0 ? bottomBarInfo.subTitle : str2;
        String str17 = (i2 & 8) != 0 ? bottomBarInfo.selectedTextColor : str3;
        String str18 = (i2 & 16) != 0 ? bottomBarInfo.unSelectedTextColor : str4;
        String str19 = (i2 & 32) != 0 ? bottomBarInfo.selectedAssetId : str5;
        String str20 = (i2 & 64) != 0 ? bottomBarInfo.unSelectedAssetId : str6;
        CTA cta2 = (i2 & 128) != 0 ? bottomBarInfo.cta : cta;
        List list3 = (i2 & 256) != 0 ? bottomBarInfo.items : list;
        String str21 = (i2 & 512) != 0 ? bottomBarInfo.unselectedBackgroundColor : str7;
        String str22 = (i2 & 1024) != 0 ? bottomBarInfo.selectedBackgroundColor : str8;
        String str23 = (i2 & Barcode.FORMAT_PDF417) != 0 ? bottomBarInfo.selectedImageTint : str9;
        AccessibilityData accessibilityData2 = (i2 & 4096) != 0 ? bottomBarInfo.accessibility : accessibilityData;
        boolean z3 = (i2 & 8192) != 0 ? bottomBarInfo.defaultL1Tab : z;
        BottomBarType bottomBarType3 = bottomBarType2;
        boolean z4 = (i2 & 16384) != 0 ? bottomBarInfo.preSelectedTab : z2;
        CreativeType creativeType2 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? bottomBarInfo.assetType : creativeType;
        String str24 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? bottomBarInfo.selectedPlaceholderImageId : str10;
        String str25 = (i2 & 131072) != 0 ? bottomBarInfo.unselectedPlaceholderImageId : str11;
        LottieStyle lottieStyle3 = (i2 & 262144) != 0 ? bottomBarInfo.selectedLotteStyle : lottieStyle;
        LottieStyle lottieStyle4 = (i2 & 524288) != 0 ? bottomBarInfo.unselectedLotteStyle : lottieStyle2;
        String str26 = (i2 & 1048576) != 0 ? bottomBarInfo.id : str12;
        LabelFont labelFont3 = (i2 & 2097152) != 0 ? bottomBarInfo.selectedTextStyle : labelFont;
        LabelFont labelFont4 = (i2 & 4194304) != 0 ? bottomBarInfo.unselectedTextStyle : labelFont2;
        String str27 = (i2 & 8388608) != 0 ? bottomBarInfo.blIdentifier : str13;
        BottomBarItemThemeConfig bottomBarItemThemeConfig3 = (i2 & 16777216) != 0 ? bottomBarInfo.darkThemeConfigs : bottomBarItemThemeConfig;
        BottomBarItemThemeConfig bottomBarItemThemeConfig4 = (i2 & 33554432) != 0 ? bottomBarInfo.lightThemeConfigs : bottomBarItemThemeConfig2;
        ItemStyle itemStyle2 = (i2 & 67108864) != 0 ? bottomBarInfo.itemStyle : itemStyle;
        List list4 = (i2 & 134217728) != 0 ? bottomBarInfo.dynamicInfoV2 : list2;
        AnalyticsData analyticsData2 = (i2 & 268435456) != 0 ? bottomBarInfo.analytics : analyticsData;
        String str28 = (i2 & 536870912) != 0 ? bottomBarInfo.brandOfTheDayImageId : str14;
        Layout.Theme.ThemeInfo themeInfo2 = (i2 & 1073741824) != 0 ? bottomBarInfo.bottomBarTheme : themeInfo;
        BottomBarOverlay bottomBarOverlay2 = (i2 & Integer.MIN_VALUE) != 0 ? bottomBarInfo.overlay : bottomBarOverlay;
        DynamicTooltipV2Entity dynamicTooltipV2Entity3 = (i3 & 1) != 0 ? bottomBarInfo.tooltipV2 : dynamicTooltipV2Entity;
        if ((i3 & 2) != 0) {
            dynamicTooltipV2Entity2 = dynamicTooltipV2Entity3;
            themeVariant2 = bottomBarInfo.themeVariant;
        } else {
            themeVariant2 = themeVariant;
            dynamicTooltipV2Entity2 = dynamicTooltipV2Entity3;
        }
        return bottomBarInfo.copy(bottomBarType3, str15, str16, str17, str18, str19, str20, cta2, list3, str21, str22, str23, accessibilityData2, z3, z4, creativeType2, str24, str25, lottieStyle3, lottieStyle4, str26, labelFont3, labelFont4, str27, bottomBarItemThemeConfig3, bottomBarItemThemeConfig4, itemStyle2, list4, analyticsData2, str28, themeInfo2, bottomBarOverlay2, dynamicTooltipV2Entity2, themeVariant2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BottomBarType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUnselectedBackgroundColor() {
        return this.unselectedBackgroundColor;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSelectedBackgroundColor() {
        return this.selectedBackgroundColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSelectedImageTint() {
        return this.selectedImageTint;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getDefaultL1Tab() {
        return this.defaultL1Tab;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getPreSelectedTab() {
        return this.preSelectedTab;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CreativeType getAssetType() {
        return this.assetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSelectedPlaceholderImageId() {
        return this.selectedPlaceholderImageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getUnselectedPlaceholderImageId() {
        return this.unselectedPlaceholderImageId;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final LottieStyle getSelectedLotteStyle() {
        return this.selectedLotteStyle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final LottieStyle getUnselectedLotteStyle() {
        return this.unselectedLotteStyle;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final LabelFont getSelectedTextStyle() {
        return this.selectedTextStyle;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final LabelFont getUnselectedTextStyle() {
        return this.unselectedTextStyle;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getBlIdentifier() {
        return this.blIdentifier;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final BottomBarItemThemeConfig getDarkThemeConfigs() {
        return this.darkThemeConfigs;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final BottomBarItemThemeConfig getLightThemeConfigs() {
        return this.lightThemeConfigs;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final List<BottomBarLottieDynamicConfig> component28() {
        return this.dynamicInfoV2;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getBrandOfTheDayImageId() {
        return this.brandOfTheDayImageId;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Layout.Theme.ThemeInfo getBottomBarTheme() {
        return this.bottomBarTheme;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final BottomBarOverlay getOverlay() {
        return this.overlay;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final DynamicTooltipV2Entity getTooltipV2() {
        return this.tooltipV2;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Layout.Theme.ThemeInfo.ThemeVariant getThemeVariant() {
        return this.themeVariant;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSelectedTextColor() {
        return this.selectedTextColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUnSelectedTextColor() {
        return this.unSelectedTextColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectedAssetId() {
        return this.selectedAssetId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUnSelectedAssetId() {
        return this.unSelectedAssetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    public final List<BottomBarInfo> component9() {
        return this.items;
    }

    @NotNull
    public final BottomBarInfo copy(BottomBarType type, String title, String subTitle, String selectedTextColor, String unSelectedTextColor, String selectedAssetId, String unSelectedAssetId, @NotNull CTA cta, List<BottomBarInfo> items, String unselectedBackgroundColor, String selectedBackgroundColor, String selectedImageTint, AccessibilityData accessibility, boolean defaultL1Tab, boolean preSelectedTab, @NotNull CreativeType assetType, @NotNull String selectedPlaceholderImageId, @NotNull String unselectedPlaceholderImageId, LottieStyle selectedLotteStyle, LottieStyle unselectedLotteStyle, String id, LabelFont selectedTextStyle, LabelFont unselectedTextStyle, String blIdentifier, BottomBarItemThemeConfig darkThemeConfigs, BottomBarItemThemeConfig lightThemeConfigs, ItemStyle itemStyle, List<BottomBarLottieDynamicConfig> dynamicInfoV2, AnalyticsData analytics, String brandOfTheDayImageId, Layout.Theme.ThemeInfo bottomBarTheme, BottomBarOverlay overlay, DynamicTooltipV2Entity tooltipV2, Layout.Theme.ThemeInfo.ThemeVariant themeVariant) {
        cta.getClass();
        assetType.getClass();
        selectedPlaceholderImageId.getClass();
        unselectedPlaceholderImageId.getClass();
        return new BottomBarInfo(type, title, subTitle, selectedTextColor, unSelectedTextColor, selectedAssetId, unSelectedAssetId, cta, items, unselectedBackgroundColor, selectedBackgroundColor, selectedImageTint, accessibility, defaultL1Tab, preSelectedTab, assetType, selectedPlaceholderImageId, unselectedPlaceholderImageId, selectedLotteStyle, unselectedLotteStyle, id, selectedTextStyle, unselectedTextStyle, blIdentifier, darkThemeConfigs, lightThemeConfigs, itemStyle, dynamicInfoV2, analytics, brandOfTheDayImageId, bottomBarTheme, overlay, tooltipV2, themeVariant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomBarInfo)) {
            return false;
        }
        BottomBarInfo bottomBarInfo = (BottomBarInfo) other;
        return this.type == bottomBarInfo.type && Intrinsics.e(this.title, bottomBarInfo.title) && Intrinsics.e(this.subTitle, bottomBarInfo.subTitle) && Intrinsics.e(this.selectedTextColor, bottomBarInfo.selectedTextColor) && Intrinsics.e(this.unSelectedTextColor, bottomBarInfo.unSelectedTextColor) && Intrinsics.e(this.selectedAssetId, bottomBarInfo.selectedAssetId) && Intrinsics.e(this.unSelectedAssetId, bottomBarInfo.unSelectedAssetId) && Intrinsics.e(this.cta, bottomBarInfo.cta) && Intrinsics.e(this.items, bottomBarInfo.items) && Intrinsics.e(this.unselectedBackgroundColor, bottomBarInfo.unselectedBackgroundColor) && Intrinsics.e(this.selectedBackgroundColor, bottomBarInfo.selectedBackgroundColor) && Intrinsics.e(this.selectedImageTint, bottomBarInfo.selectedImageTint) && Intrinsics.e(this.accessibility, bottomBarInfo.accessibility) && this.defaultL1Tab == bottomBarInfo.defaultL1Tab && this.preSelectedTab == bottomBarInfo.preSelectedTab && this.assetType == bottomBarInfo.assetType && Intrinsics.e(this.selectedPlaceholderImageId, bottomBarInfo.selectedPlaceholderImageId) && Intrinsics.e(this.unselectedPlaceholderImageId, bottomBarInfo.unselectedPlaceholderImageId) && Intrinsics.e(this.selectedLotteStyle, bottomBarInfo.selectedLotteStyle) && Intrinsics.e(this.unselectedLotteStyle, bottomBarInfo.unselectedLotteStyle) && Intrinsics.e(this.id, bottomBarInfo.id) && this.selectedTextStyle == bottomBarInfo.selectedTextStyle && this.unselectedTextStyle == bottomBarInfo.unselectedTextStyle && Intrinsics.e(this.blIdentifier, bottomBarInfo.blIdentifier) && Intrinsics.e(this.darkThemeConfigs, bottomBarInfo.darkThemeConfigs) && Intrinsics.e(this.lightThemeConfigs, bottomBarInfo.lightThemeConfigs) && Intrinsics.e(this.itemStyle, bottomBarInfo.itemStyle) && Intrinsics.e(this.dynamicInfoV2, bottomBarInfo.dynamicInfoV2) && Intrinsics.e(this.analytics, bottomBarInfo.analytics) && Intrinsics.e(this.brandOfTheDayImageId, bottomBarInfo.brandOfTheDayImageId) && Intrinsics.e(this.bottomBarTheme, bottomBarInfo.bottomBarTheme) && Intrinsics.e(this.overlay, bottomBarInfo.overlay) && Intrinsics.e(this.tooltipV2, bottomBarInfo.tooltipV2) && Intrinsics.e(this.themeVariant, bottomBarInfo.themeVariant);
    }

    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CreativeType getAssetType() {
        return this.assetType;
    }

    public final String getBlIdentifier() {
        return this.blIdentifier;
    }

    public final Layout.Theme.ThemeInfo getBottomBarTheme() {
        return this.bottomBarTheme;
    }

    public final String getBrandOfTheDayImageId() {
        return this.brandOfTheDayImageId;
    }

    @NotNull
    public final CTA getCta() {
        return this.cta;
    }

    public final BottomBarItemThemeConfig getDarkThemeConfigs() {
        return this.darkThemeConfigs;
    }

    public final boolean getDefaultL1Tab() {
        return this.defaultL1Tab;
    }

    public final List<BottomBarLottieDynamicConfig> getDynamicInfoV2() {
        return this.dynamicInfoV2;
    }

    public final String getId() {
        return this.id;
    }

    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final List<BottomBarInfo> getItems() {
        return this.items;
    }

    public final BottomBarItemThemeConfig getLightThemeConfigs() {
        return this.lightThemeConfigs;
    }

    public final BottomBarOverlay getOverlay() {
        return this.overlay;
    }

    public final boolean getPreSelectedTab() {
        return this.preSelectedTab;
    }

    public final String getSelectedAssetId() {
        return this.selectedAssetId;
    }

    public final String getSelectedBackgroundColor() {
        return this.selectedBackgroundColor;
    }

    public final String getSelectedImageTint() {
        return this.selectedImageTint;
    }

    public final LottieStyle getSelectedLotteStyle() {
        return this.selectedLotteStyle;
    }

    @NotNull
    public final String getSelectedPlaceholderImageId() {
        return this.selectedPlaceholderImageId;
    }

    public final String getSelectedTextColor() {
        return this.selectedTextColor;
    }

    public final LabelFont getSelectedTextStyle() {
        return this.selectedTextStyle;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final Layout.Theme.ThemeInfo.ThemeVariant getThemeVariant() {
        return this.themeVariant;
    }

    public final String getTitle() {
        return this.title;
    }

    public final DynamicTooltipV2Entity getTooltipV2() {
        return this.tooltipV2;
    }

    public final BottomBarType getType() {
        return this.type;
    }

    public final String getUnSelectedAssetId() {
        return this.unSelectedAssetId;
    }

    public final String getUnSelectedTextColor() {
        return this.unSelectedTextColor;
    }

    public final String getUnselectedBackgroundColor() {
        return this.unselectedBackgroundColor;
    }

    public final LottieStyle getUnselectedLotteStyle() {
        return this.unselectedLotteStyle;
    }

    @NotNull
    public final String getUnselectedPlaceholderImageId() {
        return this.unselectedPlaceholderImageId;
    }

    public final LabelFont getUnselectedTextStyle() {
        return this.unselectedTextStyle;
    }

    public int hashCode() {
        BottomBarType bottomBarType = this.type;
        int iHashCode = (bottomBarType == null ? 0 : bottomBarType.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.selectedTextColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.unSelectedTextColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectedAssetId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.unSelectedAssetId;
        int iHashCode7 = (this.cta.hashCode() + ((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31;
        List<BottomBarInfo> list = this.items;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.unselectedBackgroundColor;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.selectedBackgroundColor;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.selectedImageTint;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        AccessibilityData accessibilityData = this.accessibility;
        int iB = w.b(w.b((this.assetType.hashCode() + w.c(w.c((iHashCode11 + (accessibilityData == null ? 0 : accessibilityData.hashCode())) * 31, 31, this.defaultL1Tab), 31, this.preSelectedTab)) * 31, 31, this.selectedPlaceholderImageId), 31, this.unselectedPlaceholderImageId);
        LottieStyle lottieStyle = this.selectedLotteStyle;
        int iHashCode12 = (iB + (lottieStyle == null ? 0 : lottieStyle.hashCode())) * 31;
        LottieStyle lottieStyle2 = this.unselectedLotteStyle;
        int iHashCode13 = (iHashCode12 + (lottieStyle2 == null ? 0 : lottieStyle2.hashCode())) * 31;
        String str10 = this.id;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        LabelFont labelFont = this.selectedTextStyle;
        int iHashCode15 = (iHashCode14 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        LabelFont labelFont2 = this.unselectedTextStyle;
        int iHashCode16 = (iHashCode15 + (labelFont2 == null ? 0 : labelFont2.hashCode())) * 31;
        String str11 = this.blIdentifier;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.darkThemeConfigs;
        int iHashCode18 = (iHashCode17 + (bottomBarItemThemeConfig == null ? 0 : bottomBarItemThemeConfig.hashCode())) * 31;
        BottomBarItemThemeConfig bottomBarItemThemeConfig2 = this.lightThemeConfigs;
        int iHashCode19 = (iHashCode18 + (bottomBarItemThemeConfig2 == null ? 0 : bottomBarItemThemeConfig2.hashCode())) * 31;
        ItemStyle itemStyle = this.itemStyle;
        int iHashCode20 = (iHashCode19 + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31;
        List<BottomBarLottieDynamicConfig> list2 = this.dynamicInfoV2;
        int iHashCode21 = (iHashCode20 + (list2 == null ? 0 : list2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode22 = (iHashCode21 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str12 = this.brandOfTheDayImageId;
        int iHashCode23 = (iHashCode22 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Layout.Theme.ThemeInfo themeInfo = this.bottomBarTheme;
        int iHashCode24 = (iHashCode23 + (themeInfo == null ? 0 : themeInfo.hashCode())) * 31;
        BottomBarOverlay bottomBarOverlay = this.overlay;
        int iHashCode25 = (iHashCode24 + (bottomBarOverlay == null ? 0 : bottomBarOverlay.hashCode())) * 31;
        DynamicTooltipV2Entity dynamicTooltipV2Entity = this.tooltipV2;
        int iHashCode26 = (iHashCode25 + (dynamicTooltipV2Entity == null ? 0 : dynamicTooltipV2Entity.hashCode())) * 31;
        Layout.Theme.ThemeInfo.ThemeVariant themeVariant = this.themeVariant;
        return iHashCode26 + (themeVariant != null ? themeVariant.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        BottomBarType bottomBarType = this.type;
        String str = this.title;
        String str2 = this.subTitle;
        String str3 = this.selectedTextColor;
        String str4 = this.unSelectedTextColor;
        String str5 = this.selectedAssetId;
        String str6 = this.unSelectedAssetId;
        CTA cta = this.cta;
        List<BottomBarInfo> list = this.items;
        String str7 = this.unselectedBackgroundColor;
        String str8 = this.selectedBackgroundColor;
        String str9 = this.selectedImageTint;
        AccessibilityData accessibilityData = this.accessibility;
        boolean z = this.defaultL1Tab;
        boolean z2 = this.preSelectedTab;
        CreativeType creativeType = this.assetType;
        String str10 = this.selectedPlaceholderImageId;
        String str11 = this.unselectedPlaceholderImageId;
        LottieStyle lottieStyle = this.selectedLotteStyle;
        LottieStyle lottieStyle2 = this.unselectedLotteStyle;
        String str12 = this.id;
        LabelFont labelFont = this.selectedTextStyle;
        LabelFont labelFont2 = this.unselectedTextStyle;
        String str13 = this.blIdentifier;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.darkThemeConfigs;
        BottomBarItemThemeConfig bottomBarItemThemeConfig2 = this.lightThemeConfigs;
        ItemStyle itemStyle = this.itemStyle;
        List<BottomBarLottieDynamicConfig> list2 = this.dynamicInfoV2;
        AnalyticsData analyticsData = this.analytics;
        String str14 = this.brandOfTheDayImageId;
        Layout.Theme.ThemeInfo themeInfo = this.bottomBarTheme;
        BottomBarOverlay bottomBarOverlay = this.overlay;
        DynamicTooltipV2Entity dynamicTooltipV2Entity = this.tooltipV2;
        Layout.Theme.ThemeInfo.ThemeVariant themeVariant = this.themeVariant;
        StringBuilder sb = new StringBuilder("BottomBarInfo(type=");
        sb.append(bottomBarType);
        sb.append(", title=");
        sb.append(str);
        sb.append(", subTitle=");
        a.z(sb, str2, ", selectedTextColor=", str3, ", unSelectedTextColor=");
        a.z(sb, str4, ", selectedAssetId=", str5, ", unSelectedAssetId=");
        sb.append(str6);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", items=");
        androidx.activity.a.B(sb, list, ", unselectedBackgroundColor=", str7, ", selectedBackgroundColor=");
        a.z(sb, str8, ", selectedImageTint=", str9, ", accessibility=");
        sb.append(accessibilityData);
        sb.append(", defaultL1Tab=");
        sb.append(z);
        sb.append(", preSelectedTab=");
        sb.append(z2);
        sb.append(", assetType=");
        sb.append(creativeType);
        sb.append(", selectedPlaceholderImageId=");
        a.z(sb, str10, ", unselectedPlaceholderImageId=", str11, ", selectedLotteStyle=");
        sb.append(lottieStyle);
        sb.append(", unselectedLotteStyle=");
        sb.append(lottieStyle2);
        sb.append(", id=");
        sb.append(str12);
        sb.append(", selectedTextStyle=");
        sb.append(labelFont);
        sb.append(", unselectedTextStyle=");
        sb.append(labelFont2);
        sb.append(", blIdentifier=");
        sb.append(str13);
        sb.append(", darkThemeConfigs=");
        sb.append(bottomBarItemThemeConfig);
        sb.append(", lightThemeConfigs=");
        sb.append(bottomBarItemThemeConfig2);
        sb.append(", itemStyle=");
        sb.append(itemStyle);
        sb.append(", dynamicInfoV2=");
        sb.append(list2);
        sb.append(", analytics=");
        sb.append(analyticsData);
        sb.append(", brandOfTheDayImageId=");
        sb.append(str14);
        sb.append(", bottomBarTheme=");
        sb.append(themeInfo);
        sb.append(", overlay=");
        sb.append(bottomBarOverlay);
        sb.append(", tooltipV2=");
        sb.append(dynamicTooltipV2Entity);
        sb.append(", themeVariant=");
        sb.append(themeVariant);
        sb.append(")");
        return sb.toString();
    }

    public BottomBarInfo(BottomBarType bottomBarType, String str, String str2, String str3, String str4, String str5, String str6, @NotNull CTA cta, List<BottomBarInfo> list, String str7, String str8, String str9, AccessibilityData accessibilityData, boolean z, boolean z2, @NotNull CreativeType creativeType, @NotNull String str10, @NotNull String str11, LottieStyle lottieStyle, LottieStyle lottieStyle2, String str12, LabelFont labelFont, LabelFont labelFont2, String str13, BottomBarItemThemeConfig bottomBarItemThemeConfig, BottomBarItemThemeConfig bottomBarItemThemeConfig2, ItemStyle itemStyle, List<BottomBarLottieDynamicConfig> list2, AnalyticsData analyticsData, String str14, Layout.Theme.ThemeInfo themeInfo, BottomBarOverlay bottomBarOverlay, DynamicTooltipV2Entity dynamicTooltipV2Entity, Layout.Theme.ThemeInfo.ThemeVariant themeVariant) {
        cta.getClass();
        creativeType.getClass();
        str10.getClass();
        str11.getClass();
        this.type = bottomBarType;
        this.title = str;
        this.subTitle = str2;
        this.selectedTextColor = str3;
        this.unSelectedTextColor = str4;
        this.selectedAssetId = str5;
        this.unSelectedAssetId = str6;
        this.cta = cta;
        this.items = list;
        this.unselectedBackgroundColor = str7;
        this.selectedBackgroundColor = str8;
        this.selectedImageTint = str9;
        this.accessibility = accessibilityData;
        this.defaultL1Tab = z;
        this.preSelectedTab = z2;
        this.assetType = creativeType;
        this.selectedPlaceholderImageId = str10;
        this.unselectedPlaceholderImageId = str11;
        this.selectedLotteStyle = lottieStyle;
        this.unselectedLotteStyle = lottieStyle2;
        this.id = str12;
        this.selectedTextStyle = labelFont;
        this.unselectedTextStyle = labelFont2;
        this.blIdentifier = str13;
        this.darkThemeConfigs = bottomBarItemThemeConfig;
        this.lightThemeConfigs = bottomBarItemThemeConfig2;
        this.itemStyle = itemStyle;
        this.dynamicInfoV2 = list2;
        this.analytics = analyticsData;
        this.brandOfTheDayImageId = str14;
        this.bottomBarTheme = themeInfo;
        this.overlay = bottomBarOverlay;
        this.tooltipV2 = dynamicTooltipV2Entity;
        this.themeVariant = themeVariant;
    }
}
