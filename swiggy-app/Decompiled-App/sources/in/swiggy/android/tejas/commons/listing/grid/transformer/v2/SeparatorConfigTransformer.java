package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/SeparatorConfigTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;", "Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorConfig;", "<init>", "()V", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorStyle;", "getSeparatorStyle", "(Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;)Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorStyle;", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig;)Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorConfig;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SeparatorConfigTransformer implements c {
    private final SeparatorStyle getSeparatorStyle(Layout.SeparatorConfig.SeparatorStyle style) {
        String color = style.getColor();
        float height = style.getHeight();
        Padding padding = style.getPadding();
        float bottom = b.DEFAULT_ASPECT_RATIO;
        float left = padding != null ? padding.getLeft() : 0.0f;
        Padding padding2 = style.getPadding();
        float right = padding2 != null ? padding2.getRight() : 0.0f;
        Padding padding3 = style.getPadding();
        float top = padding3 != null ? padding3.getTop() : 0.0f;
        Padding padding4 = style.getPadding();
        if (padding4 != null) {
            bottom = padding4.getBottom();
        }
        return new SeparatorStyle(color, height, new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom), null, 8, null);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public SeparatorConfig transform(@NotNull Layout.SeparatorConfig t) {
        t.getClass();
        if (Intrinsics.e(t, new Layout.SeparatorConfig(false, null, null, null, null, null, 63, null))) {
            return null;
        }
        boolean is_separator_visible = t.getIs_separator_visible();
        Layout.SeparatorConfig.SeparatorStyle top = t.getTop();
        if (top == null) {
            top = new Layout.SeparatorConfig.SeparatorStyle(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        SeparatorStyle separatorStyle = getSeparatorStyle(top);
        Layout.SeparatorConfig.SeparatorStyle bottom = t.getBottom();
        if (bottom == null) {
            bottom = new Layout.SeparatorConfig.SeparatorStyle(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        SeparatorStyle separatorStyle2 = getSeparatorStyle(bottom);
        Layout.SeparatorConfig.SeparatorStyle left = t.getLeft();
        if (left == null) {
            left = new Layout.SeparatorConfig.SeparatorStyle(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        SeparatorStyle separatorStyle3 = getSeparatorStyle(left);
        Layout.SeparatorConfig.SeparatorStyle right = t.getRight();
        if (right == null) {
            right = new Layout.SeparatorConfig.SeparatorStyle(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        return new SeparatorConfig(is_separator_visible, separatorStyle, separatorStyle2, separatorStyle3, getSeparatorStyle(right));
    }
}
