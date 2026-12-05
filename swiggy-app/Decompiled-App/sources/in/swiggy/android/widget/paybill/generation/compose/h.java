package in.swiggy.android.widget.paybill.generation.compose;

import in.swiggy.android.apputils.g0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.BorderStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingButton;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingButtonMeta;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingButtonStyle;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingProgressButtonData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingProgressStrokeConfig;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetStateConfig;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetStateDescription;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.i2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends in.swiggy.android.widget.compose.kit.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f76098a;

    /* JADX WARN: Code duplicated, block: B:105:0x0154  */
    /* JADX WARN: Code duplicated, block: B:125:0x0192  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:208:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0 A[PHI: r3
  0x00a0: PHI (r3v78 java.lang.String) = (r3v14 java.lang.String), (r3v17 java.lang.String), (r3v80 java.lang.String) binds: [B:49:0x00b6, B:55:0x00c6, B:39:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x010a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0110  */
    /* JADX WARN: Code duplicated, block: B:78:0x0115  */
    /* JADX WARN: Code duplicated, block: B:89:0x012f  */
    /* JADX WARN: Multi-variable type inference failed */
    public h(GenerateBillWidgetEntity generateBillWidgetEntity, boolean z, boolean z2) throws Throwable {
        BillGenerationUiState billGenerationUiState;
        j jVar;
        String title;
        String str;
        GenerateBillFloatingProgressButtonData floatingProgressButton;
        CTA cta;
        GenerateBillFloatingProgressButtonData floatingProgressButton2;
        TextInfoV2 text;
        Throwable th;
        k kVar;
        Float fValueOf;
        Padding padding;
        Padding padding2;
        Padding padding3;
        Padding padding4;
        FavouriteItemStyle dimension;
        Dimension height;
        GenerateBillFloatingProgressButtonData floatingProgressButton3;
        CTA cta2;
        String str2;
        String text2;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        BillGenerationFloatingProgressButtonMode billGenerationFloatingProgressButtonMode;
        int iIntValue;
        String str3;
        GenerateBillFloatingButtonStyle style;
        BillGenerationSecondaryButtonStyle billGenerationSecondaryButtonStyle;
        Integer numValueOf;
        String str4;
        BackgroundDetailsV2 background;
        Float fValueOf2;
        FavouriteItemStyle dimension2;
        Dimension width;
        BorderStyleV2 borderStyle;
        BorderStyleV2 borderStyle2;
        BackgroundDetailsV2 background2;
        CornerRadius cornerRadius;
        FavouriteItemStyle dimension3;
        Dimension height2;
        GenerateBillFloatingButton button;
        GenerateBillFloatingButtonMeta meta;
        GenerateBillFloatingButtonMeta meta2;
        GenerateBillFloatingButton button2;
        GenerateBillFloatingButtonMeta meta3;
        Integer cornerRadius2;
        String text3;
        TextInfoV2 text4;
        String color;
        CTA navigation;
        GenerateBillWidgetStateDescription description;
        TextInfoV2 title2;
        generateBillWidgetEntity.getClass();
        GenerateBillWidgetData data = generateBillWidgetEntity.getData();
        GenerateBillWidgetStateConfig generateBillWidgetStateConfig = data.getStates().get(data.getCurrentState());
        ContainerStyleV2 containerStyle = data.getContainerStyle();
        String widgetId = data.getWidgetId();
        String widgetId2 = StringsKt.T(widgetId) ? generateBillWidgetEntity.getWidgetId() : widgetId;
        switch (i.f76099a[data.getCurrentState().ordinal()]) {
            case 1:
                billGenerationUiState = BillGenerationUiState.Default;
                break;
            case 2:
                billGenerationUiState = BillGenerationUiState.Generate;
                break;
            case 3:
                billGenerationUiState = BillGenerationUiState.Pending;
                break;
            case 4:
                billGenerationUiState = BillGenerationUiState.TakingLonger;
                break;
            case 5:
                billGenerationUiState = BillGenerationUiState.Retry;
                break;
            case 6:
                billGenerationUiState = BillGenerationUiState.Received;
                break;
            case 7:
                billGenerationUiState = BillGenerationUiState.Default;
                break;
            default:
                androidx.work.impl.model.p.j();
                throw null;
        }
        BillGenerationUiState billGenerationUiState2 = billGenerationUiState;
        DoTextInfoV2 doTextInfoV2C = (generateBillWidgetStateConfig == null || (title2 = generateBillWidgetStateConfig.getTitle()) == null) ? null : g0.c(title2);
        BackgroundDetailsV2 background3 = data.getBackground();
        String image = background3 != null ? background3.getImage() : null;
        if (generateBillWidgetStateConfig == null || (description = generateBillWidgetStateConfig.getDescription()) == null) {
            jVar = null;
        } else {
            String leadingIcon = description.getLeadingIcon();
            TextInfoV2 text5 = description.getText();
            jVar = new j(leadingIcon, text5 != null ? g0.c(text5) : null);
        }
        if (generateBillWidgetStateConfig == null || (navigation = generateBillWidgetStateConfig.getNavigation()) == null || (title = navigation.getText()) == null) {
            title = (generateBillWidgetStateConfig == null || (floatingProgressButton2 = generateBillWidgetStateConfig.getFloatingProgressButton()) == null || (text = floatingProgressButton2.getText()) == null) ? null : text.getTitle();
            if (title != null) {
                str = title;
            } else if (generateBillWidgetStateConfig == null || (floatingProgressButton = generateBillWidgetStateConfig.getFloatingProgressButton()) == null || (cta = floatingProgressButton.getCta()) == null) {
                str = null;
            } else {
                title = cta.getText();
                str = title;
            }
        } else {
            str = title;
        }
        if (generateBillWidgetStateConfig == null || (floatingProgressButton3 = generateBillWidgetStateConfig.getFloatingProgressButton()) == null) {
            th = null;
            kVar = null;
        } else {
            boolean hideCancelButton = data.getHideCancelButton();
            TextInfoV2 text6 = floatingProgressButton3.getText();
            DoTextInfoV2 doTextInfoV2C2 = text6 != null ? g0.c(text6) : null;
            float time = floatingProgressButton3.getTime();
            int minProgress = floatingProgressButton3.getMinProgress();
            int maxProgress = floatingProgressButton3.getMaxProgress();
            TextInfoV2 text7 = floatingProgressButton3.getText();
            if (text7 == null || (text2 = text7.getTitle()) == null) {
                cta2 = floatingProgressButton3.getCta();
                if (cta2 != null) {
                    text2 = cta2.getText();
                    str2 = text2;
                } else {
                    str2 = null;
                }
            } else {
                text2 = StringsKt.T(text2) ? null : text2;
                if (text2 == null) {
                    cta2 = floatingProgressButton3.getCta();
                    if (cta2 != null) {
                        text2 = cta2.getText();
                        str2 = text2;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = text2;
                }
            }
            TextInfoV2 text8 = floatingProgressButton3.getText();
            if (text8 != null && text8.getFont() != null) {
                textStyleV2 = doTextInfoV2C2 != null ? doTextInfoV2C2.f79602c : null;
                textStyleV2 = textStyleV2 == null ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : textStyleV2;
            }
            TextStyleV2 textStyleV3 = textStyleV2;
            TextInfoV2 text9 = floatingProgressButton3.getText();
            if (text9 != null && (color = text9.getColor()) != null) {
                if ((StringsKt.T(color) ? null : color) != null) {
                    textColor = doTextInfoV2C2 != null ? doTextInfoV2C2.b : null;
                    textColor = textColor == null ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : textColor;
                }
            }
            TextColor textColor2 = textColor;
            int i2 = i.b[floatingProgressButton3.getMode().ordinal()];
            if (i2 == 1) {
                billGenerationFloatingProgressButtonMode = BillGenerationFloatingProgressButtonMode.Outside;
            } else {
                if (i2 != 2 && i2 != 3) {
                    androidx.work.impl.model.p.j();
                    throw null;
                }
                billGenerationFloatingProgressButtonMode = BillGenerationFloatingProgressButtonMode.Inside;
            }
            BillGenerationFloatingProgressButtonMode billGenerationFloatingProgressButtonMode2 = billGenerationFloatingProgressButtonMode;
            Integer diameter = floatingProgressButton3.getDiameter();
            if (diameter == null) {
                iIntValue = 48;
            } else {
                diameter = diameter.intValue() <= 0 ? null : diameter;
                if (diameter != null) {
                    iIntValue = diameter.intValue();
                } else {
                    iIntValue = 48;
                }
            }
            int i3 = iIntValue;
            String centerIcon = floatingProgressButton3.getCenterIcon();
            GenerateBillFloatingProgressStrokeConfig strokeConfig = floatingProgressButton3.getStrokeConfig();
            String strokeDefaultColor = strokeConfig != null ? strokeConfig.getStrokeDefaultColor() : null;
            GenerateBillFloatingProgressStrokeConfig strokeConfig2 = floatingProgressButton3.getStrokeConfig();
            String strokeProgressColor = strokeConfig2 != null ? strokeConfig2.getStrokeProgressColor() : null;
            GenerateBillFloatingProgressStrokeConfig strokeConfig3 = floatingProgressButton3.getStrokeConfig();
            int strokeWidth = strokeConfig3 != null ? strokeConfig3.getStrokeWidth() : 4;
            if (hideCancelButton) {
                str3 = null;
            } else {
                GenerateBillFloatingButton button3 = floatingProgressButton3.getButton();
                if (button3 == null || (text4 = button3.getText()) == null || (text3 = text4.getTitle()) == null) {
                    CTA cta3 = floatingProgressButton3.getCta();
                    if (cta3 != null) {
                        text3 = cta3.getText();
                    } else {
                        str3 = null;
                    }
                }
                str3 = text3;
            }
            GenerateBillFloatingButton button4 = floatingProgressButton3.getButton();
            int iIntValue2 = (button4 == null || (cornerRadius2 = button4.getCornerRadius()) == null) ? 24 : cornerRadius2.intValue();
            String icon = (hideCancelButton || (button2 = floatingProgressButton3.getButton()) == null || (meta3 = button2.getMeta()) == null) ? null : meta3.getIcon();
            GenerateBillFloatingButton button5 = floatingProgressButton3.getButton();
            if (button5 == null || (meta2 = button5.getMeta()) == null) {
                th = null;
                style = null;
            } else {
                style = meta2.getStyle();
                th = null;
            }
            int i4 = style == null ? -1 : i.f76100c[style.ordinal()];
            if (i4 == -1) {
                billGenerationSecondaryButtonStyle = BillGenerationSecondaryButtonStyle.Text;
            } else if (i4 != 1) {
                if (i4 != 2 && i4 != 3) {
                    androidx.work.impl.model.p.j();
                    throw th;
                }
                billGenerationSecondaryButtonStyle = BillGenerationSecondaryButtonStyle.Text;
            } else {
                billGenerationSecondaryButtonStyle = BillGenerationSecondaryButtonStyle.Icon;
            }
            BillGenerationSecondaryButtonStyle billGenerationSecondaryButtonStyle2 = billGenerationSecondaryButtonStyle;
            Float dismissDelay = (hideCancelButton || (button = floatingProgressButton3.getButton()) == null || (meta = button.getMeta()) == null) ? th : meta.getDismissDelay();
            ContainerStyleV2 containerStyle2 = floatingProgressButton3.getContainerStyle();
            if (containerStyle2 == null || (dimension3 = containerStyle2.getDimension()) == null || (height2 = dimension3.getHeight()) == null) {
                numValueOf = th;
            } else {
                in.swiggy.android.widget.griddishfirst.view.di.a aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(height2);
                e2 e2Var = aVarN0 instanceof e2 ? (e2) aVarN0 : th;
                Float fValueOf3 = e2Var != 0 ? Float.valueOf(e2Var.b) : th;
                if (fValueOf3 != 0) {
                    numValueOf = Integer.valueOf((int) fValueOf3.floatValue());
                } else {
                    numValueOf = th;
                }
            }
            ContainerStyleV2 containerStyle3 = floatingProgressButton3.getContainerStyle();
            Integer numValueOf2 = (containerStyle3 == null || (cornerRadius = containerStyle3.getCornerRadius()) == null) ? th : Integer.valueOf((int) cornerRadius.getTopLeft());
            ContainerStyleV2 containerStyle4 = floatingProgressButton3.getContainerStyle();
            if (containerStyle4 == null || (background2 = containerStyle4.getBackground()) == null || (backgroundColor = background2.getColor()) == null) {
                ContainerStyleV2 containerStyle5 = floatingProgressButton3.getContainerStyle();
                if (containerStyle5 == null || (background = containerStyle5.getBackground()) == null) {
                    str4 = th;
                } else {
                    String backgroundColor = background.getBackgroundColor();
                    str4 = backgroundColor;
                }
            } else {
                str4 = backgroundColor;
            }
            ContainerStyleV2 containerStyle6 = floatingProgressButton3.getContainerStyle();
            String color2 = (containerStyle6 == null || (borderStyle2 = containerStyle6.getBorderStyle()) == null) ? th : borderStyle2.getColor();
            ContainerStyleV2 containerStyle7 = floatingProgressButton3.getContainerStyle();
            Float fValueOf4 = (containerStyle7 == null || (borderStyle = containerStyle7.getBorderStyle()) == null) ? th : Float.valueOf(borderStyle.getHeight());
            ContainerStyleV2 containerStyle8 = floatingProgressButton3.getContainerStyle();
            if (containerStyle8 == null || (dimension2 = containerStyle8.getDimension()) == null || (width = dimension2.getWidth()) == null) {
                fValueOf2 = th;
            } else {
                in.swiggy.android.widget.griddishfirst.view.di.a aVarN1 = in.swiggy.android.orderdetails.utils.b.n0(width);
                k2 k2Var = aVarN1 instanceof k2 ? (k2) aVarN1 : th;
                fValueOf2 = k2Var != 0 ? Float.valueOf(k2Var.b) : th;
            }
            kVar = new k(time, minProgress, maxProgress, str2, textStyleV3, textColor2, billGenerationFloatingProgressButtonMode2, i3, centerIcon, z, z2, strokeDefaultColor, strokeProgressColor, strokeWidth, str3, iIntValue2, icon, billGenerationSecondaryButtonStyle2, dismissDelay, numValueOf, numValueOf2, str4, color2, fValueOf4, fValueOf2);
        }
        if (containerStyle == null || (dimension = containerStyle.getDimension()) == null || (height = dimension.getHeight()) == null) {
            fValueOf = th;
        } else {
            in.swiggy.android.widget.griddishfirst.view.di.a aVarN2 = in.swiggy.android.orderdetails.utils.b.n0(height);
            i2 i2Var = aVarN2 instanceof i2 ? (i2) aVarN2 : th;
            fValueOf = i2Var != 0 ? Float.valueOf(i2Var.b) : th;
        }
        int bottom = 16;
        int left = (containerStyle == null || (padding4 = containerStyle.getPadding()) == null) ? 16 : (int) padding4.getLeft();
        int right = (containerStyle == null || (padding3 = containerStyle.getPadding()) == null) ? 16 : (int) padding3.getRight();
        int top = (containerStyle == null || (padding2 = containerStyle.getPadding()) == null) ? 16 : (int) padding2.getTop();
        if (containerStyle != null && (padding = containerStyle.getPadding()) != null) {
            bottom = (int) padding.getBottom();
        }
        this.f76098a = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new p(widgetId2, billGenerationUiState2, doTextInfoV2C, image, z, z2, jVar, str, kVar, fValueOf, left, right, top, bottom)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f76098a;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
    }
}
