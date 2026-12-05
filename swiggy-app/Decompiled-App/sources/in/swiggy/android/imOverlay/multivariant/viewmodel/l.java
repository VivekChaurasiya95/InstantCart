package in.swiggy.android.imOverlay.multivariant.viewmodel;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.imCart.y;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52625a;
    public final /* synthetic */ m b;

    public /* synthetic */ l(m mVar, int i2) {
        this.f52625a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f52625a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                dagger.a aVar = mVar.B;
                if (aVar == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                return Boolean.valueOf(org.slf4j.helpers.g.p((IFeatureFlags) obj));
            case 1:
                return Integer.valueOf(((in.swiggy.android.mvvm.services.k) mVar.u().get()).n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            case 2:
                dagger.a aVar2 = mVar.x;
                if (aVar2 == null) {
                    Intrinsics.l("imCart");
                    throw null;
                }
                Object obj2 = aVar2.get();
                obj2.getClass();
                y yVar = (y) obj2;
                dagger.a aVar3 = mVar.y;
                if (aVar3 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) aVar3.get();
                dagger.a aVar4 = mVar.C;
                if (aVar4 == null) {
                    Intrinsics.l("lynxSharedPreferences");
                    throw null;
                }
                Object obj3 = aVar4.get();
                obj3.getClass();
                return new in.swiggy.android.imCart.listeners.j(yVar, kVar, (SharedPreferences) obj3);
            case 3:
                dagger.a aVar5 = mVar.s;
                if (aVar5 == null) {
                    Intrinsics.l("gridWidgetViewProviderV2");
                    throw null;
                }
                k kVar2 = new k((HashMap) ((in.swiggy.android.mxn.grid.nativemxn.j) aVar5.get()).f59465h.getF87262a());
                kVar2.c(mVar.q());
                return kVar2;
            default:
                return mVar.b;
        }
    }
}
