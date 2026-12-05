package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.SuperPlanValidityWidget;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SuperPlanValidityWidget superPlanValidityWidget = (SuperPlanValidityWidget) obj;
        superPlanValidityWidget.getClass();
        if (superPlanValidityWidget.equals(new SuperPlanValidityWidget(null, null, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.restaurant.model.m(new in.swiggy.android.tejas.feature.restaurant.model.n(superPlanValidityWidget.getSuper_status(), superPlanValidityWidget.getValidity_message(), superPlanValidityWidget.getBackground_color(), superPlanValidityWidget.getText_color(), superPlanValidityWidget.getAlignment(), superPlanValidityWidget.getSuper_status_text_color(), superPlanValidityWidget.getSuper_status_background_color()));
    }
}
