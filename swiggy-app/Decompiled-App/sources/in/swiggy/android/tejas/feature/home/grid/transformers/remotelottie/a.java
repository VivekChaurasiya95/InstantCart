package in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie;

import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import in.swiggy.android.tejas.commons.feature.home.model.multicreative.LottieBehaviour;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        LotteInfoLayoutCard.LotteBehaviour lotteBehaviour = (LotteInfoLayoutCard.LotteBehaviour) obj;
        lotteBehaviour.getClass();
        if (Intrinsics.e(lotteBehaviour, LotteInfoLayoutCard.LotteBehaviour.LOTTE_BEHAVIOUR_PLAY_ON_CLICK.INSTANCE)) {
            return LottieBehaviour.PLAY_ON_CLICK;
        }
        return null;
    }
}
