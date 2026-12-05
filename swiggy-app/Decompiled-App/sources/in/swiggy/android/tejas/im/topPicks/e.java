package in.swiggy.android.tejas.im.topPicks;

import com.swiggy.im.v1.TopPicksCard;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c topPicksCardTransformer;

    public e(a aVar) {
        this.topPicksCardTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TopPicksCard topPicksCard = (TopPicksCard) obj;
        topPicksCard.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = topPicksCard.getCards().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.im.analytics.c cVar = (in.swiggy.android.tejas.im.analytics.c) this.topPicksCardTransformer.transform((TopPicksCard.TopPicksInfoCard) it.next());
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        return new c(arrayList, topPicksCard.getView_type());
    }
}
