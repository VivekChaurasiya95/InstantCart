package in.swiggy.android.utils;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f67997a = new ArrayList();

    public static final void a() {
        io.reactivex.j jVarOfType = in.swiggy.android.commons.rxjava.d.f31917a.ofType(in.swiggy.android.tejas.feature.listing.grid.c.class);
        jVarOfType.getClass();
        final in.swiggy.android.tejas.feature.tracking.a aVar = new in.swiggy.android.tejas.feature.tracking.a(18);
        jVarOfType.subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.android.utils.a0
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                aVar.invoke(obj);
            }
        });
    }
}
