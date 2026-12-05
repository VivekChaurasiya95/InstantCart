package in.swiggy.android.tejas.feature.menuprogressbar.transformer;

import com.swiggy.presentation.food.v2.NudgeOfferDetails;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerNudgePresentationInfoTransformer;

    public a(b bVar) {
        this.offerNudgePresentationInfoTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        NudgeOfferDetails nudgeOfferDetails = (NudgeOfferDetails) obj;
        nudgeOfferDetails.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = nudgeOfferDetails.getOffer_nudge_presentation_info().iterator();
        while (it.hasNext()) {
            OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) this.offerNudgePresentationInfoTransformer.transform((com.swiggy.presentation.food.v2.OfferNudgePresentationInfo) it.next());
            if (offerNudgePresentationInfo != null) {
                arrayList.add(offerNudgePresentationInfo);
            }
        }
        String nudge_offers_meta = nudgeOfferDetails.getNudge_offers_meta();
        boolean is_forward_progress = nudgeOfferDetails.getIs_forward_progress();
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        List<String> unlocked_offer_id = nudgeOfferDetails.getUnlocked_offer_id();
        if (unlocked_offer_id.isEmpty()) {
            unlocked_offer_id = null;
        }
        String locked_offer_id = nudgeOfferDetails.getLocked_offer_id();
        return new in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails(arrayList, nudge_offers_meta, is_forward_progress, lValueOf, unlocked_offer_id, !StringsKt.T(locked_offer_id) ? locked_offer_id : null);
    }
}
