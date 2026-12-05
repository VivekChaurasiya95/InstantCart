package in.swiggy.android.tejas.commons.feature.container.transformers;

import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/container/transformers/ContainerStyleTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;)Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContainerStyleTransformer implements c {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ContainerStyle transform(@NotNull Layout.ContainerStyle t) {
        List listE0;
        List<String> colours;
        t.getClass();
        Padding container_padding = t.getContainer_padding();
        if (container_padding == null) {
            container_padding = new Padding(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(container_padding.getLeft(), container_padding.getTop(), container_padding.getRight(), container_padding.getBottom());
        Layout.CornerRadius container_corner_radius = t.getContainer_corner_radius();
        if (container_corner_radius == null) {
            container_corner_radius = new Layout.CornerRadius(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        CornerRadius cornerRadius = new CornerRadius(container_corner_radius.getTop_left(), container_corner_radius.getTop_right(), container_corner_radius.getBottom_left(), container_corner_radius.getBottom_right());
        GradientStyle container_background_gradient = t.getContainer_background_gradient();
        if (container_background_gradient == null || (colours = container_background_gradient.getColours()) == null || (listE0 = CollectionsKt.E0(colours)) == null) {
            listE0 = EmptyList.f87280a;
        }
        List list = listE0;
        GradientStyle container_background_gradient2 = t.getContainer_background_gradient();
        return new ContainerStyle(padding, t.getContainer_color(), cornerRadius, new in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle(list, container_background_gradient2 != null ? container_background_gradient2.getGradient_angle() : 0, null, 0, 0, 28, null), null, null, null, 0 == true ? 1 : 0, null, 496, null);
    }
}
