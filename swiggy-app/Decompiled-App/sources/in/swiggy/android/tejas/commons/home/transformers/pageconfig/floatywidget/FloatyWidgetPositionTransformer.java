package in.swiggy.android.tejas.commons.home.transformers.pageconfig.floatywidget;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.Position;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.FloatyWidgetPosition;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/home/transformers/pageconfig/floatywidget/FloatyWidgetPositionTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "Lin/swiggy/android/tejas/commons/oldapi/models/track/pageconfig/FloatyWidgetPosition;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Position;)Lin/swiggy/android/tejas/commons/oldapi/models/track/pageconfig/FloatyWidgetPosition;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FloatyWidgetPositionTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public FloatyWidgetPosition transform(@NotNull Position t) {
        t.getClass();
        if (Intrinsics.e(t, Position.POSITION_INVALID.INSTANCE)) {
            return FloatyWidgetPosition.Invalid;
        }
        if (Intrinsics.e(t, Position.POSITION_TOP_LEFT.INSTANCE)) {
            return FloatyWidgetPosition.TopLeft;
        }
        if (Intrinsics.e(t, Position.POSITION_TOP_RIGHT.INSTANCE)) {
            return FloatyWidgetPosition.TopRight;
        }
        if (Intrinsics.e(t, Position.POSITION_BOTTOM_LEFT.INSTANCE)) {
            return FloatyWidgetPosition.BottomLeft;
        }
        if (Intrinsics.e(t, Position.POSITION_BOTTOM_RIGHT.INSTANCE)) {
            return FloatyWidgetPosition.BottomRight;
        }
        if (Intrinsics.e(t, Position.POSITION_CENTER_RIGHT.INSTANCE)) {
            return FloatyWidgetPosition.CenterRight;
        }
        if (Intrinsics.e(t, Position.POSITION_CENTER_LEFT.INSTANCE)) {
            return FloatyWidgetPosition.CenterLeft;
        }
        if (Intrinsics.e(t, Position.POSITION_TOP.INSTANCE)) {
            return FloatyWidgetPosition.Top;
        }
        if (Intrinsics.e(t, Position.POSITION_BOTTOM.INSTANCE)) {
            return FloatyWidgetPosition.Bottom;
        }
        if (Intrinsics.e(t, Position.POSITION_CENTER.INSTANCE)) {
            return FloatyWidgetPosition.Center;
        }
        if (t instanceof Position.Unrecognized) {
            return FloatyWidgetPosition.Invalid;
        }
        p.j();
        return null;
    }
}
