package in.swiggy.android.tejas.feature.locationbased.select.network;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.commons.utils.gson.c gson;

    public f(in.swiggy.android.commons.utils.gson.c cVar) {
        this.gson = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        String strD = this.gson.d(eVar);
        strD.getClass();
        return new d(strD);
    }
}
