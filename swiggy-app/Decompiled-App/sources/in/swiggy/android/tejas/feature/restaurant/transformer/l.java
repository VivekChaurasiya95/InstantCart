package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.SavingsBreakup;
import com.swiggy.gandalf.widgets.v2.SavingsBreakupItem;
import com.swiggy.gandalf.widgets.v2.SuperSavingsWidget;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c superSavingBreakUpTransformer;

    public l(in.swiggy.android.tejas.commons.transformers.c cVar, m mVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
        this.superSavingBreakUpTransformer = mVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List<SavingsBreakupItem> savings_list;
        SuperSavingsWidget superSavingsWidget = (SuperSavingsWidget) obj;
        superSavingsWidget.getClass();
        if (superSavingsWidget.equals(new SuperSavingsWidget(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        SavingsBreakup savings_breakup = superSavingsWidget.getSavings_breakup();
        if (savings_breakup != null && (savings_list = savings_breakup.getSavings_list()) != null) {
            Iterator<T> it = savings_list.iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.feature.restaurant.model.r rVar = (in.swiggy.android.tejas.feature.restaurant.model.r) this.superSavingBreakUpTransformer.transform((SavingsBreakupItem) it.next());
                if (rVar != null) {
                    arrayList.add(rVar);
                }
            }
        }
        SavingsBreakup savings_breakup2 = superSavingsWidget.getSavings_breakup();
        in.swiggy.android.tejas.feature.restaurant.model.s sVar = savings_breakup2 != null ? new in.swiggy.android.tejas.feature.restaurant.model.s(savings_breakup2.getBg_color(), arrayList) : null;
        String title = superSavingsWidget.getTitle();
        String subtitle = superSavingsWidget.getSubtitle();
        String background_color = superSavingsWidget.getBackground_color();
        String title_color = superSavingsWidget.getTitle_color();
        String subtitle_color = superSavingsWidget.getSubtitle_color();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = superSavingsWidget.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        String savings_highlight_text = superSavingsWidget.getSavings_highlight_text();
        String savings_highlight_text_color = superSavingsWidget.getSavings_highlight_text_color();
        String strA = sVar != null ? sVar.a() : null;
        return new in.swiggy.android.tejas.feature.restaurant.model.q(new in.swiggy.android.tejas.feature.restaurant.model.t(title, subtitle, background_color, title_color, subtitle_color, savings_highlight_text, savings_highlight_text_color, cta2, (strA == null || strA.length() == 0) ? null : sVar));
    }
}
