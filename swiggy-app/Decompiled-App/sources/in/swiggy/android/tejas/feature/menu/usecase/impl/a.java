package in.swiggy.android.tejas.feature.menu.usecase.impl;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final in.swiggy.android.tejas.feature.menu.repository.interfaces.a menuListingRepository;

    public a(in.swiggy.android.tejas.feature.menu.repository.interfaces.a aVar) {
        aVar.getClass();
        this.menuListingRepository = aVar;
    }

    public final Object a(double d2, double d3, Object obj, String str, SuspendLambda suspendLambda) {
        return ((in.swiggy.android.tejas.feature.menu.repository.impl.a) this.menuListingRepository).a(d2, d3, obj, str, suspendLambda);
    }
}
