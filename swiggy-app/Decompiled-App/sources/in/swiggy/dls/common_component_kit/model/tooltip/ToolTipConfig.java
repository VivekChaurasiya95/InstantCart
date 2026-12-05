package in.swiggy.dls.common_component_kit.model.tooltip;

import android.graphics.RectF;
import android.os.Parcelable;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lin/swiggy/dls/common_component_kit/model/tooltip/ToolTipConfig;", "Landroid/os/Parcelable;", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ToolTipConfig extends Parcelable {
    boolean C0();

    Boolean E();

    Boolean F0();

    default CornerRadius H() {
        return null;
    }

    Float I();

    Integer M();

    Float X0();

    default TooltipChromeConfig d() {
        return null;
    }

    float getHeight();

    RectF getOffset();

    float getWidth();

    Integer u0();
}
