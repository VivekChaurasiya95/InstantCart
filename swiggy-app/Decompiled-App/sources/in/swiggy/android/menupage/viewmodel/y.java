package in.swiggy.android.menupage.viewmodel;

import in.swiggy.android.dagger.r1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56953a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y(Object obj, int i2) {
        this.f56953a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f56953a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commons.utils.a aVar = ((z) obj).f56965m;
                if (aVar != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) aVar);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 1:
                z zVar = (z) obj;
                return Integer.valueOf(zVar.c() ? zVar.b().n(in.swiggy.android.commonsui.ui.g.dimen_1dp) : 0);
            case 2:
                z zVar2 = (z) obj;
                in.swiggy.android.commons.utils.contextservice.c cVar = zVar2.f56964l;
                if (cVar != null) {
                    Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
                    return Integer.valueOf(((numZ != null ? numZ.intValue() : 0) + zVar2.b().n(in.swiggy.android.commonsui.ui.g.dimen_155dp)) - zVar2.b().n(in.swiggy.android.commonsui.ui.g.dimen_42dp));
                }
                Intrinsics.l("contextService");
                throw null;
            default:
                return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) obj));
        }
    }
}
