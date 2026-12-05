package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.listing.grid.model.BlockPosition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ImageInfoLayoutCard.SlaDetails.BlockPosition blockPosition = (ImageInfoLayoutCard.SlaDetails.BlockPosition) obj;
        blockPosition.getClass();
        if (Intrinsics.e(blockPosition, ImageInfoLayoutCard.SlaDetails.BlockPosition.BLOCK_POSITION_BOTTOM_CENTRE.INSTANCE)) {
            return BlockPosition.BOTTOM_CENTER;
        }
        return Intrinsics.e(blockPosition, ImageInfoLayoutCard.SlaDetails.BlockPosition.BLOCK_POSITION_TOP_RIGHT.INSTANCE) ? BlockPosition.TOP_RIGHT : BlockPosition.INVALID;
    }
}
