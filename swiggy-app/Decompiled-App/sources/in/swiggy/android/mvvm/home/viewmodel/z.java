package in.swiggy.android.mvvm.home.viewmodel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.mvvm.home.d1;
import in.swiggy.android.mvvm.home.x0;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57869a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z(Object obj, int i2) {
        this.f57869a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        d1 d1VarR4;
        int i2 = this.f57869a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new ObservableInt(((c0) obj).h4());
            case 1:
                in.swiggy.android.discovery.viewmodels.i iVarW3 = ((c0) obj).W3(BusinessLine.Events);
                iVarW3.x("Do-Event-Home");
                return iVarW3;
            case 2:
                in.swiggy.android.discovery.viewmodels.i iVarW4 = ((c0) obj).W3(BusinessLine.Gifting);
                iVarW4.x("gifting-hp");
                return iVarW4;
            case 3:
                return new ObservableInt(((c0) obj).a4());
            case 4:
                c0 c0Var = (c0) obj;
                c0Var.B.b();
                c0Var.p.f(0);
                c0Var.s.f(1.0f);
                c0Var.r.f(1.0f);
                c0Var.u.f(0);
                return Unit.f87273a;
            case 5:
                c0 c0Var2 = (c0) obj;
                c0Var2.S3().n = true;
                c0Var2.f57824h.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mvvm.home.e(c0Var2.i4())));
                return Unit.f87273a;
            case 6:
                String str = ((c0) obj).S3().E;
                int iHashCode = str.hashCode();
                if (iHashCode == -1910162254) {
                    return !str.equals(VoucherItemKt.DINEOUT) ? "food-page" : "DO-Home";
                }
                if (iHashCode == -1479306223) {
                    return !str.equals(OrderInfo.JOB_TYPE_INSTAMART) ? "food-page" : "store-menu-instamart";
                }
                if (iHashCode != 2163806) {
                    return "food-page";
                }
                str.equals("FOOD");
                return "food-page";
            case 7:
                c0 c0Var3 = (c0) obj;
                dagger.a aVar = c0Var3.f57820d;
                dagger.a aVarY3 = c0Var3.Y3();
                IFeatureFlags iFeatureFlags = c0Var3.c0;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                SharedPreferences sharedPreferences = c0Var3.Y;
                if (sharedPreferences == null) {
                    Intrinsics.l("mSharedPreferences");
                    throw null;
                }
                in.swiggy.android.mvvm.services.k kVarZ3 = c0Var3.Z3();
                in.swiggy.android.commons.utils.contextservice.c cVar = c0Var3.Z;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                in.swiggy.android.discovery.category.c cVar2 = new in.swiggy.android.discovery.category.c(aVar, aVarY3, iFeatureFlags, sharedPreferences, kVarZ3, cVar, new h(c0Var3, 2), c0Var3.f57823g, c0Var3.f57824h);
                ObservableBoolean observableBoolean = c0Var3.e2;
                observableBoolean.getClass();
                cVar2.A = observableBoolean;
                return cVar2;
            case 8:
                c0 c0Var4 = (c0) obj;
                dagger.a aVar2 = c0Var4.f57820d;
                dagger.a aVarY4 = c0Var4.Y3();
                IFeatureFlags iFeatureFlags2 = c0Var4.c0;
                if (iFeatureFlags2 == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                SharedPreferences sharedPreferences2 = c0Var4.Y;
                if (sharedPreferences2 == null) {
                    Intrinsics.l("mSharedPreferences");
                    throw null;
                }
                in.swiggy.android.mvvm.services.k kVarZ4 = c0Var4.Z3();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = c0Var4.Z;
                if (cVar3 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                z zVar = new z(c0Var4, 4);
                in.swiggy.android.deeplink.interfaces.b bVar = c0Var4.f57823g;
                MutableLiveData mutableLiveData = c0Var4.f57824h;
                z zVar2 = new z(c0Var4, 5);
                ObservableInt observableInt = (ObservableInt) c0Var4.d2.getF87262a();
                z zVar3 = new z(c0Var4, 6);
                in.swiggy.android.feature.featureFlags.v2.constants.d dVar = new in.swiggy.android.feature.featureFlags.v2.constants.d(25);
                in.swiggy.android.feature.featureFlags.v2.constants.d dVar2 = new in.swiggy.android.feature.featureFlags.v2.constants.d(26);
                a0 a0Var = new a0(c0Var4, 0);
                j jVar = new j(c0Var4, 1);
                Object obj2 = c0Var4.f57825i.get();
                obj2.getClass();
                in.swiggy.android.discovery.category.h hVar = new in.swiggy.android.discovery.category.h(aVar2, aVarY4, iFeatureFlags2, sharedPreferences2, kVarZ4, cVar3, zVar, bVar, mutableLiveData, zVar2, observableInt, zVar3, dVar, dVar2, a0Var, jVar, (in.swiggy.android.deeplink.interfaces.a) obj2);
                ObservableBoolean observableBoolean2 = c0Var4.e2;
                observableBoolean2.getClass();
                hVar.A = observableBoolean2;
                return hVar;
            case 9:
                c0 c0Var5 = (c0) obj;
                Object obj3 = c0Var5.f57820d.get();
                obj3.getClass();
                e0 e0Var = c0Var5.E;
                Object obj4 = c0Var5.Y3().get();
                obj4.getClass();
                return new in.swiggy.android.header_widget.analytics.b((in.swiggy.android.analytics.interfaces.a) obj3, e0Var, (in.swiggy.android.discovery.pageskeleton.datamanager.b) obj4);
            case 10:
                return new ObservableInt(((c0) obj).i4());
            case 11:
                return new ObservableInt(((c0) obj).h4());
            case 12:
                in.swiggy.android.discovery.viewmodels.i iVarW5 = ((c0) obj).W3(BusinessLine.Food);
                iVarW5.x("food-page");
                return iVarW5;
            case 13:
                in.swiggy.android.discovery.viewmodels.i iVarW6 = ((c0) obj).W3(BusinessLine.Instamart);
                iVarW6.x("store-menu-instamart");
                return iVarW6;
            case 14:
                in.swiggy.android.discovery.viewmodels.i iVarW7 = ((c0) obj).W3(BusinessLine.Dineout);
                iVarW7.x("DO-Home");
                return iVarW7;
            default:
                w wVar = (w) ((WeakReference) obj).get();
                if (wVar != null && (d1VarR4 = wVar.R4()) != null) {
                    d1VarR4.a(x0.f57873a);
                }
                return Unit.f87273a;
        }
    }
}
