package in.swiggy.android.mxn.feature.dynamicwidget;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.exoplayer2.r;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f58803a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f58804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.utils.video.c f58805d;

    public h(r rVar, Context context, SharedPreferences sharedPreferences) {
        rVar.getClass();
        context.getClass();
        sharedPreferences.getClass();
        this.f58803a = rVar;
        this.b = context;
        this.f58804c = sharedPreferences;
        com.swiggy.android.dw.renderer.view.utils.video.c cVar = new com.swiggy.android.dw.renderer.view.utils.video.c();
        cVar.f25837a = 0L;
        cVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        cVar.f25838c = false;
        cVar.f25839d = false;
        cVar.f25840e = 0;
        this.f58805d = cVar;
    }
}
