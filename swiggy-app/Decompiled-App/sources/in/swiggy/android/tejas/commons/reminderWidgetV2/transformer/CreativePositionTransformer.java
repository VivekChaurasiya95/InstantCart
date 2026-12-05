package in.swiggy.android.tejas.commons.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.Position;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.CreativePositionInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/reminderWidgetV2/transformer/CreativePositionTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/CreativePositionInfo;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Position;)Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/CreativePositionInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CreativePositionTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public CreativePositionInfo transform(@NotNull Position t) {
        t.getClass();
        if (Intrinsics.e(t, Position.POSITION_INVALID.INSTANCE)) {
            return CreativePositionInfo.POSITION_INVALID;
        }
        if (Intrinsics.e(t, Position.POSITION_TOP_LEFT.INSTANCE)) {
            return CreativePositionInfo.POSITION_TOP_LEFT;
        }
        if (Intrinsics.e(t, Position.POSITION_TOP_RIGHT.INSTANCE)) {
            return CreativePositionInfo.POSITION_TOP_RIGHT;
        }
        if (Intrinsics.e(t, Position.POSITION_BOTTOM_LEFT.INSTANCE)) {
            return CreativePositionInfo.POSITION_BOTTOM_LEFT;
        }
        if (Intrinsics.e(t, Position.POSITION_BOTTOM_RIGHT.INSTANCE)) {
            return CreativePositionInfo.POSITION_BOTTOM_RIGHT;
        }
        return Intrinsics.e(t, Position.POSITION_CENTER_RIGHT.INSTANCE) ? CreativePositionInfo.POSITION_CENTER_RIGHT : CreativePositionInfo.POSITION_INVALID;
    }
}
