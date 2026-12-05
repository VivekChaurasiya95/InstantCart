package in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites;

import com.swiggy.presentation.food.v2.LayoutAlignment;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"name", "", "Lcom/swiggy/presentation/food/v2/LayoutAlignment;", "getName", "(Lcom/swiggy/presentation/food/v2/LayoutAlignment;)Ljava/lang/String;", "tejas"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WidgetV2StyleTransformerKt {
    @NotNull
    public static final String getName(@NotNull LayoutAlignment layoutAlignment) {
        layoutAlignment.getClass();
        return layoutAlignment instanceof LayoutAlignment.Unrecognized ? "UNRECOGNIZED" : layoutAlignment.toString();
    }
}
