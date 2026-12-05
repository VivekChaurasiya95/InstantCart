package in.swiggy.android.instamart_widgets.featuredproducts;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.featuredproducts.c f54552a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f54553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f54554d;

    public i(in.swiggy.android.tejas.im.featuredproducts.c cVar, boolean z, HashMap map) {
        cVar.getClass();
        map.getClass();
        this.f54552a = cVar;
        this.b = z;
        this.f54553c = map;
        this.f54554d = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 27));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Iterator it = ((List) this.f54554d.getF87262a()).iterator();
        while (it.hasNext()) {
            ((o) it.next()).getClass();
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        Iterator it = ((List) this.f54554d.getF87262a()).iterator();
        while (it.hasNext()) {
            ((o) it.next()).getClass();
        }
    }
}
