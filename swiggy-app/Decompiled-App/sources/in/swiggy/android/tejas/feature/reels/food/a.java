package in.swiggy.android.tejas.feature.reels.food;

import com.swiggy.presentation.food.v2.Bytes;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.feature.reels.d;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c foodReelsTransformer;

    public a(b bVar) {
        this.foodReelsTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Bytes bytes = (Bytes) obj;
        bytes.getClass();
        d dVar = (d) this.foodReelsTransformer.transform(bytes);
        if (dVar != null) {
            return new ReelListingEntity(dVar);
        }
        return null;
    }
}
