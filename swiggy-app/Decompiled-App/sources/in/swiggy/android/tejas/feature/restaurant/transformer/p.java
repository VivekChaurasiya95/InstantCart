package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.UpgradeComms;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private in.swiggy.android.tejas.commons.transformers.c superV2CtaTransformer;

    public p(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.superV2CtaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        UpgradeComms upgradeComms = (UpgradeComms) obj;
        upgradeComms.getClass();
        if (upgradeComms.equals(new UpgradeComms(null, null, false, null, null, 31, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<String> line_items = upgradeComms.getLine_items();
        if (line_items == null) {
            line_items = EmptyList.f87280a;
        }
        int size = line_items.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(line_items.get(i2));
        }
        String title = upgradeComms.getTitle();
        Boolean boolValueOf = Boolean.valueOf(upgradeComms.getIs_upgrade_icon_required());
        in.swiggy.android.tejas.commons.transformers.c cVar = this.superV2CtaTransformer;
        Cta cta = upgradeComms.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.superV2.collection.h(title, boolValueOf, arrayList, (CTA) cVar.transform(cta));
    }
}
