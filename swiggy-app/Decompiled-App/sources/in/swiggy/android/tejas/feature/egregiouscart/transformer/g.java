package in.swiggy.android.tejas.feature.egregiouscart.transformer;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {
    public static LottieRepeatMode a(LotteInfoLayoutCard.LotteRepeatMode lotteRepeatMode) {
        lotteRepeatMode.getClass();
        if ((lotteRepeatMode instanceof LotteInfoLayoutCard.LotteRepeatMode.Unrecognized) || lotteRepeatMode.equals(LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE)) {
            return LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID;
        }
        if (lotteRepeatMode.equals(LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_RESTART.INSTANCE)) {
            return LottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
        }
        if (lotteRepeatMode.equals(LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_REVERSE.INSTANCE)) {
            return LottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
        }
        p.j();
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((LotteInfoLayoutCard.LotteRepeatMode) obj);
    }
}
