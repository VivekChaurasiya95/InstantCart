package in.swiggy.android.widget.instamart.item.grid.viewModel;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class g2 implements dagger.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f74211a;

    public g2(h2 h2Var) {
        this.f74211a = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new d2(h2Var, 1));
    }

    @Override // dagger.a
    public final Object get() {
        Object f87262a = this.f74211a.getF87262a();
        f87262a.getClass();
        return (in.swiggy.android.widget.instamart.item.kit.helpers.l) f87262a;
    }
}
