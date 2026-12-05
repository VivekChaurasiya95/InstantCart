package in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup;

import com.swiggy.gandalf.widgets.v2.DynamicInfo;
import in.swiggy.android.tejas.commons.feature.home.model.DynamicData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final a associatedParamListTransformer;

    public b(a aVar) {
        this.associatedParamListTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List transform(List list) {
        ArrayList arrayListS = androidx.activity.a.s(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DynamicInfo dynamicInfo = (DynamicInfo) it.next();
            arrayListS.add(new DynamicData(dynamicInfo.getId(), dynamicInfo.getValue_(), dynamicInfo.getType(), this.associatedParamListTransformer.transform(dynamicInfo.getAssociated_params())));
        }
        return arrayListS;
    }
}
