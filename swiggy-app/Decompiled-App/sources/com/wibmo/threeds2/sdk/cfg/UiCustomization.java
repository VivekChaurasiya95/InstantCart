package com.wibmo.threeds2.sdk.cfg;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class UiCustomization implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LabelCustomization f27208a;
    public ButtonCustomization b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BottomSheetButtonCustomization f27209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BottomSheetLabelCustomization f27210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ToolbarCustomization f27211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextBoxCustomization f27212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FontFamilyCustomization f27213g;

    public enum ButtonTextTransformType {
        DEFAULT,
        LOWER_CASE,
        UPPER_CASE
    }

    public enum ButtonType {
        VERIFY,
        CONTINUE,
        NEXT,
        CANCEL,
        RESEND
    }

    public enum FontType {
        ROBOTO_REGULAR,
        ROBOTO_MEDIUM
    }

    public enum UICustomizationType {
        DEFAULT,
        DARK,
        MONOCHROME
    }
}
