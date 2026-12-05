package in.swiggy.android.tejas.commons.feature.listing.label.model;

import androidx.activity.a;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\bN\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b&\u0010'J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\tHÆ\u0003J\t\u0010S\u001a\u00020\u000bHÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0010HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0013HÆ\u0003J\t\u0010Z\u001a\u00020\u0013HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0005HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u001fHÆ\u0003J\t\u0010d\u001a\u00020\u001fHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010h\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0002\u0010KJ\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¾\u0002\u0010j\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010kJ\u0013\u0010l\u001a\u00020\u001f2\b\u0010m\u001a\u0004\u0018\u00010nHÖ\u0003J\t\u0010o\u001a\u00020\u0005HÖ\u0001J\t\u0010p\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010+R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010+R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010+R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b:\u00109R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010+R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010)R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010+R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010)R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0011\u0010\u001b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010+R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010)R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010 \u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bF\u0010ER\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010)R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010)R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010)R\u0015\u0010$\u001a\u0004\u0018\u00010\u001f¢\u0006\n\n\u0002\u0010L\u001a\u0004\bJ\u0010KR\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010)¨\u0006q"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/label/model/SearchLabel;", "Ljava/io/Serializable;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textColor", "", "textColorString", "fontSize", "fontName", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "alignment", "Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;", "lineSpacing", "borderColor", "borderColorString", "borderRadius", "", "borderWidth", "margin", "Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelSpacing;", "padding", "containerBackgroundColor", "containerBackgroundColorString", "backgroundColor", "backgroundColorString", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "maxLines", "preString", "postString", "showDivider", "", "highlightedTextUnderlined", "highlightedColor", "iconUrl", "iconSize", "showLeadingDivider", "leadingDividerColor", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;IILjava/lang/String;FILin/swiggy/android/tejas/commons/feature/listing/label/model/LabelSpacing;Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelSpacing;ILjava/lang/String;ILjava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;ILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextColor", "()I", "getTextColorString", "getFontSize", "getFontName", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getAlignment", "()Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;", "getLineSpacing", "getBorderColor", "getBorderColorString", "getBorderRadius", "()F", "getBorderWidth", "getMargin", "()Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelSpacing;", "getPadding", "getContainerBackgroundColor", "getContainerBackgroundColorString", "getBackgroundColor", "getBackgroundColorString", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getMaxLines", "getPreString", "getPostString", "getShowDivider", "()Z", "getHighlightedTextUnderlined", "getHighlightedColor", "getIconUrl", "getIconSize", "getShowLeadingDivider", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLeadingDividerColor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Ljava/lang/String;ILjava/lang/String;ILin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelAlignment;IILjava/lang/String;FILin/swiggy/android/tejas/commons/feature/listing/label/model/LabelSpacing;Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelSpacing;ILjava/lang/String;ILjava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;ILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/listing/label/model/SearchLabel;", "equals", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SearchLabel implements Serializable {

    @NotNull
    private final LabelAlignment alignment;
    private final int backgroundColor;
    private final String backgroundColorString;
    private final int borderColor;
    private final String borderColorString;
    private final float borderRadius;
    private final int borderWidth;
    private final int containerBackgroundColor;
    private final String containerBackgroundColorString;
    private final CTA cta;

    @NotNull
    private final LabelFont fontName;
    private final int fontSize;
    private final String highlightedColor;
    private final boolean highlightedTextUnderlined;
    private final String iconSize;
    private final String iconUrl;
    private final String leadingDividerColor;
    private final int lineSpacing;

    @NotNull
    private final LabelSpacing margin;
    private final int maxLines;

    @NotNull
    private final LabelSpacing padding;
    private final String postString;
    private final String preString;
    private final boolean showDivider;
    private final Boolean showLeadingDivider;

    @NotNull
    private final String text;
    private final int textColor;
    private final String textColorString;

    public /* synthetic */ SearchLabel(String str, int i2, String str2, int i3, LabelFont labelFont, LabelAlignment labelAlignment, int i4, int i5, String str3, float f2, int i6, LabelSpacing labelSpacing, LabelSpacing labelSpacing2, int i7, String str4, int i8, String str5, CTA cta, int i9, String str6, String str7, boolean z, boolean z2, String str8, String str9, String str10, Boolean bool, String str11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, i3, labelFont, labelAlignment, i4, i5, str3, f2, i6, labelSpacing, labelSpacing2, i7, str4, i8, str5, cta, i9, (i10 & 524288) != 0 ? null : str6, (i10 & 1048576) != 0 ? null : str7, (i10 & 2097152) != 0 ? false : z, (i10 & 4194304) != 0 ? false : z2, (i10 & 8388608) != 0 ? null : str8, (i10 & 16777216) != 0 ? null : str9, (i10 & 33554432) != 0 ? null : str10, (i10 & 67108864) != 0 ? null : bool, (i10 & 134217728) != 0 ? null : str11);
    }

    public static /* synthetic */ SearchLabel copy$default(SearchLabel searchLabel, String str, int i2, String str2, int i3, LabelFont labelFont, LabelAlignment labelAlignment, int i4, int i5, String str3, float f2, int i6, LabelSpacing labelSpacing, LabelSpacing labelSpacing2, int i7, String str4, int i8, String str5, CTA cta, int i9, String str6, String str7, boolean z, boolean z2, String str8, String str9, String str10, Boolean bool, String str11, int i10, Object obj) {
        String str12;
        Boolean bool2;
        String str13 = (i10 & 1) != 0 ? searchLabel.text : str;
        int i11 = (i10 & 2) != 0 ? searchLabel.textColor : i2;
        String str14 = (i10 & 4) != 0 ? searchLabel.textColorString : str2;
        int i12 = (i10 & 8) != 0 ? searchLabel.fontSize : i3;
        LabelFont labelFont2 = (i10 & 16) != 0 ? searchLabel.fontName : labelFont;
        LabelAlignment labelAlignment2 = (i10 & 32) != 0 ? searchLabel.alignment : labelAlignment;
        int i13 = (i10 & 64) != 0 ? searchLabel.lineSpacing : i4;
        int i14 = (i10 & 128) != 0 ? searchLabel.borderColor : i5;
        String str15 = (i10 & 256) != 0 ? searchLabel.borderColorString : str3;
        float f3 = (i10 & 512) != 0 ? searchLabel.borderRadius : f2;
        int i15 = (i10 & 1024) != 0 ? searchLabel.borderWidth : i6;
        LabelSpacing labelSpacing3 = (i10 & Barcode.FORMAT_PDF417) != 0 ? searchLabel.margin : labelSpacing;
        LabelSpacing labelSpacing4 = (i10 & 4096) != 0 ? searchLabel.padding : labelSpacing2;
        int i16 = (i10 & 8192) != 0 ? searchLabel.containerBackgroundColor : i7;
        String str16 = str13;
        String str17 = (i10 & 16384) != 0 ? searchLabel.containerBackgroundColorString : str4;
        int i17 = (i10 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? searchLabel.backgroundColor : i8;
        String str18 = (i10 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? searchLabel.backgroundColorString : str5;
        CTA cta2 = (i10 & 131072) != 0 ? searchLabel.cta : cta;
        int i18 = (i10 & 262144) != 0 ? searchLabel.maxLines : i9;
        String str19 = (i10 & 524288) != 0 ? searchLabel.preString : str6;
        String str20 = (i10 & 1048576) != 0 ? searchLabel.postString : str7;
        boolean z3 = (i10 & 2097152) != 0 ? searchLabel.showDivider : z;
        boolean z4 = (i10 & 4194304) != 0 ? searchLabel.highlightedTextUnderlined : z2;
        String str21 = (i10 & 8388608) != 0 ? searchLabel.highlightedColor : str8;
        String str22 = (i10 & 16777216) != 0 ? searchLabel.iconUrl : str9;
        String str23 = (i10 & 33554432) != 0 ? searchLabel.iconSize : str10;
        Boolean bool3 = (i10 & 67108864) != 0 ? searchLabel.showLeadingDivider : bool;
        if ((i10 & 134217728) != 0) {
            bool2 = bool3;
            str12 = searchLabel.leadingDividerColor;
        } else {
            str12 = str11;
            bool2 = bool3;
        }
        return searchLabel.copy(str16, i11, str14, i12, labelFont2, labelAlignment2, i13, i14, str15, f3, i15, labelSpacing3, labelSpacing4, i16, str17, i17, str18, cta2, i18, str19, str20, z3, z4, str21, str22, str23, bool2, str12);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getBorderRadius() {
        return this.borderRadius;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getBorderWidth() {
        return this.borderWidth;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final LabelSpacing getMargin() {
        return this.margin;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final LabelSpacing getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getContainerBackgroundColor() {
        return this.containerBackgroundColor;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getContainerBackgroundColorString() {
        return this.containerBackgroundColorString;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBackgroundColorString() {
        return this.backgroundColorString;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPreString() {
        return this.preString;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getPostString() {
        return this.postString;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getShowDivider() {
        return this.showDivider;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getHighlightedTextUnderlined() {
        return this.highlightedTextUnderlined;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getHighlightedColor() {
        return this.highlightedColor;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getIconSize() {
        return this.iconSize;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getShowLeadingDivider() {
        return this.showLeadingDivider;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getLeadingDividerColor() {
        return this.leadingDividerColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextColorString() {
        return this.textColorString;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LabelFont getFontName() {
        return this.fontName;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LabelAlignment getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getLineSpacing() {
        return this.lineSpacing;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBorderColorString() {
        return this.borderColorString;
    }

    @NotNull
    public final SearchLabel copy(@NotNull String text, int textColor, String textColorString, int fontSize, @NotNull LabelFont fontName, @NotNull LabelAlignment alignment, int lineSpacing, int borderColor, String borderColorString, float borderRadius, int borderWidth, @NotNull LabelSpacing margin, @NotNull LabelSpacing padding, int containerBackgroundColor, String containerBackgroundColorString, int backgroundColor, String backgroundColorString, CTA cta, int maxLines, String preString, String postString, boolean showDivider, boolean highlightedTextUnderlined, String highlightedColor, String iconUrl, String iconSize, Boolean showLeadingDivider, String leadingDividerColor) {
        text.getClass();
        fontName.getClass();
        alignment.getClass();
        margin.getClass();
        padding.getClass();
        return new SearchLabel(text, textColor, textColorString, fontSize, fontName, alignment, lineSpacing, borderColor, borderColorString, borderRadius, borderWidth, margin, padding, containerBackgroundColor, containerBackgroundColorString, backgroundColor, backgroundColorString, cta, maxLines, preString, postString, showDivider, highlightedTextUnderlined, highlightedColor, iconUrl, iconSize, showLeadingDivider, leadingDividerColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLabel)) {
            return false;
        }
        SearchLabel searchLabel = (SearchLabel) other;
        return Intrinsics.e(this.text, searchLabel.text) && this.textColor == searchLabel.textColor && Intrinsics.e(this.textColorString, searchLabel.textColorString) && this.fontSize == searchLabel.fontSize && this.fontName == searchLabel.fontName && this.alignment == searchLabel.alignment && this.lineSpacing == searchLabel.lineSpacing && this.borderColor == searchLabel.borderColor && Intrinsics.e(this.borderColorString, searchLabel.borderColorString) && Float.compare(this.borderRadius, searchLabel.borderRadius) == 0 && this.borderWidth == searchLabel.borderWidth && Intrinsics.e(this.margin, searchLabel.margin) && Intrinsics.e(this.padding, searchLabel.padding) && this.containerBackgroundColor == searchLabel.containerBackgroundColor && Intrinsics.e(this.containerBackgroundColorString, searchLabel.containerBackgroundColorString) && this.backgroundColor == searchLabel.backgroundColor && Intrinsics.e(this.backgroundColorString, searchLabel.backgroundColorString) && Intrinsics.e(this.cta, searchLabel.cta) && this.maxLines == searchLabel.maxLines && Intrinsics.e(this.preString, searchLabel.preString) && Intrinsics.e(this.postString, searchLabel.postString) && this.showDivider == searchLabel.showDivider && this.highlightedTextUnderlined == searchLabel.highlightedTextUnderlined && Intrinsics.e(this.highlightedColor, searchLabel.highlightedColor) && Intrinsics.e(this.iconUrl, searchLabel.iconUrl) && Intrinsics.e(this.iconSize, searchLabel.iconSize) && Intrinsics.e(this.showLeadingDivider, searchLabel.showLeadingDivider) && Intrinsics.e(this.leadingDividerColor, searchLabel.leadingDividerColor);
    }

    @NotNull
    public final LabelAlignment getAlignment() {
        return this.alignment;
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBackgroundColorString() {
        return this.backgroundColorString;
    }

    public final int getBorderColor() {
        return this.borderColor;
    }

    public final String getBorderColorString() {
        return this.borderColorString;
    }

    public final float getBorderRadius() {
        return this.borderRadius;
    }

    public final int getBorderWidth() {
        return this.borderWidth;
    }

    public final int getContainerBackgroundColor() {
        return this.containerBackgroundColor;
    }

    public final String getContainerBackgroundColorString() {
        return this.containerBackgroundColorString;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final LabelFont getFontName() {
        return this.fontName;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final String getHighlightedColor() {
        return this.highlightedColor;
    }

    public final boolean getHighlightedTextUnderlined() {
        return this.highlightedTextUnderlined;
    }

    public final String getIconSize() {
        return this.iconSize;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getLeadingDividerColor() {
        return this.leadingDividerColor;
    }

    public final int getLineSpacing() {
        return this.lineSpacing;
    }

    @NotNull
    public final LabelSpacing getMargin() {
        return this.margin;
    }

    public final int getMaxLines() {
        return this.maxLines;
    }

    @NotNull
    public final LabelSpacing getPadding() {
        return this.padding;
    }

    public final String getPostString() {
        return this.postString;
    }

    public final String getPreString() {
        return this.preString;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public final Boolean getShowLeadingDivider() {
        return this.showLeadingDivider;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final String getTextColorString() {
        return this.textColorString;
    }

    public int hashCode() {
        int iB = l.b(this.textColor, this.text.hashCode() * 31, 31);
        String str = this.textColorString;
        int iB2 = l.b(this.borderColor, l.b(this.lineSpacing, (this.alignment.hashCode() + ((this.fontName.hashCode() + l.b(this.fontSize, (iB + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31)) * 31, 31), 31);
        String str2 = this.borderColorString;
        int iB3 = l.b(this.containerBackgroundColor, (this.padding.hashCode() + ((this.margin.hashCode() + l.b(this.borderWidth, a1.c(this.borderRadius, (iB2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31)) * 31)) * 31, 31);
        String str3 = this.containerBackgroundColorString;
        int iB4 = l.b(this.backgroundColor, (iB3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.backgroundColorString;
        int iHashCode = (iB4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CTA cta = this.cta;
        int iB5 = l.b(this.maxLines, (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31, 31);
        String str5 = this.preString;
        int iHashCode2 = (iB5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.postString;
        int iC = w.c(w.c((iHashCode2 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.showDivider), 31, this.highlightedTextUnderlined);
        String str7 = this.highlightedColor;
        int iHashCode3 = (iC + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.iconUrl;
        int iHashCode4 = (iHashCode3 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.iconSize;
        int iHashCode5 = (iHashCode4 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.showLeadingDivider;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str10 = this.leadingDividerColor;
        return iHashCode6 + (str10 != null ? str10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        int i2 = this.textColor;
        String str2 = this.textColorString;
        int i3 = this.fontSize;
        LabelFont labelFont = this.fontName;
        LabelAlignment labelAlignment = this.alignment;
        int i4 = this.lineSpacing;
        int i5 = this.borderColor;
        String str3 = this.borderColorString;
        float f2 = this.borderRadius;
        int i6 = this.borderWidth;
        LabelSpacing labelSpacing = this.margin;
        LabelSpacing labelSpacing2 = this.padding;
        int i7 = this.containerBackgroundColor;
        String str4 = this.containerBackgroundColorString;
        int i8 = this.backgroundColor;
        String str5 = this.backgroundColorString;
        CTA cta = this.cta;
        int i9 = this.maxLines;
        String str6 = this.preString;
        String str7 = this.postString;
        boolean z = this.showDivider;
        boolean z2 = this.highlightedTextUnderlined;
        String str8 = this.highlightedColor;
        String str9 = this.iconUrl;
        String str10 = this.iconSize;
        Boolean bool = this.showLeadingDivider;
        String str11 = this.leadingDividerColor;
        StringBuilder sbR = a.r(i2, "SearchLabel(text=", str, ", textColor=", ", textColorString=");
        androidx.compose.ui.unit.a.y(sbR, str2, ", fontSize=", i3, ", fontName=");
        sbR.append(labelFont);
        sbR.append(", alignment=");
        sbR.append(labelAlignment);
        sbR.append(", lineSpacing=");
        l.B(i4, i5, ", borderColor=", ", borderColorString=", sbR);
        sbR.append(str3);
        sbR.append(", borderRadius=");
        sbR.append(f2);
        sbR.append(", borderWidth=");
        sbR.append(i6);
        sbR.append(", margin=");
        sbR.append(labelSpacing);
        sbR.append(", padding=");
        sbR.append(labelSpacing2);
        sbR.append(", containerBackgroundColor=");
        sbR.append(i7);
        sbR.append(", containerBackgroundColorString=");
        androidx.compose.ui.unit.a.y(sbR, str4, ", backgroundColor=", i8, ", backgroundColorString=");
        sbR.append(str5);
        sbR.append(", cta=");
        sbR.append(cta);
        sbR.append(", maxLines=");
        androidx.compose.ui.unit.a.x(sbR, i9, ", preString=", str6, ", postString=");
        androidx.compose.ui.unit.a.A(sbR, str7, ", showDivider=", z, ", highlightedTextUnderlined=");
        androidx.compose.ui.unit.a.B(sbR, z2, ", highlightedColor=", str8, ", iconUrl=");
        androidx.compose.ui.unit.a.z(sbR, str9, ", iconSize=", str10, ", showLeadingDivider=");
        sbR.append(bool);
        sbR.append(", leadingDividerColor=");
        sbR.append(str11);
        sbR.append(")");
        return sbR.toString();
    }

    public SearchLabel(@NotNull String str, int i2, String str2, int i3, @NotNull LabelFont labelFont, @NotNull LabelAlignment labelAlignment, int i4, int i5, String str3, float f2, int i6, @NotNull LabelSpacing labelSpacing, @NotNull LabelSpacing labelSpacing2, int i7, String str4, int i8, String str5, CTA cta, int i9, String str6, String str7, boolean z, boolean z2, String str8, String str9, String str10, Boolean bool, String str11) {
        str.getClass();
        labelFont.getClass();
        labelAlignment.getClass();
        labelSpacing.getClass();
        labelSpacing2.getClass();
        this.text = str;
        this.textColor = i2;
        this.textColorString = str2;
        this.fontSize = i3;
        this.fontName = labelFont;
        this.alignment = labelAlignment;
        this.lineSpacing = i4;
        this.borderColor = i5;
        this.borderColorString = str3;
        this.borderRadius = f2;
        this.borderWidth = i6;
        this.margin = labelSpacing;
        this.padding = labelSpacing2;
        this.containerBackgroundColor = i7;
        this.containerBackgroundColorString = str4;
        this.backgroundColor = i8;
        this.backgroundColorString = str5;
        this.cta = cta;
        this.maxLines = i9;
        this.preString = str6;
        this.postString = str7;
        this.showDivider = z;
        this.highlightedTextUnderlined = z2;
        this.highlightedColor = str8;
        this.iconUrl = str9;
        this.iconSize = str10;
        this.showLeadingDivider = bool;
        this.leadingDividerColor = str11;
    }
}
