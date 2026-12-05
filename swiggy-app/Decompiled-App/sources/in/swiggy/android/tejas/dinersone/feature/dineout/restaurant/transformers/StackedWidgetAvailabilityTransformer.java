package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import androidx.work.impl.model.p;
import com.swiggy.presentation.food.v2.StackedWidgetAvailability;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Availability;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/StackedWidgetAvailabilityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/StackedWidgetAvailability;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Availability;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/presentation/food/v2/StackedWidgetAvailability;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Availability;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetAvailabilityTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public Availability transform(@NotNull StackedWidgetAvailability t) {
        t.getClass();
        if (Intrinsics.e(t, StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_INVALID.INSTANCE)) {
            return null;
        }
        if (Intrinsics.e(t, StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_AVAILABLE_TODAY.INSTANCE)) {
            return Availability.AVAILABLE_TODAY;
        }
        if (Intrinsics.e(t, StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_AVAILABLE_LATER.INSTANCE)) {
            return Availability.AVAILABLE_LATER;
        }
        if (Intrinsics.e(t, StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_FILLING_FAST.INSTANCE)) {
            return Availability.FILLING_FAST;
        }
        if (Intrinsics.e(t, StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_PRE_BOOK_NOW.INSTANCE)) {
            return Availability.PRE_BOOK_NOW;
        }
        if (Intrinsics.e(t, StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_SOLD_FOR_TODAY.INSTANCE)) {
            return Availability.SOLD_FOR_TODAY;
        }
        if (t instanceof StackedWidgetAvailability.Unrecognized) {
            return null;
        }
        p.j();
        return null;
    }
}
