package in.swiggy.android.tejas.commons.feature.reels;

import com.swiggy.gandalf.widgets.v2.Bytes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c reelsTransformer;

    public b(c cVar) {
        this.reelsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Bytes bytes = (Bytes) obj;
        bytes.getClass();
        d dVar = (d) this.reelsTransformer.transform(bytes);
        if (dVar != null) {
            return new ReelListingEntity(dVar);
        }
        return null;
    }
}
