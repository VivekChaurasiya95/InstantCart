package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.Badge;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.EntityShortInfo;
import in.swiggy.android.tejas.commons.container.transformers.AnimationTypeTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.BadgeData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.CallOutData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/CallOutTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$Callout;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/CallOutData;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/BadgeTransformer;", "badgeTransformer", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/commons/container/transformers/AnimationTypeTransformer;", "animationTypeTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/BadgeTransformer;Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/container/transformers/AnimationTypeTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/EntityShortInfo$Callout;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/CallOutData;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/BadgeTransformer;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/commons/container/transformers/AnimationTypeTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CallOutTransformer implements c {

    @NotNull
    private final AnimationTypeTransformer animationTypeTransformer;

    @NotNull
    private final BadgeTransformer badgeTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public CallOutTransformer(@NotNull BadgeTransformer badgeTransformer, @NotNull g gVar, @NotNull AnimationTypeTransformer animationTypeTransformer) {
        badgeTransformer.getClass();
        gVar.getClass();
        animationTypeTransformer.getClass();
        this.badgeTransformer = badgeTransformer;
        this.textInfoV2Transformer = gVar;
        this.animationTypeTransformer = animationTypeTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public CallOutData transform(@NotNull EntityShortInfo.Callout t) {
        t.getClass();
        BadgeTransformer badgeTransformer = this.badgeTransformer;
        Badge badge = t.getBadge();
        if (badge == null) {
            badge = new Badge(null, null, null, null, null, null, null, null, 255, null);
        }
        BadgeData badgeDataTransform = badgeTransformer.transform(badge);
        g gVar = this.textInfoV2Transformer;
        TextInfo info = t.getInfo();
        if (info == null) {
            info = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(info);
        String background = t.getBackground();
        AnimationTypeTransformer animationTypeTransformer = this.animationTypeTransformer;
        AnimationConfig animation_config = t.getAnimation_config();
        return new CallOutData(badgeDataTransform, textInfoV2Transform, background, animationTypeTransformer.transform(animation_config != null ? animation_config.getType() : null));
    }
}
