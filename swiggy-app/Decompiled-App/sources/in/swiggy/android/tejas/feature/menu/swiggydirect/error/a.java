package in.swiggy.android.tejas.feature.menu.swiggydirect.error;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.api.c {
    @Override // in.swiggy.android.tejas.api.c
    public final boolean shouldCheckForErrors(Object obj) {
        Integer statusCode = ((in.swiggy.android.tejas.commons.api.models.a) obj).getStatusCode();
        return !(statusCode != null && statusCode.intValue() == 0);
    }
}
