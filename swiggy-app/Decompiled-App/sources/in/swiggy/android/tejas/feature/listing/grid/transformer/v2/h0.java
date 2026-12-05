package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.listing.grid.model.BlockPosition;
import in.swiggy.android.tejas.commons.listing.grid.model.SlaDetails;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c blockPositionTransformer;

    public h0(b bVar) {
        this.blockPositionTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ImageInfoLayoutCard.SlaDetails slaDetails = (ImageInfoLayoutCard.SlaDetails) obj;
        slaDetails.getClass();
        String text_string = slaDetails.getText_string();
        if (text_string == null || text_string.length() == 0) {
            return null;
        }
        BlockPosition blockPosition = (BlockPosition) this.blockPositionTransformer.transform(slaDetails.getBlock_position());
        if (blockPosition == null) {
            blockPosition = BlockPosition.INVALID;
        }
        return new SlaDetails(blockPosition, slaDetails.getBackground_colour(), slaDetails.getText_colour(), slaDetails.getText_string());
    }
}
