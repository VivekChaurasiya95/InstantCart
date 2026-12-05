package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Benefit;
import com.swiggy.gandalf.widgets.v2.Copy;
import com.swiggy.gandalf.widgets.v2.Plan;
import com.swiggy.gandalf.widgets.v2.UpgradeComms;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c planCopyTransformer;

    @NotNull
    private in.swiggy.android.tejas.commons.transformers.c superV2MastHeadBenefitTransformer;

    @NotNull
    private in.swiggy.android.tejas.commons.transformers.c superV2MastHeadUpgradeCommentsTransformer;

    public o(p pVar, n nVar, i iVar) {
        this.superV2MastHeadUpgradeCommentsTransformer = pVar;
        this.superV2MastHeadBenefitTransformer = nVar;
        this.planCopyTransformer = iVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Plan plan = (Plan) obj;
        plan.getClass();
        ArrayList arrayList = new ArrayList();
        int size = plan.getSavings().size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(plan.getSavings().get(i2));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<Benefit> it = plan.getBenefits().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.superV2.collection.e eVar = (in.swiggy.android.tejas.superV2.collection.e) this.superV2MastHeadBenefitTransformer.transform(it.next());
            if (eVar != null) {
                arrayList2.add(eVar);
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.superV2MastHeadUpgradeCommentsTransformer;
        UpgradeComms upgrade_comms = plan.getUpgrade_comms();
        if (upgrade_comms == null) {
            upgrade_comms = new UpgradeComms(null, null, false, null, null, 31, null);
        }
        in.swiggy.android.tejas.superV2.collection.h hVar = (in.swiggy.android.tejas.superV2.collection.h) cVar.transform(upgrade_comms);
        long id = plan.getId();
        String name = plan.getName();
        String tag = plan.getTag();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.planCopyTransformer;
        Copy copy = plan.getCopy();
        if (copy == null) {
            copy = new Copy(null, false, null, 7, null);
        }
        return new in.swiggy.android.tejas.superV2.collection.g(Long.valueOf(id), name, tag, arrayList, arrayList2, (in.swiggy.android.tejas.superV2.collection.f) cVar2.transform(copy), hVar, plan.getDuration(), plan.getPrice_comm(), plan.getPrice_comm_subtitle(), plan.getPrice_comm_per_month(), plan.getBadge_text(), plan.getIs_recommended(), plan.getBadge_type(), plan.getPlan_footer(), plan.getPlan_offer_header_text(), plan.getPlan_offer_header_bg_color(), plan.getPlan_offer_header_text_color());
    }
}
