package in.swiggy.android.accounts.dineoutShell;

import android.content.SharedPreferences;
import androidx.camera.core.imagecapture.k;
import com.facebook.appevents.j;
import in.swiggy.android.accounts.servicelines.s;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.accounts.viewmodel.o;
import in.swiggy.android.accounts.viewmodel.x;
import in.swiggy.android.commoninterfaces.d;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.apiServices.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends m {
    public final in.swiggy.android.accounts.fragmentservices.interfaces.a D3;
    public final f E3;
    public final l F3;
    public final in.swiggy.android.analytics_sdk.a G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(SharedPreferences sharedPreferences, k kVar, dagger.a aVar, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2, in.swiggy.android.accounts.servicelines.responsehandler.a aVar3, in.swiggy.android.analytics.interfaces.a aVar4, in.swiggy.android.analytics_sdk.a aVar5, d dVar, l lVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar6, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.repositories.nps.service.a aVar7, f fVar, in.swiggy.android.tejas.feature.referral.a aVar8, io.reactivex.processors.a aVar9) {
        super(aVar2, fVar, aVar7, lVar, sharedPreferences, kVar2, aVar6, kVar, aVar8, aVar5, iFeatureFlags, aVar4, aVar3, bVar, aVar, dVar);
        aVar2.getClass();
        fVar.getClass();
        aVar7.getClass();
        lVar.getClass();
        sharedPreferences.getClass();
        kVar2.getClass();
        aVar6.getClass();
        aVar9.getClass();
        aVar5.getClass();
        bVar2.getClass();
        iFeatureFlags.getClass();
        aVar4.getClass();
        aVar3.getClass();
        bVar.getClass();
        aVar.getClass();
        dVar.getClass();
        this.D3 = aVar2;
        this.E3 = fVar;
        this.F3 = lVar;
        this.G3 = aVar5;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final x F4() {
        a aVar = new a(this, 0);
        x xVar = new x();
        xVar.v = aVar;
        return xVar;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final l N4() {
        return this.F3;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void Q4(ArrayList arrayList, boolean z) {
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean T4(String str) {
        return j.C(str != null ? Boolean.valueOf(StringsKt.K(str, "swiggy://minis", false)) : null);
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean W4() {
        return false;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final boolean X4() {
        return false;
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final void v4() {
        this.q3 = null;
        y4();
        ArrayList arrayList = this.o3;
        arrayList.clear();
        arrayList.add(new in.swiggy.android.accounts.servicelines.f(new DineoutShellAccountFragmentViewModel$addServiceLines$1(1, this, b.class, "setUserSelectedServiceLine", "setUserSelectedServiceLine(Lin/swiggy/android/accounts/servicelines/ServiceLineProvider;)V", 0), f4(), this.E3, this.D3, this.P));
        dagger.b bVar = this.U;
        if (bVar == null) {
            Intrinsics.l("serviceLineProviderMemberInjector");
            throw null;
        }
        bVar.injectMembers(arrayList.get(0));
        ((s) arrayList.get(0)).l(this.k3);
        this.p3 = 0;
        o oVar = this.p0;
        List list = oVar.v;
        EmptyList emptyList = EmptyList.f87280a;
        this.p0 = new o(list, emptyList, emptyList, emptyList, oVar.z, oVar.A, this.C2);
        p5();
        Object obj = arrayList.get(0);
        obj.getClass();
        s sVar = (s) obj;
        this.r3 = sVar;
        y5(sVar);
        this.w2 = System.currentTimeMillis();
    }
}
