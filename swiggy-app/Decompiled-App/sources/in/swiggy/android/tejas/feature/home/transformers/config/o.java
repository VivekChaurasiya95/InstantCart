package in.swiggy.android.tejas.feature.home.transformers.config;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.VegModeWidget;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.Options;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModePopupInfo;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModeUserPrefOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public o(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    public static VegModeSelectType a(VegModeWidget.VegModeType vegModeType) {
        if (Intrinsics.e(vegModeType, VegModeWidget.VegModeType.VEG_MODE_TYPE_VEG_ITEM.INSTANCE)) {
            return VegModeSelectType.VEG_MODE_TYPE_VEG_ITEM;
        }
        if (Intrinsics.e(vegModeType, VegModeWidget.VegModeType.VEG_MODE_TYPE_PURE_VEG.INSTANCE)) {
            return VegModeSelectType.VEG_MODE_TYPE_PURE_VEG;
        }
        return Intrinsics.e(vegModeType, VegModeWidget.VegModeType.VEG_MODE_TYPE_NONE.INSTANCE) ? VegModeSelectType.VEG_MODE_TYPE_NONE : VegModeSelectType.VEG_MODE_TYPE_NONE;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Cta cta;
        List<VegModeWidget.PopupInfo.CheckboxOptions> checkbox_options;
        VegModeWidget.PopupInfo.CheckboxOptions checkboxOptions;
        List<VegModeWidget.PopupInfo.CheckboxOptions> checkbox_options2;
        VegModeWidget.PopupInfo.CheckboxOptions checkboxOptions2;
        List<VegModeWidget.PopupInfo.Options> options;
        VegModeWidget vegModeWidget = (VegModeWidget) obj;
        vegModeWidget.getClass();
        String widget_id = vegModeWidget.getWidget_id();
        String field_ = null;
        if (widget_id == null || widget_id.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        VegModeWidget.PopupInfo popup_info = vegModeWidget.getPopup_info();
        if (popup_info != null && (options = popup_info.getOptions()) != null) {
            for (VegModeWidget.PopupInfo.Options options2 : options) {
                arrayList.add(new Options(options2.getText(), options2.getAction_deeplink(), options2.getTransition_asset_id(), options2.getDark_theme_transition_asset_id()));
            }
        }
        String widget_id2 = vegModeWidget.getWidget_id();
        String title = vegModeWidget.getTitle();
        VegModeSelectType vegModeSelectTypeA = a(vegModeWidget.getVeg_mode_type());
        String toggle_off_deeplink = vegModeWidget.getToggle_off_deeplink();
        VegModeWidget.PopupInfo popup_info2 = vegModeWidget.getPopup_info();
        String title2 = popup_info2 != null ? popup_info2.getTitle() : null;
        if (title2 == null) {
            title2 = "";
        }
        VegModeWidget.PopupInfo popup_info3 = vegModeWidget.getPopup_info();
        String subtitle = popup_info3 != null ? popup_info3.getSubtitle() : null;
        if (subtitle == null) {
            subtitle = "";
        }
        VegModeWidget.PopupInfo popup_info4 = vegModeWidget.getPopup_info();
        String image = popup_info4 != null ? popup_info4.getImage() : null;
        String str = image != null ? image : "";
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        VegModeWidget.PopupInfo popup_info5 = vegModeWidget.getPopup_info();
        if (popup_info5 == null || (cta = popup_info5.getCta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        VegModeWidget.PopupInfo popup_info6 = vegModeWidget.getPopup_info();
        String text = (popup_info6 == null || (checkbox_options2 = popup_info6.getCheckbox_options()) == null || (checkboxOptions2 = (VegModeWidget.PopupInfo.CheckboxOptions) CollectionsKt.W(0, checkbox_options2)) == null) ? null : checkboxOptions2.getText();
        VegModeWidget.PopupInfo popup_info7 = vegModeWidget.getPopup_info();
        if (popup_info7 != null && (checkbox_options = popup_info7.getCheckbox_options()) != null && (checkboxOptions = (VegModeWidget.PopupInfo.CheckboxOptions) CollectionsKt.W(0, checkbox_options)) != null) {
            field_ = checkboxOptions.getField_();
        }
        return new in.swiggy.android.tejas.feature.home.model.primaryfilter.h(widget_id2, title, vegModeSelectTypeA, new VegModePopupInfo(title2, subtitle, str, cta2, arrayList, new VegModeUserPrefOption(text, field_, 4), a(vegModeWidget.getVeg_mode_type())), toggle_off_deeplink);
    }
}
