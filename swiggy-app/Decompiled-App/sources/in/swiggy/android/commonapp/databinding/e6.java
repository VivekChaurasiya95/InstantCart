package in.swiggy.android.commonapp.databinding;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class e6 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31320a;
    public in.swiggy.android.feature.rating.sampling.viewmodel.c b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f31320a) {
            case 0:
                in.swiggy.android.feature.rating.sampling.viewmodel.c cVar = this.b;
                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar = cVar.f49963e;
                String str = cVar.z;
                String str2 = cVar.A;
                aVar.getClass();
                str.getClass();
                str2.getClass();
                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a.b(aVar, "come-back-later-cta", null, 14);
                cVar.S3();
                cVar.w.setValue(new in.swiggy.android.commons.utils.l(Boolean.TRUE));
                break;
            default:
                this.b.Z3();
                break;
        }
        return null;
    }
}
