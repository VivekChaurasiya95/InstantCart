package in.swiggy.android.tejas.commons.container.transformers;

import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import in.swiggy.android.tejas.commons.container.model.AnimationInterpolator;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/commons/container/transformers/ContainerAnimationTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "Lin/swiggy/android/tejas/commons/container/transformers/AnimationTypeTransformer;", "animationTypeTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/container/transformers/AnimationTypeTransformer;)V", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;", "interpolator", "Lin/swiggy/android/tejas/commons/container/model/AnimationInterpolator;", "mapAnimationInterpolator", "(Lcom/swiggy/gandalf/widgets/v2/AnimationConfig$Interpolator;)Lin/swiggy/android/tejas/commons/container/model/AnimationInterpolator;", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;)Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "Lin/swiggy/android/tejas/commons/container/transformers/AnimationTypeTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContainerAnimationTransformer implements c {

    @NotNull
    private final AnimationTypeTransformer animationTypeTransformer;

    public ContainerAnimationTransformer(@NotNull AnimationTypeTransformer animationTypeTransformer) {
        animationTypeTransformer.getClass();
        this.animationTypeTransformer = animationTypeTransformer;
    }

    private final AnimationInterpolator mapAnimationInterpolator(AnimationConfig.Interpolator interpolator) {
        if (Intrinsics.e(interpolator, AnimationConfig.Interpolator.INTERPOLATOR_EASE.INSTANCE)) {
            return AnimationInterpolator.INTERPOLATOR_EASE;
        }
        if (Intrinsics.e(interpolator, AnimationConfig.Interpolator.INTERPOLATOR_LINEAR.INSTANCE)) {
            return AnimationInterpolator.INTERPOLATOR_LINEAR;
        }
        if (Intrinsics.e(interpolator, AnimationConfig.Interpolator.INTERPOLATOR_EASE_IN.INSTANCE)) {
            return AnimationInterpolator.INTERPOLATOR_EASE_IN;
        }
        if (Intrinsics.e(interpolator, AnimationConfig.Interpolator.INTERPOLATOR_EASE_OUT.INSTANCE)) {
            return AnimationInterpolator.INTERPOLATOR_EASE_OUT;
        }
        return Intrinsics.e(interpolator, AnimationConfig.Interpolator.INTERPOLATOR_EASE_IN_OUT.INSTANCE) ? AnimationInterpolator.INTERPOLATOR_EASE_IN_OUT : AnimationInterpolator.INTERPOLATOR_INVALID;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public ContainerAnimation transform(AnimationConfig t) {
        return new ContainerAnimation(this.animationTypeTransformer.transform(t != null ? t.getType() : null), mapAnimationInterpolator(t != null ? t.getInterpolator() : null), t != null ? Long.valueOf(t.getDuration()) : null, t != null ? Long.valueOf(t.getStart_delay()) : null, t != null ? Integer.valueOf(t.getFrequency_capping()) : null);
    }
}
