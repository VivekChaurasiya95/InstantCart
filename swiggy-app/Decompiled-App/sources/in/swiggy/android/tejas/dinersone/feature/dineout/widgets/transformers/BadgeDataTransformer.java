package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.WelcomeWidget;
import com.swiggy.presentation.food.v2.Deal;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Badge;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0001¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/BadgeDataTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/Deal$Badge;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Badge;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/Timer;", "timerTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/food/v2/Deal$Badge;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Badge;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BadgeDataTransformer implements c {

    @NotNull
    private final g textInfoV2Transformer;

    @NotNull
    private final c timerTransformer;

    public BadgeDataTransformer(@NotNull g gVar, @NotNull c cVar) {
        gVar.getClass();
        cVar.getClass();
        this.textInfoV2Transformer = gVar;
        this.timerTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public Badge transform(@NotNull Deal.Badge t) {
        t.getClass();
        if (Intrinsics.e(t, new Deal.Badge(null, null, null, null, null, 31, null))) {
            return null;
        }
        Deal.Badge.Icon icon = t.getIcon();
        String creative_id = icon != null ? icon.getCreative_id() : null;
        if (creative_id == null) {
            creative_id = "";
        }
        g gVar = this.textInfoV2Transformer;
        TextInfo text = t.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(text);
        String background_color = t.getBackground_color();
        c cVar = this.timerTransformer;
        WelcomeWidget.Timer timer = t.getTimer();
        if (timer == null) {
            timer = new WelcomeWidget.Timer(false, 0L, null, null, null, null, null, null, 255, null);
        }
        return new Badge(creative_id, textInfoV2Transform, background_color, (Timer) cVar.transform(timer));
    }
}
