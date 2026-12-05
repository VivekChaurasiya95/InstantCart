package in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet;

import com.swiggy.gandalf.widgets.v2.Engagement;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Engagement engagement = (Engagement) obj;
        engagement.getClass();
        if (engagement.getEngagement_id().length() == 0 || engagement.getEngagement_entity_type().length() == 0) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b(engagement.getEngagement_id(), engagement.getEngagement_entity_type());
    }
}
