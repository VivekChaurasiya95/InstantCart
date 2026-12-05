package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget;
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
public final class s implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public s(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    public static VegModeSelectType a(PrimaryFacetWidget.VegModeFacet.VegModeType vegModeType) {
        if (Intrinsics.e(vegModeType, PrimaryFacetWidget.VegModeFacet.VegModeType.VEG_MODE_TYPE_VEG_ITEM.INSTANCE)) {
            return VegModeSelectType.VEG_MODE_TYPE_VEG_ITEM;
        }
        if (Intrinsics.e(vegModeType, PrimaryFacetWidget.VegModeFacet.VegModeType.VEG_MODE_TYPE_PURE_VEG.INSTANCE)) {
            return VegModeSelectType.VEG_MODE_TYPE_PURE_VEG;
        }
        return Intrinsics.e(vegModeType, PrimaryFacetWidget.VegModeFacet.VegModeType.VEG_MODE_TYPE_NONE.INSTANCE) ? VegModeSelectType.VEG_MODE_TYPE_NONE : VegModeSelectType.VEG_MODE_TYPE_NONE;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Cta cta;
        List<PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions> checkbox_options;
        PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions checkboxOptions;
        List<PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions> checkbox_options2;
        PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions checkboxOptions2;
        List<PrimaryFacetWidget.VegModeFacet.PopupInfo.Options> options;
        PrimaryFacetWidget.VegModeFacet vegModeFacet = (PrimaryFacetWidget.VegModeFacet) obj;
        vegModeFacet.getClass();
        String field_ = null;
        if (vegModeFacet.getId().length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        PrimaryFacetWidget.VegModeFacet.PopupInfo popup_info = vegModeFacet.getPopup_info();
        if (popup_info != null && (options = popup_info.getOptions()) != null) {
            for (PrimaryFacetWidget.VegModeFacet.PopupInfo.Options options2 : options) {
                arrayList.add(new Options(options2.getText(), options2.getAction_deeplink(), "", ""));
            }
        }
        String id = vegModeFacet.getId();
        String title = vegModeFacet.getTitle();
        VegModeSelectType vegModeSelectTypeA = a(vegModeFacet.getVeg_mode_type());
        String toggle_off_deeplink = vegModeFacet.getToggle_off_deeplink();
        PrimaryFacetWidget.VegModeFacet.PopupInfo popup_info2 = vegModeFacet.getPopup_info();
        String title2 = popup_info2 != null ? popup_info2.getTitle() : null;
        if (title2 == null) {
            title2 = "";
        }
        PrimaryFacetWidget.VegModeFacet.PopupInfo popup_info3 = vegModeFacet.getPopup_info();
        String image = popup_info3 != null ? popup_info3.getImage() : null;
        String str = image == null ? "" : image;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        PrimaryFacetWidget.VegModeFacet.PopupInfo popup_info4 = vegModeFacet.getPopup_info();
        if (popup_info4 == null || (cta = popup_info4.getCta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        PrimaryFacetWidget.VegModeFacet.PopupInfo popup_info5 = vegModeFacet.getPopup_info();
        String text = (popup_info5 == null || (checkbox_options2 = popup_info5.getCheckbox_options()) == null || (checkboxOptions2 = (PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions) CollectionsKt.W(0, checkbox_options2)) == null) ? null : checkboxOptions2.getText();
        PrimaryFacetWidget.VegModeFacet.PopupInfo popup_info6 = vegModeFacet.getPopup_info();
        if (popup_info6 != null && (checkbox_options = popup_info6.getCheckbox_options()) != null && (checkboxOptions = (PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions) CollectionsKt.W(0, checkbox_options)) != null) {
            field_ = checkboxOptions.getField_();
        }
        return new in.swiggy.android.tejas.feature.home.model.primaryfilter.h(id, title, vegModeSelectTypeA, new VegModePopupInfo(title2, "", str, cta2, arrayList, new VegModeUserPrefOption(text, field_, 4), a(vegModeFacet.getVeg_mode_type())), toggle_off_deeplink);
    }
}
