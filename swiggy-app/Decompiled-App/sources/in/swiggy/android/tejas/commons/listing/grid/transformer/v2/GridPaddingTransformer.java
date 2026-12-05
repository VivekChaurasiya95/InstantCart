package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridPaddingTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Padding;)Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridPaddingTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public Padding transform(com.swiggy.gandalf.widgets.v2.Padding t) {
        if (t == null) {
            return null;
        }
        if (t.equals(new com.swiggy.gandalf.widgets.v2.Padding(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null))) {
            return null;
        }
        return new Padding(t.getLeft(), t.getTop(), t.getRight(), t.getBottom());
    }
}
