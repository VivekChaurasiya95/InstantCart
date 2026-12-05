package in.swiggy.android.nux.loginsignup.ui.username;

import in.swiggy.android.dls.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.databinding.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60855a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f60855a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f60855a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = SignUpFragmentV3.c1;
                return new in.swiggy.android.accounts.fragment.d((SignUpFragmentV3) obj, 6);
            case 1:
                return (y) ((SignUpFragmentV3) obj).t1();
            default:
                f fVar = (f) obj;
                k kVar = fVar.p1;
                if (kVar != null) {
                    fVar.Z.getClass();
                    return Integer.valueOf(kVar.a(g.orange1));
                }
                Intrinsics.l("resourcesService");
                throw null;
        }
    }
}
