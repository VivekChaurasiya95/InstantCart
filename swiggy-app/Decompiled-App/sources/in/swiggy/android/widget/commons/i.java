package in.swiggy.android.widget.commons;

import android.content.Context;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.view.filtergroup.s;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SeparatorStyle f69581a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f69582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f69583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f69584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f69585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f69586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f69587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f69588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f69589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f69590k;

    public i(SeparatorStyle separatorStyle, in.swiggy.android.commons.utils.contextservice.c cVar) {
        Padding padding;
        Padding padding2;
        Padding padding3;
        Padding padding4;
        String color;
        cVar.getClass();
        this.f69581a = separatorStyle;
        this.b = cVar;
        float right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f69582c = (separatorStyle != null ? separatorStyle.getHeight() : 0.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f69583d = com.facebook.appevents.internal.e.Q((separatorStyle == null || (color = separatorStyle.getColor()) == null) ? "" : color, 0);
        float height = separatorStyle != null ? separatorStyle.getHeight() : 0.0f;
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        ObservableInt observableInt = new ObservableInt(com.google.android.play.core.appupdate.b.Q(height, context));
        this.f69584e = observableInt;
        float fQ = com.google.android.play.core.appupdate.b.Q((separatorStyle == null || (padding4 = separatorStyle.getPadding()) == null) ? 0.0f : padding4.getTop(), context);
        this.f69585f = fQ;
        float fQ2 = com.google.android.play.core.appupdate.b.Q((separatorStyle == null || (padding3 = separatorStyle.getPadding()) == null) ? 0.0f : padding3.getBottom(), context);
        this.f69586g = fQ2;
        this.f69587h = com.google.android.play.core.appupdate.b.Q((separatorStyle == null || (padding2 = separatorStyle.getPadding()) == null) ? 0.0f : padding2.getLeft(), context);
        if (separatorStyle != null && (padding = separatorStyle.getPadding()) != null) {
            right = padding.getRight();
        }
        this.f69588i = com.google.android.play.core.appupdate.b.Q(right, context);
        this.f69589j = (int) (observableInt.b + fQ + fQ2);
        this.f69590k = LazyKt.lazy(new s(this, 11));
    }
}
