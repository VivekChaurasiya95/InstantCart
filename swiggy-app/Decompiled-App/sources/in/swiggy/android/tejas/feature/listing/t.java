package in.swiggy.android.tejas.feature.listing;

import com.swiggy.gandalf.widgets.v2.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final s Companion = new s(0);

    @NotNull
    public static final String TAG = "ListingTransformer";

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c listingTransformer;

    public t(o oVar) {
        this.listingTransformer = oVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Response response = (Response) obj;
        response.getClass();
        l lVar = (l) this.listingTransformer.transform(response);
        if (lVar != null) {
            return new m(lVar, response);
        }
        return null;
    }
}
