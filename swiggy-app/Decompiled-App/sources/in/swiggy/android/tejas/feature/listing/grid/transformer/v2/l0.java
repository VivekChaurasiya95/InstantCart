package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.GiftRevealWidget;
import in.swiggy.android.tejas.commons.listing.grid.model.Timer;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GiftRevealWidget.Timer timer = (GiftRevealWidget.Timer) obj;
        timer.getClass();
        return new Timer(Boolean.valueOf(timer.getIs_timer_enabled()), Long.valueOf(timer.getExpires_in_seconds()), timer.getPrefix_text());
    }
}
