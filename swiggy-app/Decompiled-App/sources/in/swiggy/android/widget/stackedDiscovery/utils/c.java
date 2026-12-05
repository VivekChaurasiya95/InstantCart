package in.swiggy.android.widget.stackedDiscovery.utils;

import in.swiggy.android.commons.utils.p;
import in.swiggy.android.mxn.grid.nativemxn.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f78595a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f78596c;

    public c(j jVar) {
        jVar.getClass();
        this.f78595a = jVar;
        b bVar = new b(0);
        Lazy lazy = p.f32020a;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt.lazy(lazyThreadSafetyMode, (Function0) bVar);
        this.f78596c = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.widget.instamart.item.component.reels.b(this, 20));
    }
}
