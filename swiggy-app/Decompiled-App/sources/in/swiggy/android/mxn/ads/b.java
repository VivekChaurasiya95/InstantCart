package in.swiggy.android.mxn.ads;

import com.google.android.gms.ads.l;
import in.swiggy.android.commons.utils.w;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends com.google.android.gms.ads.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f58263a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f58264c;

    public b(Ref$ObjectRef ref$ObjectRef, c cVar, String str) {
        this.f58263a = ref$ObjectRef;
        this.b = cVar;
        this.f58264c = str;
    }

    @Override // com.google.android.gms.ads.b
    public final void a() {
        c cVar = this.b;
        n.w(cVar.f58270g, null, null, new GoogleAdsManagerV2$loadNativeAdForUnit$2$adLoader$2$onAdClicked$1(cVar, this.f58264c, null), 3);
    }

    @Override // com.google.android.gms.ads.b
    public final void c(l lVar) {
        int i2 = lVar.f20018a;
        kotlinx.coroutines.l lVar2 = (kotlinx.coroutines.l) this.f58263a.f87429a;
        if (lVar2 == null) {
            return;
        }
        com.google.android.play.core.appupdate.internal.l lVarF = lVar2.f(null);
        if (lVarF != null) {
            lVar2.o(lVarF);
        }
        Integer numValueOf = Integer.valueOf(i2);
        c cVar = this.b;
        String str = this.f58264c;
        c.b(cVar, false, numValueOf, str);
        String str2 = lVar.b;
        StringBuilder sbR = androidx.activity.a.r(i2, "unable to fetch Ads ", str, " error -> ", " ");
        sbR.append(str2);
        w.e("GoogleAdsManagerV2", sbR.toString());
    }
}
