package in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.PopUpOnboardingLotteStyle;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieRepeatMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PopUpOnboardingLotteStyle.LotteRepeatMode lotteRepeatMode = (PopUpOnboardingLotteStyle.LotteRepeatMode) obj;
        lotteRepeatMode.getClass();
        if (Intrinsics.e(lotteRepeatMode, PopUpOnboardingLotteStyle.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE)) {
            return LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID;
        }
        if (Intrinsics.e(lotteRepeatMode, PopUpOnboardingLotteStyle.LotteRepeatMode.LOTTE_REPEAT_MODE_RESTART.INSTANCE)) {
            return LottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
        }
        if (Intrinsics.e(lotteRepeatMode, PopUpOnboardingLotteStyle.LotteRepeatMode.LOTTE_REPEAT_MODE_REVERSE.INSTANCE)) {
            return LottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
        }
        if (lotteRepeatMode instanceof PopUpOnboardingLotteStyle.LotteRepeatMode.Unrecognized) {
            return LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID;
        }
        p.j();
        return null;
    }
}
