package in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget;

import com.swiggy.gandalf.widgets.v2.PollConfig;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    public static in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.d a(PollConfig pollConfig) {
        pollConfig.getClass();
        if (pollConfig.equals(new PollConfig(0L, 0L, null, 7, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.d(Long.valueOf(pollConfig.getDebounce()), Long.valueOf(pollConfig.getInterval()));
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((PollConfig) obj);
    }
}
