package in.swiggy.android.tejas.feature.scenes.grid.transformers;

import com.swiggy.gandalf.widgets.v2.ContentBox;
import com.swiggy.gandalf.widgets.v2.CountdownTimer;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ContentBoxEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.CountDownTimerStyleEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c contentBoxEntityTransformer;

    public c(a aVar) {
        this.contentBoxEntityTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CountdownTimer.CountdownTimerStyle countdownTimerStyle = (CountdownTimer.CountdownTimerStyle) obj;
        countdownTimerStyle.getClass();
        if (Intrinsics.e(countdownTimerStyle, new CountdownTimer.CountdownTimerStyle(null, null, null, null, null, 31, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.contentBoxEntityTransformer;
        ContentBox day = countdownTimerStyle.getDay();
        if (day == null) {
            day = new ContentBox(null, null, null, null, null, null, 63, null);
        }
        ContentBoxEntity contentBoxEntity = (ContentBoxEntity) cVar.transform(day);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.contentBoxEntityTransformer;
        ContentBox hour = countdownTimerStyle.getHour();
        if (hour == null) {
            hour = new ContentBox(null, null, null, null, null, null, 63, null);
        }
        ContentBoxEntity contentBoxEntity2 = (ContentBoxEntity) cVar2.transform(hour);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.contentBoxEntityTransformer;
        ContentBox minute = countdownTimerStyle.getMinute();
        if (minute == null) {
            minute = new ContentBox(null, null, null, null, null, null, 63, null);
        }
        ContentBoxEntity contentBoxEntity3 = (ContentBoxEntity) cVar3.transform(minute);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.contentBoxEntityTransformer;
        ContentBox second = countdownTimerStyle.getSecond();
        if (second == null) {
            second = new ContentBox(null, null, null, null, null, null, 63, null);
        }
        return new CountDownTimerStyleEntity(contentBoxEntity, contentBoxEntity2, contentBoxEntity3, (ContentBoxEntity) cVar4.transform(second));
    }
}
