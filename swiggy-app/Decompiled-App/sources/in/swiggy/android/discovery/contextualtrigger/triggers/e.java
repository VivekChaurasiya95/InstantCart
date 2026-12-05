package in.swiggy.android.discovery.contextualtrigger.triggers;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField f41728a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f41729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f41730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f41731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f41732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f41733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f41734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f41735i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f41736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f41737k;

    public e(Context context) {
        context.getClass();
        this.f41728a = new ObservableField();
        this.b = new ObservableField();
        this.f41729c = new ObservableField(new in.swiggy.android.dash.timeline.list.viewModel.f(29));
        this.f41730d = context.getDrawable(com.bumptech.glide.d.Q());
        this.f41731e = 1;
        this.f41732f = -1;
        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.p;
        in.swiggy.android.dls.cardcontainer.l lVar = in.swiggy.android.dls.cardcontainer.l.b;
        in.swiggy.android.dls.cardcontainer.h hVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
        this.f41733g = new ObservableField(new in.swiggy.android.dls.cardcontainer.a(lVar, fVar, hVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        this.f41734h = new ObservableField(new in.swiggy.android.dls.cardcontainer.a(lVar, in.swiggy.android.dls.cardcontainer.e.f44049l, hVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        this.f41735i = new ObservableBoolean(true);
        this.f41736j = new ObservableInt(Integer.MIN_VALUE);
        this.f41737k = new ObservableInt(0);
    }
}
