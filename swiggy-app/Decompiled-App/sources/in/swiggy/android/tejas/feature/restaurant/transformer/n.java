package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Benefit;
import com.swiggy.gandalf.widgets.v2.Usage;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private in.swiggy.android.tejas.commons.transformers.c superV2MastHeadUsageTransformer;

    public n(q qVar) {
        this.superV2MastHeadUsageTransformer = qVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Benefit benefit = (Benefit) obj;
        benefit.getClass();
        String title = benefit.getTitle();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.superV2MastHeadUsageTransformer;
        Usage usage = benefit.getUsage();
        if (usage == null) {
            usage = new Usage(null, null, false, false, null, null, 63, null);
        }
        return new in.swiggy.android.tejas.superV2.collection.e(title, (in.swiggy.android.tejas.superV2.collection.i) cVar.transform(usage));
    }
}
