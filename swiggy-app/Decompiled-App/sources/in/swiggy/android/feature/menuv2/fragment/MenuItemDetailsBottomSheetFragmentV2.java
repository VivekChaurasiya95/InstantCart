package in.swiggy.android.feature.menuv2.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.databinding.z;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.apputils.configurablerating.b;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.deeplink.c;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.feature.menuv2.viewmodel.f;
import in.swiggy.android.fragments.MvvmSwiggyBottomSheetFragment;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.t;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/feature/menuv2/fragment/MenuItemDetailsBottomSheetFragmentV2;", "Lin/swiggy/android/fragments/MvvmSwiggyBottomSheetFragment;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuItemDetailsBottomSheetFragmentV2 extends MvvmSwiggyBottomSheetFragment {
    public static final /* synthetic */ int b2 = 0;
    public e A1;
    public b C1;
    public ICartServiceProvider T1;
    public in.swiggy.android.customisationsheets.cart.b U1;
    public IFeatureFlags V1;
    public final Lazy W1;
    public final Lazy X1;
    public f Y1;
    public in.swiggy.android.foodcartcommons.services.b Z1;
    public in.swiggy.android.tejas.feature.relevance.b a2;
    public in.swiggy.android.feature.web.a c1;
    public c e1;
    public SharedPreferences g1;
    public i p1;
    public j x1;
    public in.swiggy.android.commons.utils.a y1;

    public MenuItemDetailsBottomSheetFragmentV2() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.W1 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(this, 1));
        this.X1 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(this, 2));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        com.google.android.gms.dynamite.f.t0(this);
        super.onAttach(context);
    }

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment
    public final in.swiggy.android.mvvm.base.a x1() {
        if (this.Y1 == null) {
            if (this.Z == null) {
                in.swiggy.android.foodcartcommons.services.b bVar = this.Z1;
                if (bVar == null) {
                    in.swiggy.android.customisationsheets.cart.b bVar2 = this.U1;
                    if (bVar2 == null) {
                        Intrinsics.l("localCartService");
                        throw null;
                    }
                    ICartServiceProvider iCartServiceProvider = this.T1;
                    if (iCartServiceProvider == null) {
                        Intrinsics.l("cartServiceProvider");
                        throw null;
                    }
                    bVar = new in.swiggy.android.foodcartcommons.services.b(this, bVar2, "menu", iCartServiceProvider);
                    this.Z1 = bVar;
                }
                this.Z = new in.swiggy.android.feature.menuv2.service.b(this, bVar);
            }
            in.swiggy.android.mvvm.services.j jVar = this.Z;
            jVar.getClass();
            in.swiggy.android.feature.menuv2.service.b bVar3 = (in.swiggy.android.feature.menuv2.service.b) jVar;
            in.swiggy.android.tejas.feature.relevance.b bVar4 = this.a2;
            if (bVar4 == null) {
                Intrinsics.l("relevanceManager");
                throw null;
            }
            IFeatureFlags iFeatureFlags = this.V1;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            i iVar = this.p1;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            j jVar2 = this.x1;
            if (jVar2 == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            e eVar = this.A1;
            if (eVar == null) {
                Intrinsics.l("injectService");
                throw null;
            }
            b bVar5 = this.C1;
            if (bVar5 == null) {
                Intrinsics.l("configurableRatingUtil");
                throw null;
            }
            in.swiggy.android.commons.utils.a aVar = this.y1;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            AppType appTypeA = ((d) aVar).a();
            ICartServiceProvider iCartServiceProvider2 = this.T1;
            if (iCartServiceProvider2 == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            this.Y1 = new f(bVar3, new a(this, 0), bVar4, iFeatureFlags, iVar, jVar2, eVar, bVar5, appTypeA, iCartServiceProvider2);
        }
        f fVar = this.Y1;
        fVar.getClass();
        return fVar;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment
    public final int y1() {
        return t.menu_item_details_v2;
    }

    @Override // in.swiggy.android.fragments.MvvmSwiggyBottomSheetFragment
    public final void z1() {
        z zVar = this.W;
        zVar.getClass();
    }
}
