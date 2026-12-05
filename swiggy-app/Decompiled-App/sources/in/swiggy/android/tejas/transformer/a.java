package in.swiggy.android.tejas.transformer;

import in.swiggy.android.tejas.api.SwiggyGenericErrorException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) obj;
        bVar.getClass();
        SwiggyGenericErrorException swiggyGenericErrorException = new SwiggyGenericErrorException(new androidx.core.util.b(bVar.getStatusTitle(), bVar.getStatusMessage()));
        Integer statusCode = bVar.getStatusCode();
        if (statusCode != null) {
            swiggyGenericErrorException.b(statusCode.intValue());
        }
        return swiggyGenericErrorException;
    }
}
