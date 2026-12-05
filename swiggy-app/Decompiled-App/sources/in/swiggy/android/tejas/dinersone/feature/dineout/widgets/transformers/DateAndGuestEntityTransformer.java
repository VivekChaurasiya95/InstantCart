package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.presentation.dinersone.v1.DateAndGuestWidget;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.DateAndGuestData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DateAndGuestEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.DateAndGuestWidgetTransformer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/DateAndGuestEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DateAndGuestWidget;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DateAndGuestEntity;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DateAndGuestWidgetTransformer;", "dateAndGuestWidgetTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DateAndGuestWidgetTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DateAndGuestWidget;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DateAndGuestEntity;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DateAndGuestWidgetTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DateAndGuestEntityTransformer implements c {

    @NotNull
    private final DateAndGuestWidgetTransformer dateAndGuestWidgetTransformer;

    public DateAndGuestEntityTransformer(@NotNull DateAndGuestWidgetTransformer dateAndGuestWidgetTransformer) {
        dateAndGuestWidgetTransformer.getClass();
        this.dateAndGuestWidgetTransformer = dateAndGuestWidgetTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DateAndGuestEntity transform(@NotNull DateAndGuestWidget t) {
        t.getClass();
        DateAndGuestData dateAndGuestDataTransform = this.dateAndGuestWidgetTransformer.transform(t);
        if (dateAndGuestDataTransform != null) {
            return new DateAndGuestEntity(dateAndGuestDataTransform);
        }
        return null;
    }
}
