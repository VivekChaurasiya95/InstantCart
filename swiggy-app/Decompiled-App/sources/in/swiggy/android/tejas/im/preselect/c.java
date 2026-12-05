package in.swiggy.android.tejas.im.preselect;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements a {

    @NotNull
    private final IPreSelectApi api;

    public c(IPreSelectApi iPreSelectApi) {
        this.api = iPreSelectApi;
    }

    public final Object a(d dVar, kotlin.coroutines.d dVar2) {
        return this.api.preSelect(dVar, dVar2);
    }
}
