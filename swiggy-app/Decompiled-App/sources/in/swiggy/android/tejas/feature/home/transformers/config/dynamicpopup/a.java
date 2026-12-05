package in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup;

import com.swiggy.gandalf.widgets.v2.AssociatedParams;
import in.swiggy.android.tejas.commons.feature.home.model.AssociatedParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List transform(List list) {
        ArrayList arrayListS = androidx.activity.a.s(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AssociatedParams associatedParams = (AssociatedParams) it.next();
            arrayListS.add(new AssociatedParam(associatedParams.getId(), associatedParams.getValue_()));
        }
        return arrayListS;
    }
}
