package in.swiggy.android.tejas.feature.egregiouscart.transformer;

import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.presentation.food.v2.EgregiousCartComms;
import in.swiggy.android.tejas.feature.egregiouscart.model.Lottie;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c buttonInfoListTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c lotteTransformer;

    public e(b bVar, f fVar) {
        this.buttonInfoListTransformer = bVar;
        this.lotteTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        EgregiousCartComms egregiousCartComms = (EgregiousCartComms) obj;
        egregiousCartComms.getClass();
        String title = egregiousCartComms.getTitle();
        List list = (List) this.buttonInfoListTransformer.transform(egregiousCartComms.getButton_info());
        Integer numValueOf = Integer.valueOf(egregiousCartComms.getSnooze_till_days());
        String snooze_message = egregiousCartComms.getSnooze_message();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.lotteTransformer;
        LotteInfoLayoutCard.LotteCardInfo lotte = egregiousCartComms.getLotte();
        if (lotte == null) {
            lotte = new LotteInfoLayoutCard.LotteCardInfo(null, null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, -1, 1, null);
        }
        return new in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms(title, list, numValueOf, snooze_message, (Lottie) cVar.transform(lotte), null);
    }
}
