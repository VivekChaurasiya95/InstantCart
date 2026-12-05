package in.swiggy.android.tejas.commons.listing.navigation.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bY\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010&\u001a\u00020'\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/¢\u0006\u0004\b0\u00101J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0006HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00030#HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u007f\u001a\u00020'HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010*HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010-HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010/HÆ\u0003J¨\u0003\u0010\u0085\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010&\u001a\u00020'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/HÆ\u0001J\u0015\u0010\u0086\u0001\u001a\u00020\u00062\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010\u0088\u0001\u001a\u00030\u0089\u0001HÖ\u0001J\n\u0010\u008a\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u00105\"\u0004\b6\u00107R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00103R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u00103R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00103R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00103R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u00103R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00103R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00103R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u00103R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bB\u0010AR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bC\u0010AR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bD\u0010AR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\bG\u0010FR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010AR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u00103R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u00103R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u00103R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u00103R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bO\u0010AR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bP\u0010AR\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u00103R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u00103R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030#¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u00103R\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u00103R\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0013\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u00103R\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0013\u0010+\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u00103R\u0013\u0010,\u001a\u0004\u0018\u00010-¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0013\u0010.\u001a\u0004\u0018\u00010/¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`¨\u0006\u008b\u0001"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;", "", "id", "", EntityTileTextContainer.TITLE, "isSelected", "", "selectedBgColor", "unselectedBgColor", "selectedTextColor", "unselectedTextColor", "selectedBorderColor", "unselectedBorderColor", "imageUrl", "subTitle", "titleSelectedFont", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "titleUnselectedFont", "subTitleSelectedFont", "subTitleUnselectedFont", "selectedMediaDetails", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem;", "unselectedMediaDetails", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "singleTabTitleFont", "singleTabBgColor", "disabledImage", "disabledTextColor", "disabledBorderColor", "disabledTitleFont", "disabledSubTitleFont", "selectedImage", "unselectedImage", "colorGradient", "", "sliderColors", "mastheadBg", "themeMode", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "parentBackgroundColor", "tabBadge", "Lin/swiggy/android/tejas/commons/listing/navigation/model/TabBadge;", "tabMetaInfo", "autoScrollConfig", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem;Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/model/LabelFont;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/navigation/model/TabBadge;Ljava/lang/String;Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getId", "()Ljava/lang/String;", "getTitle", "()Z", "setSelected", "(Z)V", "getSelectedBgColor", "getUnselectedBgColor", "getSelectedTextColor", "getUnselectedTextColor", "getSelectedBorderColor", "getUnselectedBorderColor", "getImageUrl", "getSubTitle", "getTitleSelectedFont", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getTitleUnselectedFont", "getSubTitleSelectedFont", "getSubTitleUnselectedFont", "getSelectedMediaDetails", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MediaItem;", "getUnselectedMediaDetails", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getSingleTabTitleFont", "getSingleTabBgColor", "getDisabledImage", "getDisabledTextColor", "getDisabledBorderColor", "getDisabledTitleFont", "getDisabledSubTitleFont", "getSelectedImage", "getUnselectedImage", "getColorGradient", "()Ljava/util/List;", "getSliderColors", "getMastheadBg", "getThemeMode", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "getParentBackgroundColor", "getTabBadge", "()Lin/swiggy/android/tejas/commons/listing/navigation/model/TabBadge;", "getTabMetaInfo", "getAutoScrollConfig", "()Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Tab {
    private final AnalyticsData analyticsData;
    private final AutoscrollConfig autoScrollConfig;

    @NotNull
    private final List<String> colorGradient;
    private final CTA cta;
    private final String disabledBorderColor;
    private final String disabledImage;
    private final LabelFont disabledSubTitleFont;
    private final String disabledTextColor;
    private final LabelFont disabledTitleFont;

    @NotNull
    private final String id;

    @NotNull
    private final String imageUrl;
    private boolean isSelected;
    private final String mastheadBg;
    private final String parentBackgroundColor;

    @NotNull
    private final String selectedBgColor;

    @NotNull
    private final String selectedBorderColor;
    private final String selectedImage;
    private final MediaItem selectedMediaDetails;

    @NotNull
    private final String selectedTextColor;
    private final String singleTabBgColor;
    private final LabelFont singleTabTitleFont;
    private final String sliderColors;
    private final String subTitle;
    private final LabelFont subTitleSelectedFont;
    private final LabelFont subTitleUnselectedFont;
    private final TabBadge tabBadge;
    private final String tabMetaInfo;

    @NotNull
    private final ThemeType themeMode;

    @NotNull
    private final String title;
    private final LabelFont titleSelectedFont;
    private final LabelFont titleUnselectedFont;

    @NotNull
    private final String unselectedBgColor;

    @NotNull
    private final String unselectedBorderColor;
    private final String unselectedImage;
    private final MediaItem unselectedMediaDetails;

    @NotNull
    private final String unselectedTextColor;

    public Tab(String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, LabelFont labelFont, LabelFont labelFont2, LabelFont labelFont3, LabelFont labelFont4, MediaItem mediaItem, MediaItem mediaItem2, CTA cta, LabelFont labelFont5, String str11, String str12, String str13, String str14, LabelFont labelFont6, LabelFont labelFont7, String str15, String str16, List list, String str17, String str18, ThemeType themeType, String str19, TabBadge tabBadge, String str20, AutoscrollConfig autoscrollConfig, AnalyticsData analyticsData, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, str3, str4, str5, str6, str7, str8, str9, (i2 & 1024) != 0 ? null : str10, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : labelFont, (i2 & 4096) != 0 ? null : labelFont2, (i2 & 8192) != 0 ? null : labelFont3, (i2 & 16384) != 0 ? null : labelFont4, (32768 & i2) != 0 ? null : mediaItem, (65536 & i2) != 0 ? null : mediaItem2, (131072 & i2) != 0 ? null : cta, (262144 & i2) != 0 ? null : labelFont5, (524288 & i2) != 0 ? null : str11, (1048576 & i2) != 0 ? null : str12, (2097152 & i2) != 0 ? null : str13, (4194304 & i2) != 0 ? null : str14, (8388608 & i2) != 0 ? null : labelFont6, (16777216 & i2) != 0 ? null : labelFont7, (33554432 & i2) != 0 ? null : str15, (67108864 & i2) != 0 ? null : str16, (134217728 & i2) != 0 ? EmptyList.f87280a : list, (268435456 & i2) != 0 ? null : str17, (536870912 & i2) != 0 ? null : str18, (1073741824 & i2) != 0 ? ThemeType.THEME_TYPE_LIGHT : themeType, (i2 & Integer.MIN_VALUE) != 0 ? null : str19, (i3 & 1) != 0 ? null : tabBadge, (i3 & 2) != 0 ? null : str20, (i3 & 4) != 0 ? null : autoscrollConfig, (i3 & 8) != 0 ? null : analyticsData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Tab copy$default(Tab tab, String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, LabelFont labelFont, LabelFont labelFont2, LabelFont labelFont3, LabelFont labelFont4, MediaItem mediaItem, MediaItem mediaItem2, CTA cta, LabelFont labelFont5, String str11, String str12, String str13, String str14, LabelFont labelFont6, LabelFont labelFont7, String str15, String str16, List list, String str17, String str18, ThemeType themeType, String str19, TabBadge tabBadge, String str20, AutoscrollConfig autoscrollConfig, AnalyticsData analyticsData, int i2, int i3, Object obj) {
        AnalyticsData analyticsData2;
        AutoscrollConfig autoscrollConfig2;
        String str21 = (i2 & 1) != 0 ? tab.id : str;
        String str22 = (i2 & 2) != 0 ? tab.title : str2;
        boolean z2 = (i2 & 4) != 0 ? tab.isSelected : z;
        String str23 = (i2 & 8) != 0 ? tab.selectedBgColor : str3;
        String str24 = (i2 & 16) != 0 ? tab.unselectedBgColor : str4;
        String str25 = (i2 & 32) != 0 ? tab.selectedTextColor : str5;
        String str26 = (i2 & 64) != 0 ? tab.unselectedTextColor : str6;
        String str27 = (i2 & 128) != 0 ? tab.selectedBorderColor : str7;
        String str28 = (i2 & 256) != 0 ? tab.unselectedBorderColor : str8;
        String str29 = (i2 & 512) != 0 ? tab.imageUrl : str9;
        String str30 = (i2 & 1024) != 0 ? tab.subTitle : str10;
        LabelFont labelFont8 = (i2 & Barcode.FORMAT_PDF417) != 0 ? tab.titleSelectedFont : labelFont;
        LabelFont labelFont9 = (i2 & 4096) != 0 ? tab.titleUnselectedFont : labelFont2;
        LabelFont labelFont10 = (i2 & 8192) != 0 ? tab.subTitleSelectedFont : labelFont3;
        String str31 = str21;
        LabelFont labelFont11 = (i2 & 16384) != 0 ? tab.subTitleUnselectedFont : labelFont4;
        MediaItem mediaItem3 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? tab.selectedMediaDetails : mediaItem;
        MediaItem mediaItem4 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? tab.unselectedMediaDetails : mediaItem2;
        CTA cta2 = (i2 & 131072) != 0 ? tab.cta : cta;
        LabelFont labelFont12 = (i2 & 262144) != 0 ? tab.singleTabTitleFont : labelFont5;
        String str32 = (i2 & 524288) != 0 ? tab.singleTabBgColor : str11;
        String str33 = (i2 & 1048576) != 0 ? tab.disabledImage : str12;
        String str34 = (i2 & 2097152) != 0 ? tab.disabledTextColor : str13;
        String str35 = (i2 & 4194304) != 0 ? tab.disabledBorderColor : str14;
        LabelFont labelFont13 = (i2 & 8388608) != 0 ? tab.disabledTitleFont : labelFont6;
        LabelFont labelFont14 = (i2 & 16777216) != 0 ? tab.disabledSubTitleFont : labelFont7;
        String str36 = (i2 & 33554432) != 0 ? tab.selectedImage : str15;
        String str37 = (i2 & 67108864) != 0 ? tab.unselectedImage : str16;
        List list2 = (i2 & 134217728) != 0 ? tab.colorGradient : list;
        String str38 = (i2 & 268435456) != 0 ? tab.sliderColors : str17;
        String str39 = (i2 & 536870912) != 0 ? tab.mastheadBg : str18;
        ThemeType themeType2 = (i2 & 1073741824) != 0 ? tab.themeMode : themeType;
        String str40 = (i2 & Integer.MIN_VALUE) != 0 ? tab.parentBackgroundColor : str19;
        TabBadge tabBadge2 = (i3 & 1) != 0 ? tab.tabBadge : tabBadge;
        String str41 = (i3 & 2) != 0 ? tab.tabMetaInfo : str20;
        AutoscrollConfig autoscrollConfig3 = (i3 & 4) != 0 ? tab.autoScrollConfig : autoscrollConfig;
        if ((i3 & 8) != 0) {
            autoscrollConfig2 = autoscrollConfig3;
            analyticsData2 = tab.analyticsData;
        } else {
            analyticsData2 = analyticsData;
            autoscrollConfig2 = autoscrollConfig3;
        }
        return tab.copy(str31, str22, z2, str23, str24, str25, str26, str27, str28, str29, str30, labelFont8, labelFont9, labelFont10, labelFont11, mediaItem3, mediaItem4, cta2, labelFont12, str32, str33, str34, str35, labelFont13, labelFont14, str36, str37, list2, str38, str39, themeType2, str40, tabBadge2, str41, autoscrollConfig2, analyticsData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final LabelFont getTitleSelectedFont() {
        return this.titleSelectedFont;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final LabelFont getTitleUnselectedFont() {
        return this.titleUnselectedFont;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final LabelFont getSubTitleSelectedFont() {
        return this.subTitleSelectedFont;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final LabelFont getSubTitleUnselectedFont() {
        return this.subTitleUnselectedFont;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final MediaItem getSelectedMediaDetails() {
        return this.selectedMediaDetails;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final MediaItem getUnselectedMediaDetails() {
        return this.unselectedMediaDetails;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final LabelFont getSingleTabTitleFont() {
        return this.singleTabTitleFont;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSingleTabBgColor() {
        return this.singleTabBgColor;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getDisabledImage() {
        return this.disabledImage;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getDisabledTextColor() {
        return this.disabledTextColor;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getDisabledBorderColor() {
        return this.disabledBorderColor;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final LabelFont getDisabledTitleFont() {
        return this.disabledTitleFont;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final LabelFont getDisabledSubTitleFont() {
        return this.disabledSubTitleFont;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getSelectedImage() {
        return this.selectedImage;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getUnselectedImage() {
        return this.unselectedImage;
    }

    @NotNull
    public final List<String> component28() {
        return this.colorGradient;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getSliderColors() {
        return this.sliderColors;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getMastheadBg() {
        return this.mastheadBg;
    }

    @NotNull
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final ThemeType getThemeMode() {
        return this.themeMode;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getParentBackgroundColor() {
        return this.parentBackgroundColor;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final TabBadge getTabBadge() {
        return this.tabBadge;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getTabMetaInfo() {
        return this.tabMetaInfo;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final AutoscrollConfig getAutoScrollConfig() {
        return this.autoScrollConfig;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSelectedBgColor() {
        return this.selectedBgColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUnselectedBgColor() {
        return this.unselectedBgColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectedTextColor() {
        return this.selectedTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSelectedBorderColor() {
        return this.selectedBorderColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUnselectedBorderColor() {
        return this.unselectedBorderColor;
    }

    @NotNull
    public final Tab copy(@NotNull String id, @NotNull String title, boolean isSelected, @NotNull String selectedBgColor, @NotNull String unselectedBgColor, @NotNull String selectedTextColor, @NotNull String unselectedTextColor, @NotNull String selectedBorderColor, @NotNull String unselectedBorderColor, @NotNull String imageUrl, String subTitle, LabelFont titleSelectedFont, LabelFont titleUnselectedFont, LabelFont subTitleSelectedFont, LabelFont subTitleUnselectedFont, MediaItem selectedMediaDetails, MediaItem unselectedMediaDetails, CTA cta, LabelFont singleTabTitleFont, String singleTabBgColor, String disabledImage, String disabledTextColor, String disabledBorderColor, LabelFont disabledTitleFont, LabelFont disabledSubTitleFont, String selectedImage, String unselectedImage, @NotNull List<String> colorGradient, String sliderColors, String mastheadBg, @NotNull ThemeType themeMode, String parentBackgroundColor, TabBadge tabBadge, String tabMetaInfo, AutoscrollConfig autoScrollConfig, AnalyticsData analyticsData) {
        a.w(id, title, selectedBgColor, unselectedBgColor, selectedTextColor);
        unselectedTextColor.getClass();
        selectedBorderColor.getClass();
        unselectedBorderColor.getClass();
        imageUrl.getClass();
        colorGradient.getClass();
        themeMode.getClass();
        return new Tab(id, title, isSelected, selectedBgColor, unselectedBgColor, selectedTextColor, unselectedTextColor, selectedBorderColor, unselectedBorderColor, imageUrl, subTitle, titleSelectedFont, titleUnselectedFont, subTitleSelectedFont, subTitleUnselectedFont, selectedMediaDetails, unselectedMediaDetails, cta, singleTabTitleFont, singleTabBgColor, disabledImage, disabledTextColor, disabledBorderColor, disabledTitleFont, disabledSubTitleFont, selectedImage, unselectedImage, colorGradient, sliderColors, mastheadBg, themeMode, parentBackgroundColor, tabBadge, tabMetaInfo, autoScrollConfig, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tab)) {
            return false;
        }
        Tab tab = (Tab) other;
        return Intrinsics.e(this.id, tab.id) && Intrinsics.e(this.title, tab.title) && this.isSelected == tab.isSelected && Intrinsics.e(this.selectedBgColor, tab.selectedBgColor) && Intrinsics.e(this.unselectedBgColor, tab.unselectedBgColor) && Intrinsics.e(this.selectedTextColor, tab.selectedTextColor) && Intrinsics.e(this.unselectedTextColor, tab.unselectedTextColor) && Intrinsics.e(this.selectedBorderColor, tab.selectedBorderColor) && Intrinsics.e(this.unselectedBorderColor, tab.unselectedBorderColor) && Intrinsics.e(this.imageUrl, tab.imageUrl) && Intrinsics.e(this.subTitle, tab.subTitle) && this.titleSelectedFont == tab.titleSelectedFont && this.titleUnselectedFont == tab.titleUnselectedFont && this.subTitleSelectedFont == tab.subTitleSelectedFont && this.subTitleUnselectedFont == tab.subTitleUnselectedFont && Intrinsics.e(this.selectedMediaDetails, tab.selectedMediaDetails) && Intrinsics.e(this.unselectedMediaDetails, tab.unselectedMediaDetails) && Intrinsics.e(this.cta, tab.cta) && this.singleTabTitleFont == tab.singleTabTitleFont && Intrinsics.e(this.singleTabBgColor, tab.singleTabBgColor) && Intrinsics.e(this.disabledImage, tab.disabledImage) && Intrinsics.e(this.disabledTextColor, tab.disabledTextColor) && Intrinsics.e(this.disabledBorderColor, tab.disabledBorderColor) && this.disabledTitleFont == tab.disabledTitleFont && this.disabledSubTitleFont == tab.disabledSubTitleFont && Intrinsics.e(this.selectedImage, tab.selectedImage) && Intrinsics.e(this.unselectedImage, tab.unselectedImage) && Intrinsics.e(this.colorGradient, tab.colorGradient) && Intrinsics.e(this.sliderColors, tab.sliderColors) && Intrinsics.e(this.mastheadBg, tab.mastheadBg) && this.themeMode == tab.themeMode && Intrinsics.e(this.parentBackgroundColor, tab.parentBackgroundColor) && Intrinsics.e(this.tabBadge, tab.tabBadge) && Intrinsics.e(this.tabMetaInfo, tab.tabMetaInfo) && Intrinsics.e(this.autoScrollConfig, tab.autoScrollConfig) && Intrinsics.e(this.analyticsData, tab.analyticsData);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final AutoscrollConfig getAutoScrollConfig() {
        return this.autoScrollConfig;
    }

    @NotNull
    public final List<String> getColorGradient() {
        return this.colorGradient;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getDisabledBorderColor() {
        return this.disabledBorderColor;
    }

    public final String getDisabledImage() {
        return this.disabledImage;
    }

    public final LabelFont getDisabledSubTitleFont() {
        return this.disabledSubTitleFont;
    }

    public final String getDisabledTextColor() {
        return this.disabledTextColor;
    }

    public final LabelFont getDisabledTitleFont() {
        return this.disabledTitleFont;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getMastheadBg() {
        return this.mastheadBg;
    }

    public final String getParentBackgroundColor() {
        return this.parentBackgroundColor;
    }

    @NotNull
    public final String getSelectedBgColor() {
        return this.selectedBgColor;
    }

    @NotNull
    public final String getSelectedBorderColor() {
        return this.selectedBorderColor;
    }

    public final String getSelectedImage() {
        return this.selectedImage;
    }

    public final MediaItem getSelectedMediaDetails() {
        return this.selectedMediaDetails;
    }

    @NotNull
    public final String getSelectedTextColor() {
        return this.selectedTextColor;
    }

    public final String getSingleTabBgColor() {
        return this.singleTabBgColor;
    }

    public final LabelFont getSingleTabTitleFont() {
        return this.singleTabTitleFont;
    }

    public final String getSliderColors() {
        return this.sliderColors;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final LabelFont getSubTitleSelectedFont() {
        return this.subTitleSelectedFont;
    }

    public final LabelFont getSubTitleUnselectedFont() {
        return this.subTitleUnselectedFont;
    }

    public final TabBadge getTabBadge() {
        return this.tabBadge;
    }

    public final String getTabMetaInfo() {
        return this.tabMetaInfo;
    }

    @NotNull
    public final ThemeType getThemeMode() {
        return this.themeMode;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final LabelFont getTitleSelectedFont() {
        return this.titleSelectedFont;
    }

    public final LabelFont getTitleUnselectedFont() {
        return this.titleUnselectedFont;
    }

    @NotNull
    public final String getUnselectedBgColor() {
        return this.unselectedBgColor;
    }

    @NotNull
    public final String getUnselectedBorderColor() {
        return this.unselectedBorderColor;
    }

    public final String getUnselectedImage() {
        return this.unselectedImage;
    }

    public final MediaItem getUnselectedMediaDetails() {
        return this.unselectedMediaDetails;
    }

    @NotNull
    public final String getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    public int hashCode() {
        int iB = w.b(w.b(w.b(w.b(w.b(w.b(w.b(w.c(w.b(this.id.hashCode() * 31, 31, this.title), 31, this.isSelected), 31, this.selectedBgColor), 31, this.unselectedBgColor), 31, this.selectedTextColor), 31, this.unselectedTextColor), 31, this.selectedBorderColor), 31, this.unselectedBorderColor), 31, this.imageUrl);
        String str = this.subTitle;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        LabelFont labelFont = this.titleSelectedFont;
        int iHashCode2 = (iHashCode + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        LabelFont labelFont2 = this.titleUnselectedFont;
        int iHashCode3 = (iHashCode2 + (labelFont2 == null ? 0 : labelFont2.hashCode())) * 31;
        LabelFont labelFont3 = this.subTitleSelectedFont;
        int iHashCode4 = (iHashCode3 + (labelFont3 == null ? 0 : labelFont3.hashCode())) * 31;
        LabelFont labelFont4 = this.subTitleUnselectedFont;
        int iHashCode5 = (iHashCode4 + (labelFont4 == null ? 0 : labelFont4.hashCode())) * 31;
        MediaItem mediaItem = this.selectedMediaDetails;
        int iHashCode6 = (iHashCode5 + (mediaItem == null ? 0 : mediaItem.hashCode())) * 31;
        MediaItem mediaItem2 = this.unselectedMediaDetails;
        int iHashCode7 = (iHashCode6 + (mediaItem2 == null ? 0 : mediaItem2.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode8 = (iHashCode7 + (cta == null ? 0 : cta.hashCode())) * 31;
        LabelFont labelFont5 = this.singleTabTitleFont;
        int iHashCode9 = (iHashCode8 + (labelFont5 == null ? 0 : labelFont5.hashCode())) * 31;
        String str2 = this.singleTabBgColor;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.disabledImage;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.disabledTextColor;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.disabledBorderColor;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        LabelFont labelFont6 = this.disabledTitleFont;
        int iHashCode14 = (iHashCode13 + (labelFont6 == null ? 0 : labelFont6.hashCode())) * 31;
        LabelFont labelFont7 = this.disabledSubTitleFont;
        int iHashCode15 = (iHashCode14 + (labelFont7 == null ? 0 : labelFont7.hashCode())) * 31;
        String str6 = this.selectedImage;
        int iHashCode16 = (iHashCode15 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.unselectedImage;
        int iD = l.d((iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.colorGradient);
        String str8 = this.sliderColors;
        int iHashCode17 = (iD + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mastheadBg;
        int iHashCode18 = (this.themeMode.hashCode() + ((iHashCode17 + (str9 == null ? 0 : str9.hashCode())) * 31)) * 31;
        String str10 = this.parentBackgroundColor;
        int iHashCode19 = (iHashCode18 + (str10 == null ? 0 : str10.hashCode())) * 31;
        TabBadge tabBadge = this.tabBadge;
        int iHashCode20 = (iHashCode19 + (tabBadge == null ? 0 : tabBadge.hashCode())) * 31;
        String str11 = this.tabMetaInfo;
        int iHashCode21 = (iHashCode20 + (str11 == null ? 0 : str11.hashCode())) * 31;
        AutoscrollConfig autoscrollConfig = this.autoScrollConfig;
        int iHashCode22 = (iHashCode21 + (autoscrollConfig == null ? 0 : autoscrollConfig.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode22 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.title;
        boolean z = this.isSelected;
        String str3 = this.selectedBgColor;
        String str4 = this.unselectedBgColor;
        String str5 = this.selectedTextColor;
        String str6 = this.unselectedTextColor;
        String str7 = this.selectedBorderColor;
        String str8 = this.unselectedBorderColor;
        String str9 = this.imageUrl;
        String str10 = this.subTitle;
        LabelFont labelFont = this.titleSelectedFont;
        LabelFont labelFont2 = this.titleUnselectedFont;
        LabelFont labelFont3 = this.subTitleSelectedFont;
        LabelFont labelFont4 = this.subTitleUnselectedFont;
        MediaItem mediaItem = this.selectedMediaDetails;
        MediaItem mediaItem2 = this.unselectedMediaDetails;
        CTA cta = this.cta;
        LabelFont labelFont5 = this.singleTabTitleFont;
        String str11 = this.singleTabBgColor;
        String str12 = this.disabledImage;
        String str13 = this.disabledTextColor;
        String str14 = this.disabledBorderColor;
        LabelFont labelFont6 = this.disabledTitleFont;
        LabelFont labelFont7 = this.disabledSubTitleFont;
        String str15 = this.selectedImage;
        String str16 = this.unselectedImage;
        List<String> list = this.colorGradient;
        String str17 = this.sliderColors;
        String str18 = this.mastheadBg;
        ThemeType themeType = this.themeMode;
        String str19 = this.parentBackgroundColor;
        TabBadge tabBadge = this.tabBadge;
        String str20 = this.tabMetaInfo;
        AutoscrollConfig autoscrollConfig = this.autoScrollConfig;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sbW = w.w("Tab(id=", str, ", title=", str2, ", isSelected=");
        a.B(sbW, z, ", selectedBgColor=", str3, ", unselectedBgColor=");
        a.z(sbW, str4, ", selectedTextColor=", str5, ", unselectedTextColor=");
        a.z(sbW, str6, ", selectedBorderColor=", str7, ", unselectedBorderColor=");
        a.z(sbW, str8, ", imageUrl=", str9, ", subTitle=");
        sbW.append(str10);
        sbW.append(", titleSelectedFont=");
        sbW.append(labelFont);
        sbW.append(", titleUnselectedFont=");
        sbW.append(labelFont2);
        sbW.append(", subTitleSelectedFont=");
        sbW.append(labelFont3);
        sbW.append(", subTitleUnselectedFont=");
        sbW.append(labelFont4);
        sbW.append(", selectedMediaDetails=");
        sbW.append(mediaItem);
        sbW.append(", unselectedMediaDetails=");
        sbW.append(mediaItem2);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", singleTabTitleFont=");
        sbW.append(labelFont5);
        sbW.append(", singleTabBgColor=");
        sbW.append(str11);
        sbW.append(", disabledImage=");
        a.z(sbW, str12, ", disabledTextColor=", str13, ", disabledBorderColor=");
        sbW.append(str14);
        sbW.append(", disabledTitleFont=");
        sbW.append(labelFont6);
        sbW.append(", disabledSubTitleFont=");
        sbW.append(labelFont7);
        sbW.append(", selectedImage=");
        sbW.append(str15);
        sbW.append(", unselectedImage=");
        androidx.activity.a.A(sbW, str16, ", colorGradient=", list, ", sliderColors=");
        a.z(sbW, str17, ", mastheadBg=", str18, ", themeMode=");
        sbW.append(themeType);
        sbW.append(", parentBackgroundColor=");
        sbW.append(str19);
        sbW.append(", tabBadge=");
        sbW.append(tabBadge);
        sbW.append(", tabMetaInfo=");
        sbW.append(str20);
        sbW.append(", autoScrollConfig=");
        sbW.append(autoscrollConfig);
        sbW.append(", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(")");
        return sbW.toString();
    }

    public Tab(@NotNull String str, @NotNull String str2, boolean z, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, String str10, LabelFont labelFont, LabelFont labelFont2, LabelFont labelFont3, LabelFont labelFont4, MediaItem mediaItem, MediaItem mediaItem2, CTA cta, LabelFont labelFont5, String str11, String str12, String str13, String str14, LabelFont labelFont6, LabelFont labelFont7, String str15, String str16, @NotNull List<String> list, String str17, String str18, @NotNull ThemeType themeType, String str19, TabBadge tabBadge, String str20, AutoscrollConfig autoscrollConfig, AnalyticsData analyticsData) {
        a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        list.getClass();
        themeType.getClass();
        this.id = str;
        this.title = str2;
        this.isSelected = z;
        this.selectedBgColor = str3;
        this.unselectedBgColor = str4;
        this.selectedTextColor = str5;
        this.unselectedTextColor = str6;
        this.selectedBorderColor = str7;
        this.unselectedBorderColor = str8;
        this.imageUrl = str9;
        this.subTitle = str10;
        this.titleSelectedFont = labelFont;
        this.titleUnselectedFont = labelFont2;
        this.subTitleSelectedFont = labelFont3;
        this.subTitleUnselectedFont = labelFont4;
        this.selectedMediaDetails = mediaItem;
        this.unselectedMediaDetails = mediaItem2;
        this.cta = cta;
        this.singleTabTitleFont = labelFont5;
        this.singleTabBgColor = str11;
        this.disabledImage = str12;
        this.disabledTextColor = str13;
        this.disabledBorderColor = str14;
        this.disabledTitleFont = labelFont6;
        this.disabledSubTitleFont = labelFont7;
        this.selectedImage = str15;
        this.unselectedImage = str16;
        this.colorGradient = list;
        this.sliderColors = str17;
        this.mastheadBg = str18;
        this.themeMode = themeType;
        this.parentBackgroundColor = str19;
        this.tabBadge = tabBadge;
        this.tabMetaInfo = str20;
        this.autoScrollConfig = autoscrollConfig;
        this.analyticsData = analyticsData;
    }
}
