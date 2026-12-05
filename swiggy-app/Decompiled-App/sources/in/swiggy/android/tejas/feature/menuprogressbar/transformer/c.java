package in.swiggy.android.tejas.feature.menuprogressbar.transformer;

import com.swiggy.presentation.food.v2.NudgeOfferDetails;
import com.swiggy.presentation.food.v2.OffersMenuProgressBarNudgeResponse;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c nudgeOfferDetailsTransformer;

    public c(a aVar) {
        this.nudgeOfferDetailsTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OffersMenuProgressBarNudgeResponse offersMenuProgressBarNudgeResponse = (OffersMenuProgressBarNudgeResponse) obj;
        offersMenuProgressBarNudgeResponse.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.nudgeOfferDetailsTransformer;
        NudgeOfferDetails offers_nudge = offersMenuProgressBarNudgeResponse.getOffers_nudge();
        if (offers_nudge == null) {
            offers_nudge = new NudgeOfferDetails(null, null, false, null, null, null, null, null, 255, null);
        }
        in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails nudgeOfferDetails = (in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails) cVar.transform(offers_nudge);
        if (nudgeOfferDetails != null) {
            return new in.swiggy.android.tejas.feature.menuprogressbar.model.a(nudgeOfferDetails);
        }
        return null;
    }
}
