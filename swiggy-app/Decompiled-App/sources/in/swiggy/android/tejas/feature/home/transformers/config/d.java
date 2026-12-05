package in.swiggy.android.tejas.feature.home.transformers.config;

import com.swiggy.gandalf.widgets.v2.Card;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c resultEntityFactory;

    public d(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.resultEntityFactory = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.home.transformers.d transform(HomeConfigData homeConfigData) {
        homeConfigData.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = homeConfigData.getPageConfig().getConfig_info().iterator();
        while (it.hasNext()) {
            List list = (List) this.resultEntityFactory.transform((Card) it.next());
            if (list != null) {
                arrayList.addAll(list);
            }
        }
        return new in.swiggy.android.tejas.feature.home.transformers.d(arrayList);
    }
}
