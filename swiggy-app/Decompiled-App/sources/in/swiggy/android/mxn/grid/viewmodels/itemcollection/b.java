package in.swiggy.android.mxn.grid.viewmodels.itemcollection;

import android.content.SharedPreferences;
import in.swiggy.android.clusterwidget.g;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mxn.grid.viewmodels.remotelottie.e {
    public final String s2;
    public final g t2;
    public final Lazy u2;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(RemoteLottieEntity remoteLottieEntity, int i2, int i3, int i4, String str, in.swiggy.android.analytics.interfaces.a aVar, k kVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.contextservice.c cVar, int i5, g gVar) {
        BusinessLine businessLine = BusinessLine.Instamart;
        str.getClass();
        aVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        cVar.getClass();
        businessLine.getClass();
        String str2 = "";
        super(remoteLottieEntity, i2, i3, new androidx.compose.animation.graphics.res.e(10), str2, str2, i4, str, aVar, kVar, bVar, sharedPreferences, null, null, cVar, businessLine, 1, 1, null, null, null, null, null, 58757120);
        this.s2 = "https://instamart-media-assets.swiggy.com/InstamartAssets/Android_shadowlayer3.png";
        this.t2 = gVar;
        this.u2 = LazyKt.lazy(new g1(this, str2, kVar, remoteLottieEntity, 4));
    }

    @Override // in.swiggy.android.mxn.grid.viewmodels.remotelottie.e
    public final in.swiggy.android.widget.multisizemxn.item.d Q0() {
        return (in.swiggy.android.widget.multisizemxn.item.d) this.u2.getF87262a();
    }
}
