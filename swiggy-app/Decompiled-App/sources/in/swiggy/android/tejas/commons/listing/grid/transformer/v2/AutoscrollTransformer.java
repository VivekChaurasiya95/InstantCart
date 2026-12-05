package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTypeTransformer;", "autoscrollTypeTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTypeTransformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;)Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTypeTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AutoscrollTransformer implements c {

    @NotNull
    private final AutoscrollTypeTransformer autoscrollTypeTransformer;

    public AutoscrollTransformer(@NotNull AutoscrollTypeTransformer autoscrollTypeTransformer) {
        autoscrollTypeTransformer.getClass();
        this.autoscrollTypeTransformer = autoscrollTypeTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public AutoscrollConfig transform(@NotNull Layout.AutoScrollConfig t) {
        t.getClass();
        AutoscrollType autoscrollTypeTransform = this.autoscrollTypeTransformer.transform(t.getAuto_scroll_type());
        if (autoscrollTypeTransform == null) {
            autoscrollTypeTransform = AutoscrollType.INVALID;
        }
        if (t.getAuto_scroll_duration() > 0 && t.getAuto_scroll_reset_duration() > 0) {
            return new AutoscrollConfig(t.getIs_scroll_enabled(), t.getAuto_scroll_duration(), t.getAuto_scroll_reset_duration(), autoscrollTypeTransform);
        }
        if (autoscrollTypeTransform == AutoscrollType.DYNAMIC) {
            return new AutoscrollConfig(t.getIs_scroll_enabled(), t.getAuto_scroll_duration(), t.getAuto_scroll_reset_duration(), autoscrollTypeTransform);
        }
        if (autoscrollTypeTransform == AutoscrollType.CONTINUOUS) {
            return new AutoscrollConfig(false, t.getAuto_scroll_duration(), t.getAuto_scroll_reset_duration(), autoscrollTypeTransform);
        }
        return null;
    }
}
