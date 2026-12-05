package in.swiggy.android.widget.instamart.item.grid.viewModel;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements dagger.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f74171a;

    public c(d dVar) {
        this.f74171a = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new a(dVar, 6));
    }

    @Override // dagger.a
    public final Object get() {
        Object f87262a = this.f74171a.getF87262a();
        f87262a.getClass();
        return (in.swiggy.android.widget.instamart.item.kit.helpers.d) f87262a;
    }
}
