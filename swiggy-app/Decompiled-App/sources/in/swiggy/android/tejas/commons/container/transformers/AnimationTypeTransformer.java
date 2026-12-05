package in.swiggy.android.tejas.commons.container.transformers;

import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import in.swiggy.android.tejas.commons.container.model.AnimationType;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/container/transformers/AnimationTypeTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;", "Lin/swiggy/android/tejas/commons/container/model/AnimationType;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$AnimationType;)Lin/swiggy/android/tejas/commons/container/model/AnimationType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnimationTypeTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public AnimationType transform(AnimationConfig.AnimationType t) {
        if (Intrinsics.e(t, AnimationConfig.AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT.INSTANCE)) {
            return AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_LEFT_RIGHT;
        }
        if (Intrinsics.e(t, AnimationConfig.AnimationType.ANIMATION_TYPE_EASE_IN.INSTANCE)) {
            return AnimationType.ANIMATION_TYPE_EASE_IN;
        }
        if (Intrinsics.e(t, AnimationConfig.AnimationType.ANIMATION_TYPE_ENTRY_PUSH_DOWN.INSTANCE)) {
            return AnimationType.ANIMATION_TYPE_ENTRY_PUSH_DOWN;
        }
        if (Intrinsics.e(t, AnimationConfig.AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT.INSTANCE)) {
            return AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT;
        }
        if (Intrinsics.e(t, AnimationConfig.AnimationType.ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX.INSTANCE)) {
            return AnimationType.ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX;
        }
        if (Intrinsics.e(t, AnimationConfig.AnimationType.ANIMATION_TYPE_WIDGET_JERKY.INSTANCE)) {
            return AnimationType.ANIMATION_TYPE_WIDGET_JERKY;
        }
        if (Intrinsics.e(t, AnimationConfig.AnimationType.ANIMATION_TYPE_ENTRY_PUSH_UP.INSTANCE)) {
            return AnimationType.ANIMATION_TYPE_ENTRY_PUSH_UP;
        }
        return Intrinsics.e(t, AnimationConfig.AnimationType.ANIMATION_TYPE_WIDGET_DEPTH_SCROLL.INSTANCE) ? AnimationType.ANIMATION_TYPE_WIDGET_DEPTH_SCROLL : AnimationType.ANIMATION_TYPE_INVALID;
    }
}
