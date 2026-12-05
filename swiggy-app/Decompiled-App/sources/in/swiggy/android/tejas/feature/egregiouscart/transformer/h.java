package in.swiggy.android.tejas.feature.egregiouscart.transformer;

import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final g lottieRepeatModeEnumTransformer;

    public h(g gVar) {
        this.lottieRepeatModeEnumTransformer = gVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final LottieStyle transform(LotteInfoLayoutCard.LotteStyle lotteStyle) {
        lotteStyle.getClass();
        int repeat_count = (int) lotteStyle.getRepeat_count();
        g gVar = this.lottieRepeatModeEnumTransformer;
        LotteInfoLayoutCard.LotteRepeatMode repeat_mode = lotteStyle.getRepeat_mode();
        gVar.getClass();
        LottieRepeatMode lottieRepeatModeA = g.a(repeat_mode);
        if (lottieRepeatModeA == null) {
            lottieRepeatModeA = LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID;
        }
        return new LottieStyle(repeat_count, lottieRepeatModeA);
    }
}
