package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.airbnb.lottie.compose.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bJ\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0006HÆ\u0003J\t\u0010[\u001a\u00020\u0006HÆ\u0003J\t\u0010\\\u001a\u00020\tHÆ\u0003J\t\u0010]\u001a\u00020\tHÆ\u0003J\t\u0010^\u001a\u00020\fHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010`\u001a\u00020\u0010HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010b\u001a\u00020\u0006HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010!HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010%HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010'HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010)HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010+HÆ\u0003J\u0097\u0002\u0010p\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+HÆ\u0001J\u0013\u0010q\u001a\u00020\u00062\b\u0010r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010s\u001a\u00020\u0003HÖ\u0001J\t\u0010t\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b?\u00102R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0013\u0010\"\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bN\u0010ER\u0013\u0010#\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bO\u0010ER\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0013\u0010&\u001a\u0004\u0018\u00010'¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0013\u0010*\u001a\u0004\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\bV\u0010W¨\u0006u"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "", "rows", "", "columns", "horizontalScrollEnabled", "", "shouldSnap", "itemSpacing", "", "lineSpacing", "widgetPadding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "containerStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "scrollBarInfo", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollBarInfo;", "separatorsVisible", "separatorConfig", "Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorConfig;", "autoscrollConfig", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "backgroundColor", "", "borderStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorderStyle;", "widgetTheme", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "itemOrdering", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridItemOrdering;", "scrollDotIndicator", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;", "displayStyle", "backgroundAsset", "foregroundAsset", "Lin/swiggy/android/tejas/commons/listing/grid/model/AssetData;", "pageIndicator", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridPageIndicator;", "backGroundInfo", "Lin/swiggy/android/tejas/commons/listing/grid/model/BackgroundInfo;", "gridGyroConfig", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridGyroConfig;", "<init>", "(IIZZFFLin/swiggy/android/tejas/commons/listing/grid/model/Padding;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollBarInfo;ZLin/swiggy/android/tejas/commons/listing/grid/model/SeparatorConfig;Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorderStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;Lin/swiggy/android/tejas/commons/listing/grid/model/GridItemOrdering;Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/AssetData;Lin/swiggy/android/tejas/commons/listing/grid/model/GridPageIndicator;Lin/swiggy/android/tejas/commons/listing/grid/model/BackgroundInfo;Lin/swiggy/android/tejas/commons/listing/grid/model/GridGyroConfig;)V", "getRows", "()I", "getColumns", "getHorizontalScrollEnabled", "()Z", "getShouldSnap", "getItemSpacing", "()F", "getLineSpacing", "getWidgetPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "getScrollBarInfo", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollBarInfo;", "getSeparatorsVisible", "getSeparatorConfig", "()Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorConfig;", "getAutoscrollConfig", "()Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "getBackgroundColor", "()Ljava/lang/String;", "getBorderStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorderStyle;", "getWidgetTheme", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "getItemOrdering", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridItemOrdering;", "getScrollDotIndicator", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;", "getDisplayStyle", "getBackgroundAsset", "getForegroundAsset", "()Lin/swiggy/android/tejas/commons/listing/grid/model/AssetData;", "getPageIndicator", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridPageIndicator;", "getBackGroundInfo", "()Lin/swiggy/android/tejas/commons/listing/grid/model/BackgroundInfo;", "getGridGyroConfig", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridGyroConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridLayout {
    private final AutoscrollConfig autoscrollConfig;
    private final BackgroundInfo backGroundInfo;
    private final String backgroundAsset;
    private final String backgroundColor;
    private final WidgetBorderStyle borderStyle;
    private final int columns;

    @NotNull
    private final ContainerStyle containerStyle;
    private final CornerRadius cornerRadius;
    private final String displayStyle;
    private final AssetData foregroundAsset;
    private final GridGyroConfig gridGyroConfig;
    private final boolean horizontalScrollEnabled;
    private final GridItemOrdering itemOrdering;
    private final float itemSpacing;
    private final float lineSpacing;
    private final GridPageIndicator pageIndicator;
    private final int rows;
    private final GridScrollBarInfo scrollBarInfo;
    private final GridScrollDotIndicator scrollDotIndicator;
    private final SeparatorConfig separatorConfig;
    private final boolean separatorsVisible;
    private final boolean shouldSnap;

    @NotNull
    private final Padding widgetPadding;
    private final WidgetTheme widgetTheme;

    public /* synthetic */ GridLayout(int i2, int i3, boolean z, boolean z2, float f2, float f3, Padding padding, CornerRadius cornerRadius, ContainerStyle containerStyle, GridScrollBarInfo gridScrollBarInfo, boolean z3, SeparatorConfig separatorConfig, AutoscrollConfig autoscrollConfig, String str, WidgetBorderStyle widgetBorderStyle, WidgetTheme widgetTheme, GridItemOrdering gridItemOrdering, GridScrollDotIndicator gridScrollDotIndicator, String str2, String str3, AssetData assetData, GridPageIndicator gridPageIndicator, BackgroundInfo backgroundInfo, GridGyroConfig gridGyroConfig, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, z, z2, f2, f3, padding, (i4 & 128) != 0 ? null : cornerRadius, containerStyle, (i4 & 512) != 0 ? null : gridScrollBarInfo, z3, (i4 & Barcode.FORMAT_PDF417) != 0 ? null : separatorConfig, (i4 & 4096) != 0 ? null : autoscrollConfig, (i4 & 8192) != 0 ? null : str, (i4 & 16384) != 0 ? null : widgetBorderStyle, (32768 & i4) != 0 ? null : widgetTheme, (65536 & i4) != 0 ? null : gridItemOrdering, (131072 & i4) != 0 ? null : gridScrollDotIndicator, (262144 & i4) != 0 ? null : str2, (524288 & i4) != 0 ? null : str3, (1048576 & i4) != 0 ? null : assetData, (2097152 & i4) != 0 ? null : gridPageIndicator, (4194304 & i4) != 0 ? null : backgroundInfo, (i4 & 8388608) != 0 ? null : gridGyroConfig);
    }

    public static /* synthetic */ GridLayout copy$default(GridLayout gridLayout, int i2, int i3, boolean z, boolean z2, float f2, float f3, Padding padding, CornerRadius cornerRadius, ContainerStyle containerStyle, GridScrollBarInfo gridScrollBarInfo, boolean z3, SeparatorConfig separatorConfig, AutoscrollConfig autoscrollConfig, String str, WidgetBorderStyle widgetBorderStyle, WidgetTheme widgetTheme, GridItemOrdering gridItemOrdering, GridScrollDotIndicator gridScrollDotIndicator, String str2, String str3, AssetData assetData, GridPageIndicator gridPageIndicator, BackgroundInfo backgroundInfo, GridGyroConfig gridGyroConfig, int i4, Object obj) {
        GridGyroConfig gridGyroConfig2;
        BackgroundInfo backgroundInfo2;
        int i5 = (i4 & 1) != 0 ? gridLayout.rows : i2;
        int i6 = (i4 & 2) != 0 ? gridLayout.columns : i3;
        boolean z4 = (i4 & 4) != 0 ? gridLayout.horizontalScrollEnabled : z;
        boolean z5 = (i4 & 8) != 0 ? gridLayout.shouldSnap : z2;
        float f4 = (i4 & 16) != 0 ? gridLayout.itemSpacing : f2;
        float f5 = (i4 & 32) != 0 ? gridLayout.lineSpacing : f3;
        Padding padding2 = (i4 & 64) != 0 ? gridLayout.widgetPadding : padding;
        CornerRadius cornerRadius2 = (i4 & 128) != 0 ? gridLayout.cornerRadius : cornerRadius;
        ContainerStyle containerStyle2 = (i4 & 256) != 0 ? gridLayout.containerStyle : containerStyle;
        GridScrollBarInfo gridScrollBarInfo2 = (i4 & 512) != 0 ? gridLayout.scrollBarInfo : gridScrollBarInfo;
        boolean z6 = (i4 & 1024) != 0 ? gridLayout.separatorsVisible : z3;
        SeparatorConfig separatorConfig2 = (i4 & Barcode.FORMAT_PDF417) != 0 ? gridLayout.separatorConfig : separatorConfig;
        AutoscrollConfig autoscrollConfig2 = (i4 & 4096) != 0 ? gridLayout.autoscrollConfig : autoscrollConfig;
        String str4 = (i4 & 8192) != 0 ? gridLayout.backgroundColor : str;
        int i7 = i5;
        WidgetBorderStyle widgetBorderStyle2 = (i4 & 16384) != 0 ? gridLayout.borderStyle : widgetBorderStyle;
        WidgetTheme widgetTheme2 = (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? gridLayout.widgetTheme : widgetTheme;
        GridItemOrdering gridItemOrdering2 = (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? gridLayout.itemOrdering : gridItemOrdering;
        GridScrollDotIndicator gridScrollDotIndicator2 = (i4 & 131072) != 0 ? gridLayout.scrollDotIndicator : gridScrollDotIndicator;
        String str5 = (i4 & 262144) != 0 ? gridLayout.displayStyle : str2;
        String str6 = (i4 & 524288) != 0 ? gridLayout.backgroundAsset : str3;
        AssetData assetData2 = (i4 & 1048576) != 0 ? gridLayout.foregroundAsset : assetData;
        GridPageIndicator gridPageIndicator2 = (i4 & 2097152) != 0 ? gridLayout.pageIndicator : gridPageIndicator;
        BackgroundInfo backgroundInfo3 = (i4 & 4194304) != 0 ? gridLayout.backGroundInfo : backgroundInfo;
        if ((i4 & 8388608) != 0) {
            backgroundInfo2 = backgroundInfo3;
            gridGyroConfig2 = gridLayout.gridGyroConfig;
        } else {
            gridGyroConfig2 = gridGyroConfig;
            backgroundInfo2 = backgroundInfo3;
        }
        return gridLayout.copy(i7, i6, z4, z5, f4, f5, padding2, cornerRadius2, containerStyle2, gridScrollBarInfo2, z6, separatorConfig2, autoscrollConfig2, str4, widgetBorderStyle2, widgetTheme2, gridItemOrdering2, gridScrollDotIndicator2, str5, str6, assetData2, gridPageIndicator2, backgroundInfo2, gridGyroConfig2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRows() {
        return this.rows;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final GridScrollBarInfo getScrollBarInfo() {
        return this.scrollBarInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getSeparatorsVisible() {
        return this.separatorsVisible;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final SeparatorConfig getSeparatorConfig() {
        return this.separatorConfig;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final AutoscrollConfig getAutoscrollConfig() {
        return this.autoscrollConfig;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final WidgetBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final GridItemOrdering getItemOrdering() {
        return this.itemOrdering;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final GridScrollDotIndicator getScrollDotIndicator() {
        return this.scrollDotIndicator;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getDisplayStyle() {
        return this.displayStyle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getColumns() {
        return this.columns;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getBackgroundAsset() {
        return this.backgroundAsset;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final AssetData getForegroundAsset() {
        return this.foregroundAsset;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final GridPageIndicator getPageIndicator() {
        return this.pageIndicator;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final BackgroundInfo getBackGroundInfo() {
        return this.backGroundInfo;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final GridGyroConfig getGridGyroConfig() {
        return this.gridGyroConfig;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHorizontalScrollEnabled() {
        return this.horizontalScrollEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShouldSnap() {
        return this.shouldSnap;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getItemSpacing() {
        return this.itemSpacing;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getLineSpacing() {
        return this.lineSpacing;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Padding getWidgetPadding() {
        return this.widgetPadding;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ContainerStyle getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final GridLayout copy(int rows, int columns, boolean horizontalScrollEnabled, boolean shouldSnap, float itemSpacing, float lineSpacing, @NotNull Padding widgetPadding, CornerRadius cornerRadius, @NotNull ContainerStyle containerStyle, GridScrollBarInfo scrollBarInfo, boolean separatorsVisible, SeparatorConfig separatorConfig, AutoscrollConfig autoscrollConfig, String backgroundColor, WidgetBorderStyle borderStyle, WidgetTheme widgetTheme, GridItemOrdering itemOrdering, GridScrollDotIndicator scrollDotIndicator, String displayStyle, String backgroundAsset, AssetData foregroundAsset, GridPageIndicator pageIndicator, BackgroundInfo backGroundInfo, GridGyroConfig gridGyroConfig) {
        widgetPadding.getClass();
        containerStyle.getClass();
        return new GridLayout(rows, columns, horizontalScrollEnabled, shouldSnap, itemSpacing, lineSpacing, widgetPadding, cornerRadius, containerStyle, scrollBarInfo, separatorsVisible, separatorConfig, autoscrollConfig, backgroundColor, borderStyle, widgetTheme, itemOrdering, scrollDotIndicator, displayStyle, backgroundAsset, foregroundAsset, pageIndicator, backGroundInfo, gridGyroConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridLayout)) {
            return false;
        }
        GridLayout gridLayout = (GridLayout) other;
        return this.rows == gridLayout.rows && this.columns == gridLayout.columns && this.horizontalScrollEnabled == gridLayout.horizontalScrollEnabled && this.shouldSnap == gridLayout.shouldSnap && Float.compare(this.itemSpacing, gridLayout.itemSpacing) == 0 && Float.compare(this.lineSpacing, gridLayout.lineSpacing) == 0 && Intrinsics.e(this.widgetPadding, gridLayout.widgetPadding) && Intrinsics.e(this.cornerRadius, gridLayout.cornerRadius) && Intrinsics.e(this.containerStyle, gridLayout.containerStyle) && Intrinsics.e(this.scrollBarInfo, gridLayout.scrollBarInfo) && this.separatorsVisible == gridLayout.separatorsVisible && Intrinsics.e(this.separatorConfig, gridLayout.separatorConfig) && Intrinsics.e(this.autoscrollConfig, gridLayout.autoscrollConfig) && Intrinsics.e(this.backgroundColor, gridLayout.backgroundColor) && Intrinsics.e(this.borderStyle, gridLayout.borderStyle) && Intrinsics.e(this.widgetTheme, gridLayout.widgetTheme) && this.itemOrdering == gridLayout.itemOrdering && Intrinsics.e(this.scrollDotIndicator, gridLayout.scrollDotIndicator) && Intrinsics.e(this.displayStyle, gridLayout.displayStyle) && Intrinsics.e(this.backgroundAsset, gridLayout.backgroundAsset) && Intrinsics.e(this.foregroundAsset, gridLayout.foregroundAsset) && Intrinsics.e(this.pageIndicator, gridLayout.pageIndicator) && Intrinsics.e(this.backGroundInfo, gridLayout.backGroundInfo) && Intrinsics.e(this.gridGyroConfig, gridLayout.gridGyroConfig);
    }

    public final AutoscrollConfig getAutoscrollConfig() {
        return this.autoscrollConfig;
    }

    public final BackgroundInfo getBackGroundInfo() {
        return this.backGroundInfo;
    }

    public final String getBackgroundAsset() {
        return this.backgroundAsset;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final WidgetBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    public final int getColumns() {
        return this.columns;
    }

    @NotNull
    public final ContainerStyle getContainerStyle() {
        return this.containerStyle;
    }

    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getDisplayStyle() {
        return this.displayStyle;
    }

    public final AssetData getForegroundAsset() {
        return this.foregroundAsset;
    }

    public final GridGyroConfig getGridGyroConfig() {
        return this.gridGyroConfig;
    }

    public final boolean getHorizontalScrollEnabled() {
        return this.horizontalScrollEnabled;
    }

    public final GridItemOrdering getItemOrdering() {
        return this.itemOrdering;
    }

    public final float getItemSpacing() {
        return this.itemSpacing;
    }

    public final float getLineSpacing() {
        return this.lineSpacing;
    }

    public final GridPageIndicator getPageIndicator() {
        return this.pageIndicator;
    }

    public final int getRows() {
        return this.rows;
    }

    public final GridScrollBarInfo getScrollBarInfo() {
        return this.scrollBarInfo;
    }

    public final GridScrollDotIndicator getScrollDotIndicator() {
        return this.scrollDotIndicator;
    }

    public final SeparatorConfig getSeparatorConfig() {
        return this.separatorConfig;
    }

    public final boolean getSeparatorsVisible() {
        return this.separatorsVisible;
    }

    public final boolean getShouldSnap() {
        return this.shouldSnap;
    }

    @NotNull
    public final Padding getWidgetPadding() {
        return this.widgetPadding;
    }

    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    public int hashCode() {
        int iHashCode = (this.widgetPadding.hashCode() + a1.c(this.lineSpacing, a1.c(this.itemSpacing, w.c(w.c(l.b(this.columns, Integer.hashCode(this.rows) * 31, 31), 31, this.horizontalScrollEnabled), 31, this.shouldSnap), 31), 31)) * 31;
        CornerRadius cornerRadius = this.cornerRadius;
        int iHashCode2 = (this.containerStyle.hashCode() + ((iHashCode + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31)) * 31;
        GridScrollBarInfo gridScrollBarInfo = this.scrollBarInfo;
        int iC = w.c((iHashCode2 + (gridScrollBarInfo == null ? 0 : gridScrollBarInfo.hashCode())) * 31, 31, this.separatorsVisible);
        SeparatorConfig separatorConfig = this.separatorConfig;
        int iHashCode3 = (iC + (separatorConfig == null ? 0 : separatorConfig.hashCode())) * 31;
        AutoscrollConfig autoscrollConfig = this.autoscrollConfig;
        int iHashCode4 = (iHashCode3 + (autoscrollConfig == null ? 0 : autoscrollConfig.hashCode())) * 31;
        String str = this.backgroundColor;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        WidgetBorderStyle widgetBorderStyle = this.borderStyle;
        int iHashCode6 = (iHashCode5 + (widgetBorderStyle == null ? 0 : widgetBorderStyle.hashCode())) * 31;
        WidgetTheme widgetTheme = this.widgetTheme;
        int iHashCode7 = (iHashCode6 + (widgetTheme == null ? 0 : widgetTheme.hashCode())) * 31;
        GridItemOrdering gridItemOrdering = this.itemOrdering;
        int iHashCode8 = (iHashCode7 + (gridItemOrdering == null ? 0 : gridItemOrdering.hashCode())) * 31;
        GridScrollDotIndicator gridScrollDotIndicator = this.scrollDotIndicator;
        int iHashCode9 = (iHashCode8 + (gridScrollDotIndicator == null ? 0 : gridScrollDotIndicator.hashCode())) * 31;
        String str2 = this.displayStyle;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundAsset;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AssetData assetData = this.foregroundAsset;
        int iHashCode12 = (iHashCode11 + (assetData == null ? 0 : assetData.hashCode())) * 31;
        GridPageIndicator gridPageIndicator = this.pageIndicator;
        int iHashCode13 = (iHashCode12 + (gridPageIndicator == null ? 0 : gridPageIndicator.hashCode())) * 31;
        BackgroundInfo backgroundInfo = this.backGroundInfo;
        int iHashCode14 = (iHashCode13 + (backgroundInfo == null ? 0 : backgroundInfo.hashCode())) * 31;
        GridGyroConfig gridGyroConfig = this.gridGyroConfig;
        return iHashCode14 + (gridGyroConfig != null ? gridGyroConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.rows;
        int i3 = this.columns;
        boolean z = this.horizontalScrollEnabled;
        boolean z2 = this.shouldSnap;
        float f2 = this.itemSpacing;
        float f3 = this.lineSpacing;
        Padding padding = this.widgetPadding;
        CornerRadius cornerRadius = this.cornerRadius;
        ContainerStyle containerStyle = this.containerStyle;
        GridScrollBarInfo gridScrollBarInfo = this.scrollBarInfo;
        boolean z3 = this.separatorsVisible;
        SeparatorConfig separatorConfig = this.separatorConfig;
        AutoscrollConfig autoscrollConfig = this.autoscrollConfig;
        String str = this.backgroundColor;
        WidgetBorderStyle widgetBorderStyle = this.borderStyle;
        WidgetTheme widgetTheme = this.widgetTheme;
        GridItemOrdering gridItemOrdering = this.itemOrdering;
        GridScrollDotIndicator gridScrollDotIndicator = this.scrollDotIndicator;
        String str2 = this.displayStyle;
        String str3 = this.backgroundAsset;
        AssetData assetData = this.foregroundAsset;
        GridPageIndicator gridPageIndicator = this.pageIndicator;
        BackgroundInfo backgroundInfo = this.backGroundInfo;
        GridGyroConfig gridGyroConfig = this.gridGyroConfig;
        StringBuilder sbU = w.u("GridLayout(rows=", ", columns=", i2, i3, ", horizontalScrollEnabled=");
        a.A(sbU, z, ", shouldSnap=", z2, ", itemSpacing=");
        com.google.android.gms.internal.ads.a.x(sbU, f2, ", lineSpacing=", f3, ", widgetPadding=");
        sbU.append(padding);
        sbU.append(", cornerRadius=");
        sbU.append(cornerRadius);
        sbU.append(", containerStyle=");
        sbU.append(containerStyle);
        sbU.append(", scrollBarInfo=");
        sbU.append(gridScrollBarInfo);
        sbU.append(", separatorsVisible=");
        sbU.append(z3);
        sbU.append(", separatorConfig=");
        sbU.append(separatorConfig);
        sbU.append(", autoscrollConfig=");
        sbU.append(autoscrollConfig);
        sbU.append(", backgroundColor=");
        sbU.append(str);
        sbU.append(", borderStyle=");
        sbU.append(widgetBorderStyle);
        sbU.append(", widgetTheme=");
        sbU.append(widgetTheme);
        sbU.append(", itemOrdering=");
        sbU.append(gridItemOrdering);
        sbU.append(", scrollDotIndicator=");
        sbU.append(gridScrollDotIndicator);
        sbU.append(", displayStyle=");
        androidx.compose.ui.unit.a.z(sbU, str2, ", backgroundAsset=", str3, ", foregroundAsset=");
        sbU.append(assetData);
        sbU.append(", pageIndicator=");
        sbU.append(gridPageIndicator);
        sbU.append(", backGroundInfo=");
        sbU.append(backgroundInfo);
        sbU.append(", gridGyroConfig=");
        sbU.append(gridGyroConfig);
        sbU.append(")");
        return sbU.toString();
    }

    public GridLayout(int i2, int i3, boolean z, boolean z2, float f2, float f3, @NotNull Padding padding, CornerRadius cornerRadius, @NotNull ContainerStyle containerStyle, GridScrollBarInfo gridScrollBarInfo, boolean z3, SeparatorConfig separatorConfig, AutoscrollConfig autoscrollConfig, String str, WidgetBorderStyle widgetBorderStyle, WidgetTheme widgetTheme, GridItemOrdering gridItemOrdering, GridScrollDotIndicator gridScrollDotIndicator, String str2, String str3, AssetData assetData, GridPageIndicator gridPageIndicator, BackgroundInfo backgroundInfo, GridGyroConfig gridGyroConfig) {
        padding.getClass();
        containerStyle.getClass();
        this.rows = i2;
        this.columns = i3;
        this.horizontalScrollEnabled = z;
        this.shouldSnap = z2;
        this.itemSpacing = f2;
        this.lineSpacing = f3;
        this.widgetPadding = padding;
        this.cornerRadius = cornerRadius;
        this.containerStyle = containerStyle;
        this.scrollBarInfo = gridScrollBarInfo;
        this.separatorsVisible = z3;
        this.separatorConfig = separatorConfig;
        this.autoscrollConfig = autoscrollConfig;
        this.backgroundColor = str;
        this.borderStyle = widgetBorderStyle;
        this.widgetTheme = widgetTheme;
        this.itemOrdering = gridItemOrdering;
        this.scrollDotIndicator = gridScrollDotIndicator;
        this.displayStyle = str2;
        this.backgroundAsset = str3;
        this.foregroundAsset = assetData;
        this.pageIndicator = gridPageIndicator;
        this.backGroundInfo = backgroundInfo;
        this.gridGyroConfig = gridGyroConfig;
    }
}
