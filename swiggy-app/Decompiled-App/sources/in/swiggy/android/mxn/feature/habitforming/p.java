package in.swiggy.android.mxn.feature.habitforming;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.DiscoverMilestone;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.DiscoverMilestonesWidget;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoverMilestone f58924a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f58925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f58927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DiscoverMilestonesWidget f58928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f58929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f58930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f58931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f58932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f58933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f58934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f58935m;
    public final in.swiggy.android.menupage.service.a n;
    public final o o;
    public final ObservableField p;

    public p(DiscoverMilestone discoverMilestone, b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        String name;
        discoverMilestone.getClass();
        this.f58924a = discoverMilestone;
        this.b = bVar;
        this.f58925c = kVar;
        this.f58926d = com.bumptech.glide.d.Q();
        this.f58928f = bVar.f58881e.a();
        this.f58929g = LazyKt.lazy(new o(this, 0));
        q.a(p.class);
        if (kotlin.jvm.internal.f.class.isAnonymousClass()) {
            name = kotlin.jvm.internal.f.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = kotlin.jvm.internal.f.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        this.f58930h = name;
        this.f58932j = new ObservableBoolean(false);
        this.f58933k = in.swiggy.android.commons.utils.contextservice.c.j(cVar, discoverMilestone.getAnimationInfo().getLottie());
        this.f58934l = in.swiggy.android.commons.utils.contextservice.c.j(cVar, discoverMilestone.getAnimationInfo().getUnlockedLottie());
        this.f58935m = new ObservableField(new Pair(Boolean.FALSE, Boolean.TRUE));
        this.n = new in.swiggy.android.menupage.service.a(this, 9);
        this.o = new o(this, 1);
        this.p = new ObservableField(0);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
