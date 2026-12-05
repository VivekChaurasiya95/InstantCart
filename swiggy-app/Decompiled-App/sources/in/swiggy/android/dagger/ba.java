package in.swiggy.android.dagger;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes4.dex */
public final class ba implements in.swiggy.android.widget.compose.kit.q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39376a = 1;
    public final Object b;

    public ba(dagger.a aVar) {
        aVar.getClass();
        this.b = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.q0
    public final Map b() {
        int i2 = this.f39376a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return kotlin.collections.o0.b(new Pair(in.swiggy.android.compose.search.result.filters.f.class, new in.swiggy.android.compose.search.result.filters.e((in.swiggy.android.compose.search.result.filters.a) obj)));
            default:
                Object obj2 = ((dagger.a) obj).get();
                obj2.getClass();
                return kotlin.collections.o0.b(new Pair(in.swiggy.android.widget.stacked.widget.compose.kit.q.class, new in.swiggy.android.widget.masthead.compose.a((in.swiggy.android.widget.compose.factory.a) obj2, 1)));
        }
    }

    public ba(in.swiggy.android.compose.search.result.filters.a aVar) {
        this.b = aVar;
    }
}
