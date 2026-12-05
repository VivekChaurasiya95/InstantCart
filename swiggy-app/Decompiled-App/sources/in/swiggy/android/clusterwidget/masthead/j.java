package in.swiggy.android.clusterwidget.masthead;

import com.airbnb.lottie.z;
import kotlin.Result;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f31267a;
    public final /* synthetic */ in.swiggy.android.mndutils.datamodel.f b;

    public j(m mVar, in.swiggy.android.mndutils.datamodel.f fVar) {
        this.f31267a = mVar;
        this.b = fVar;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
        float fB = jVar != null ? jVar.b() : 0.0f;
        m mVar = this.f31267a;
        if (mVar.x()) {
            kotlin.k kVar = Result.b;
            mVar.resumeWith(new f(fB > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.b.f57120a));
        }
    }
}
