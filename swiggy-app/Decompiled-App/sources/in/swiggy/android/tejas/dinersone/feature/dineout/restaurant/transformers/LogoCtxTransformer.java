package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.presentation.dinersone.v1.Timer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/LogoCtxTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "fontTransformer", "Lcom/swiggy/presentation/dinersone/v1/Timer;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;", "timerTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/LogoCtx;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LogoCtxTransformer implements c {

    @NotNull
    private final c fontTransformer;

    @NotNull
    private final c timerTransformer;

    public LogoCtxTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.fontTransformer = cVar;
        this.timerTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public LogoCtx transform(@NotNull com.swiggy.presentation.dinersone.v1.LogoCtx t) {
        t.getClass();
        if (Intrinsics.e(t, new com.swiggy.presentation.dinersone.v1.LogoCtx(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        LabelFont labelFont = (LabelFont) this.fontTransformer.transform(t.getText_font());
        c cVar = this.timerTransformer;
        Timer timer = t.getTimer();
        if (timer == null) {
            timer = new Timer(false, 0L, null, null, null, null, 63, null);
        }
        return new LogoCtx(t.getText(), t.getLogo(), t.getText_color(), labelFont, (in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Timer) cVar.transform(timer));
    }
}
