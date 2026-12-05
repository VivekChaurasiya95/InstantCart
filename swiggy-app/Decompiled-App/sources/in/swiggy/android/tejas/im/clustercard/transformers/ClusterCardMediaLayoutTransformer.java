package in.swiggy.android.tejas.im.clustercard.transformers;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.DynamicCreativeInfoCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/im/clustercard/transformers/ClusterCardMediaLayoutTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridMediaSection;", "Lcom/swiggy/gandalf/widgets/v2/DynamicCreativeInfoCard;", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;", "dynamicCreativeConfigTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;)Lin/swiggy/android/tejas/commons/listing/grid/model/GridMediaSection;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClusterCardMediaLayoutTransformer implements c {

    @NotNull
    private static final Dimension DEFAULT_DIMENSION;

    @NotNull
    private static final ItemStyle DEFAULT_ITEM_STYLE;

    @NotNull
    private final c dynamicCreativeConfigTransformer;

    static {
        Dimension dimension = new Dimension(DimensionType.TYPE_INVALID, b.DEFAULT_ASPECT_RATIO, DimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID);
        DEFAULT_DIMENSION = dimension;
        DEFAULT_ITEM_STYLE = new ItemStyle(dimension, dimension, null, null, null, null, 60, null);
    }

    public ClusterCardMediaLayoutTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.dynamicCreativeConfigTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public GridMediaSection transform(@NotNull MediaInfoLayoutCard t) {
        DynamicCreativeConfig dynamicCreativeConfig;
        t.getClass();
        if (Intrinsics.e(t, new MediaInfoLayoutCard(null, null, null, null, 0, null, 0, null, 255, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = t.getInfo().iterator();
        while (it.hasNext()) {
            DynamicCreativeInfoCard dynamicCreativeInfoCard = (DynamicCreativeInfoCard) ((AnyMessage) it.next()).unpackOrNull(DynamicCreativeInfoCard.ADAPTER);
            if (dynamicCreativeInfoCard != null && (dynamicCreativeConfig = (DynamicCreativeConfig) this.dynamicCreativeConfigTransformer.transform(dynamicCreativeInfoCard)) != null) {
                arrayList.add(dynamicCreativeConfig);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new GridMediaSection(arrayList, DEFAULT_ITEM_STYLE);
    }
}
