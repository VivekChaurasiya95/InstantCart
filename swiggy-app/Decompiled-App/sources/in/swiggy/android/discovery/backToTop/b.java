package in.swiggy.android.discovery.backToTop;

import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dash.timeline.list.viewModel.f;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f41638a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f41639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f41640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f41641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f41642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dinersone.ui.scenes.a f41643g;

    public b(k kVar) {
        kVar.getClass();
        float fS = kVar.s(g.dimen_2dp);
        this.f41638a = fS;
        this.b = kVar.s(g.dimen_12dp);
        this.f41639c = new ObservableField(Float.valueOf(fS));
        this.f41640d = kVar.s(g.dimen_30dp);
        this.f41641e = new ObservableField(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.f41642f = LazyKt.lazy(new f(27));
        this.f41643g = new in.swiggy.android.dinersone.ui.scenes.a(this, 2);
    }

    public final in.swiggy.android.dinersone.ui.scenes.a a() {
        return this.f41643g;
    }
}
