package in.swiggy.android.tejas.api;

/* JADX INFO: loaded from: classes.dex */
public class d implements c {
    @Override // in.swiggy.android.tejas.api.c
    public final boolean shouldCheckForErrors(Object obj) {
        return ((in.swiggy.android.tejas.commons.api.models.b) obj).getStatusCode().intValue() != 0;
    }
}
