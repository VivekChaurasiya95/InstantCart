package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorBehaviourType;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorData;", "<init>", "()V", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType;", "behaviourType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;", "getBehaviourType", "(Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType;)Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;)Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScrollAnchorTransformer implements c {
    private final ScrollAnchorBehaviourType getBehaviourType(com.swiggy.gandalf.widgets.v2.ScrollAnchorBehaviourType behaviourType) {
        return Intrinsics.e(behaviourType, com.swiggy.gandalf.widgets.v2.ScrollAnchorBehaviourType.SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL.INSTANCE) ? ScrollAnchorBehaviourType.MEAL : ScrollAnchorBehaviourType.INVALID;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public ScrollAnchorData transform(@NotNull ScrollAnchor t) {
        t.getClass();
        return new ScrollAnchorData(t.getId(), t.getAnchor_name(), t.getScroll_to_anchor_position(), Integer.valueOf(t.getAnchor_item_count()), getBehaviourType(t.getBehaviour_type()));
    }
}
