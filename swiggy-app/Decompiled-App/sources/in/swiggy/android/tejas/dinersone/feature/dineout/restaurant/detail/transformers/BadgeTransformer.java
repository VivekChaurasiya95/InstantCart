package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.Badge;
import in.swiggy.android.tejas.commons.container.transformers.AnimationTypeTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.BadgeData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ShapeEnum;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/BadgeTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Badge;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/BadgeData;", "Lin/swiggy/android/tejas/commons/container/transformers/AnimationTypeTransformer;", "animationTypeTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/container/transformers/AnimationTypeTransformer;)V", "Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;", "shape", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ShapeEnum;", "mapShapeEnum", "(Lcom/swiggy/gandalf/widgets/v2/Badge$Shape;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ShapeEnum;", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Badge;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/BadgeData;", "Lin/swiggy/android/tejas/commons/container/transformers/AnimationTypeTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BadgeTransformer implements c {

    @NotNull
    private final AnimationTypeTransformer animationTypeTransformer;

    public BadgeTransformer(@NotNull AnimationTypeTransformer animationTypeTransformer) {
        animationTypeTransformer.getClass();
        this.animationTypeTransformer = animationTypeTransformer;
    }

    private final ShapeEnum mapShapeEnum(Badge.Shape shape) {
        if (Intrinsics.e(shape, Badge.Shape.SHAPE_CIRCLE.INSTANCE)) {
            return ShapeEnum.SHAPE_CIRCLE;
        }
        return Intrinsics.e(shape, Badge.Shape.SHAPE_HEXAGON.INSTANCE) ? ShapeEnum.SHAPE_HEXAGON : ShapeEnum.SHAPE_INVALID;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public BadgeData transform(@NotNull Badge t) {
        t.getClass();
        String background_color = t.getBackground_color();
        Badge.Icon icon = t.getIcon();
        String creative_id = icon != null ? icon.getCreative_id() : null;
        if (creative_id == null) {
            creative_id = "";
        }
        AnimationTypeTransformer animationTypeTransformer = this.animationTypeTransformer;
        AnimationConfig animation_config = t.getAnimation_config();
        if (animation_config == null) {
            animation_config = new AnimationConfig(null, 0, 0, null, 0, null, 63, null);
        }
        return new BadgeData(background_color, creative_id, animationTypeTransformer.transform(animation_config.getType()), t.getBorder_gradient(), mapShapeEnum(t.getShape()));
    }
}
