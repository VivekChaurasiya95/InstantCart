package in.swiggy.android.tejas.feature.listing.metadata.transformers;

import com.swiggy.gandalf.widgets.v2.Response;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {
    public static RequestContextMetadata a(Response response) {
        response.getClass();
        if (StringsKt.T(response.getRequest_id())) {
            return null;
        }
        return new RequestContextMetadata(response.getRequest_id(), response.getSource(), null, null, 12, null);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((Response) obj);
    }
}
