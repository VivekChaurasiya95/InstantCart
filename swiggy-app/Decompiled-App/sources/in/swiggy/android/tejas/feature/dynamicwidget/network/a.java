package in.swiggy.android.tejas.feature.dynamicwidget.network;

import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final in.swiggy.android.tejas.feature.dynamicwidget.network.api.a providerApi;

    public a(in.swiggy.android.tejas.feature.dynamicwidget.network.api.a aVar) {
        this.providerApi = aVar;
    }

    public final g a(String str) {
        str.getClass();
        return this.providerApi.a(str);
    }
}
