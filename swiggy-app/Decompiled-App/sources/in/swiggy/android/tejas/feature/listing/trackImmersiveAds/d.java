package in.swiggy.android.tejas.feature.listing.trackImmersiveAds;

import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    public d(e eVar) {
        this.transformer = eVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MediaInfoLayoutCard mediaInfoLayoutCard = (MediaInfoLayoutCard) obj;
        mediaInfoLayoutCard.getClass();
        f fVar = (f) this.transformer.transform(mediaInfoLayoutCard);
        if (fVar != null) {
            return new in.swiggy.android.tejas.feature.listing.rdg.model.c(fVar);
        }
        return null;
    }
}
