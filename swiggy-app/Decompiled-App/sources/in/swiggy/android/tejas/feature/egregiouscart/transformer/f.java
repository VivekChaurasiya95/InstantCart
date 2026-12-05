package in.swiggy.android.tejas.feature.egregiouscart.transformer;

import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import in.swiggy.android.tejas.feature.egregiouscart.model.Lottie;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c lottieStyleTransformer;

    public f(h hVar) {
        this.lottieStyleTransformer = hVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = (LotteInfoLayoutCard.LotteCardInfo) obj;
        lotteCardInfo.getClass();
        String lotte_url = lotteCardInfo.getLotte_url();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.lottieStyleTransformer;
        LotteInfoLayoutCard.LotteStyle lotte_style = lotteCardInfo.getLotte_style();
        if (lotte_style == null) {
            lotte_style = new LotteInfoLayoutCard.LotteStyle(0L, null, null, 7, null);
        }
        return new Lottie(lotte_url, (LottieStyle) cVar.transform(lotte_style));
    }
}
