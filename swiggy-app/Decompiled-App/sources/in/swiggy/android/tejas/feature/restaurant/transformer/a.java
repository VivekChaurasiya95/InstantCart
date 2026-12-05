package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.BenefitTrackerWidget;
import com.swiggy.gandalf.widgets.v2.CategoryBenefitTracker;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c superCategoryBenefitTrackerTransformer;

    public a(h hVar) {
        this.superCategoryBenefitTrackerTransformer = hVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        BenefitTrackerWidget benefitTrackerWidget = (BenefitTrackerWidget) obj;
        benefitTrackerWidget.getClass();
        if (benefitTrackerWidget.equals(new BenefitTrackerWidget(null, null, null, null, null, 31, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = benefitTrackerWidget.getCategory_benefit_tracker().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.restaurant.model.l lVar = (in.swiggy.android.tejas.feature.restaurant.model.l) this.superCategoryBenefitTrackerTransformer.transform((CategoryBenefitTracker) it.next());
            if (lVar != null) {
                arrayList.add(lVar);
            }
        }
        return new in.swiggy.android.tejas.feature.restaurant.model.j(new in.swiggy.android.tejas.feature.restaurant.model.k(benefitTrackerWidget.getBg_color(), benefitTrackerWidget.getNotes_bg_color(), arrayList, benefitTrackerWidget.getNotes()));
    }
}
