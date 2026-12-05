package in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer;

import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ExternalMarketing externalMarketing = (ExternalMarketing) obj;
        externalMarketing.getClass();
        if (Intrinsics.e(externalMarketing, new ExternalMarketing(null, null, null, 7, null))) {
            return null;
        }
        return new ThirdPartyAdsTracker(p.f(externalMarketing.getPixel_seen_url()), p.f(externalMarketing.getPixel_click_url()));
    }
}
