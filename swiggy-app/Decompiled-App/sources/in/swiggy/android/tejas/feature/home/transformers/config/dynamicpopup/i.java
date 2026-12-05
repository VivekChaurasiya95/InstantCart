package in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup;

import com.swiggy.gandalf.widgets.v2.PopUpOnboardingLotteStyle;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieRepeatMode;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieStyle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c lottieRepeatModeEnumTransformer;

    public i(c cVar) {
        this.lottieRepeatModeEnumTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final LottieStyle transform(PopUpOnboardingLotteStyle popUpOnboardingLotteStyle) {
        popUpOnboardingLotteStyle.getClass();
        Integer numValueOf = Integer.valueOf((int) popUpOnboardingLotteStyle.getRepeat_count());
        LottieRepeatMode lottieRepeatMode = (LottieRepeatMode) this.lottieRepeatModeEnumTransformer.transform(popUpOnboardingLotteStyle.getRepeat_mode());
        if (lottieRepeatMode == null) {
            lottieRepeatMode = LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID;
        }
        return new LottieStyle(numValueOf, lottieRepeatMode);
    }
}
