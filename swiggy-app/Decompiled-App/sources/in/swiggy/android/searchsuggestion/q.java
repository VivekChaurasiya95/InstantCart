package in.swiggy.android.searchsuggestion;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64211a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i2) {
        this.f64211a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f64211a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((t) obj).U0().f(in.swiggy.dls.im.componentkit.c.instamart_placeholder);
            default:
                in.swiggy.android.mvvm.services.k kVar = ((y) obj).f64220d;
                if (kVar != null) {
                    return kVar.f(com.bumptech.glide.d.Q());
                }
                Intrinsics.l("resourcesService");
                throw null;
        }
    }
}
