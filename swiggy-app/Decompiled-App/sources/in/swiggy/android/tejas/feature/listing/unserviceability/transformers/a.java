package in.swiggy.android.tejas.feature.listing.unserviceability.transformers;

import com.swiggy.gandalf.widgets.v2.InstamartUnserviceableBanner;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.unserviceability.model.b;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        InstamartUnserviceableBanner instamartUnserviceableBanner = (InstamartUnserviceableBanner) obj;
        instamartUnserviceableBanner.getClass();
        return new b(new in.swiggy.android.tejas.feature.listing.unserviceability.model.a(instamartUnserviceableBanner.getImage_id(), instamartUnserviceableBanner.getTitle(), instamartUnserviceableBanner.getSubtitle(), instamartUnserviceableBanner.getDescription()));
    }
}
