package in.swiggy.android.mxn.grid.viewmodels;

import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyFeatureConfig$Surface;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59678a;
    public final /* synthetic */ q b;

    public /* synthetic */ p(q qVar, int i2) {
        this.f59678a = i2;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i2 = this.f59678a;
        q qVar = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(((in.swiggy.android.mxn.feature.home.video.b) qVar.E.getF87262a()).a(MediaIntent.AUTOMATIC).f61921a);
            case 1:
                return Boolean.valueOf(((in.swiggy.android.mxn.feature.home.video.b) qVar.E.getF87262a()).a(MediaIntent.USER_INITIATED).f61921a);
            case 2:
                return new in.swiggy.android.mxn.feature.home.video.b(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(qVar.z).a(VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME)), qVar.o);
            case 3:
                GridMediaSection gridMediaSection = qVar.f59679e;
                if (gridMediaSection.getInfo().isEmpty()) {
                    z = false;
                } else {
                    List<Object> info = gridMediaSection.getInfo();
                    if (!(info instanceof Collection) || !info.isEmpty()) {
                        Iterator<T> it = info.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!(it.next() instanceof DynamicBannerEntity)) {
                                    z = false;
                                }
                            }
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str = qVar.r;
                String str2 = qVar.f59680f;
                aVar.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, str2);
        }
    }
}
