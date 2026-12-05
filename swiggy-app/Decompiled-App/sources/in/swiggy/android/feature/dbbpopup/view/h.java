package in.swiggy.android.feature.dbbpopup.view;

import android.content.Context;
import android.graphics.Paint;
import in.swiggy.android.feature.dbbpopup.datamodel.j;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f48416a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f48417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f48418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f48419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f48420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f48421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f48422h;

    public h(Context context) {
        context.getClass();
        this.f48416a = context.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_9dp);
        this.b = context.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_2dp);
        this.f48417c = new Paint(1);
        this.f48421g = new j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f48422h = -1.0f;
    }
}
