package in.swiggy.android.widget.background.layout.compose.factory;

import in.swiggy.android.widget.background.layout.compose.kit.m;
import in.swiggy.android.widget.compose.kit.q0;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f69009a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    public i(dagger.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        aVar.getClass();
        cVar.getClass();
        this.f69009a = aVar;
        this.b = cVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.q0
    public final Map b() {
        return o0.b(new Pair(m.class, new in.swiggy.android.widget.background.layout.compose.f(new BackgroundLayoutRendererFactory$create$1(0, this.f69009a, dagger.a.class, "get", "get()Ljava/lang/Object;", 0), new in.swiggy.android.dogallery.ui.gallery.tab.a(this, 14))));
    }
}
