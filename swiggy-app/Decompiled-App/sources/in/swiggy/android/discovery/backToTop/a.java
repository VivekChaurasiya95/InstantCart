package in.swiggy.android.discovery.backToTop;

import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dash.timeline.list.viewModel.f;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f41633a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f41634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f41635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f41636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dinersone.ui.scenes.a f41637f;

    public a(k kVar) {
        kVar.getClass();
        float fS = kVar.s(g.dimen_2dp);
        this.f41633a = fS;
        this.b = kVar.s(g.dimen_12dp);
        this.f41634c = new ObservableField(Float.valueOf(fS));
        this.f41635d = new ObservableField(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.f41636e = LazyKt.lazy(new f(26));
        this.f41637f = new in.swiggy.android.dinersone.ui.scenes.a(this, 1);
    }

    public final in.swiggy.android.dinersone.ui.scenes.a a() {
        return this.f41637f;
    }
}
