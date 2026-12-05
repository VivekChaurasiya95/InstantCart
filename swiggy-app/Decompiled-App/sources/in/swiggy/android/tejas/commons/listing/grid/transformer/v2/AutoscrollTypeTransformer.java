package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/AutoscrollTypeTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollType;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig$AutoScrollType;)Lin/swiggy/android/tejas/commons/home/model/AutoscrollType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AutoscrollTypeTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public AutoscrollType transform(@NotNull Layout.AutoScrollConfig.AutoScrollType t) {
        t.getClass();
        if (Intrinsics.e(t, Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE)) {
            return AutoscrollType.INVALID;
        }
        if (Intrinsics.e(t, Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_STATIC.INSTANCE)) {
            return AutoscrollType.STATIC;
        }
        if (Intrinsics.e(t, Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_DYNAMIC.INSTANCE)) {
            return AutoscrollType.DYNAMIC;
        }
        if (Intrinsics.e(t, Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_CONTINUOUS.INSTANCE)) {
            return AutoscrollType.CONTINUOUS;
        }
        if (t instanceof Layout.AutoScrollConfig.AutoScrollType.Unrecognized) {
            return AutoscrollType.INVALID;
        }
        p.j();
        return null;
    }
}
