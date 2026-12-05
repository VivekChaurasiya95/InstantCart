package in.swiggy.android.widget.background.layout.compose.factory;

import com.airbnb.lottie.j;
import com.airbnb.lottie.z;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68983a;
    public final /* synthetic */ AtomicBoolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f68984c;

    public /* synthetic */ b(AtomicBoolean atomicBoolean, m mVar, int i2) {
        this.f68983a = i2;
        this.b = atomicBoolean;
        this.f68984c = mVar;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f68983a;
        AtomicBoolean atomicBoolean = this.b;
        m mVar = this.f68984c;
        switch (i2) {
            case 0:
                j jVar = (j) obj;
                if (atomicBoolean.compareAndSet(false, true) && mVar.x()) {
                    k kVar = Result.b;
                    mVar.resumeWith(Boolean.valueOf(jVar.b() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    break;
                }
                break;
            default:
                if (atomicBoolean.compareAndSet(false, true) && mVar.x()) {
                    k kVar2 = Result.b;
                    mVar.resumeWith(Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
