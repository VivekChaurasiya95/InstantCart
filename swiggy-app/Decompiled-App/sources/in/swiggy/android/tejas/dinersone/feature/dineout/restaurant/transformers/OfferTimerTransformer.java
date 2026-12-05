package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.OfferTimerContent;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Timer;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/OfferTimerTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/Timer;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;", "Lcom/swiggy/presentation/dinersone/v1/Timer$Content;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferTimerContent;", "offerTimerContentTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/Timer;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferTimerTransformer implements c {

    @NotNull
    private final c offerTimerContentTransformer;

    public OfferTimerTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.offerTimerContentTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public Timer transform(@NotNull com.swiggy.presentation.dinersone.v1.Timer t) {
        t.getClass();
        if (Intrinsics.e(t, new com.swiggy.presentation.dinersone.v1.Timer(false, 0L, null, null, null, null, 63, null))) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(t.getIs_timer_enabled());
        Long lValueOf = Long.valueOf(t.getEnd_timestamp());
        String format = t.getFormat();
        c cVar = this.offerTimerContentTransformer;
        com.swiggy.presentation.dinersone.v1.Timer.Content content = t.getDefault();
        if (content == null) {
            content = new com.swiggy.presentation.dinersone.v1.Timer.Content(null, null, null, 7, null);
        }
        OfferTimerContent offerTimerContent = (OfferTimerContent) cVar.transform(content);
        c cVar2 = this.offerTimerContentTransformer;
        com.swiggy.presentation.dinersone.v1.Timer.Content expired = t.getExpired();
        if (expired == null) {
            expired = new com.swiggy.presentation.dinersone.v1.Timer.Content(null, null, null, 7, null);
        }
        return new Timer(boolValueOf, lValueOf, format, offerTimerContent, (OfferTimerContent) cVar2.transform(expired));
    }
}
