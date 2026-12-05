package in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo;

import com.swiggy.presentation.food.v2.Sequence;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RecordDataSequence;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Sequence sequence = (Sequence) obj;
        sequence.getClass();
        if (Intrinsics.e(sequence, new Sequence(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null))) {
            return null;
        }
        return new RecordDataSequence(sequence.getName(), sequence.getRatio());
    }
}
