package in.swiggy.android.tejas.feature.statusupdate;

import in.swiggy.android.tejas.c;
import io.reactivex.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final c dashAPI;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    public a(c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar2.getClass();
        this.dashAPI = cVar;
        this.transformer = cVar2;
    }

    public final d a(String str, in.swiggy.android.tejas.feature.statusupdate.model.a aVar) {
        return this.dashAPI.c(str, aVar);
    }
}
