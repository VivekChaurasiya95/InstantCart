package in.swiggy.android.feature.search;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.discovery.usecases.v1;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.searchresults.o0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50515a;
    public final /* synthetic */ e0 b;

    public /* synthetic */ y(e0 e0Var, int i2) {
        this.f50515a = i2;
        this.b = e0Var;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0218  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object jVar;
        dagger.b bVar;
        int i2 = this.f50515a;
        z = false;
        boolean z = false;
        int i3 = 1;
        e0 e0Var = this.b;
        switch (i2) {
            case 0:
                e0 e0Var2 = this.b;
                if (e0Var2.i2) {
                    jVar = new in.swiggy.android.searchcommons.tabs.e(new SearchItemsActionManager$searchTabsAnimationHandler$2$1(2, e0Var2, e0.class, "handleRecyclerViewVisibility", "handleRecyclerViewVisibility(ZZ)V", 0));
                    dagger.b bVar2 = e0Var2.Q;
                    if (bVar2 == null) {
                        Intrinsics.l("imSearchTabAnimationHandlerInjector");
                        throw null;
                    }
                    bVar2.injectMembers(jVar);
                } else {
                    jVar = new in.swiggy.android.searchcommons.tabs.j(new SearchItemsActionManager$searchTabsAnimationHandler$2$3(2, e0Var2, e0.class, "handleRecyclerViewVisibility", "handleRecyclerViewVisibility(ZZ)V", 0), new y(e0Var2, 20));
                    dagger.b bVar3 = e0Var2.U;
                    if (bVar3 == null) {
                        Intrinsics.l("searchTabAnimationHandlerInjector");
                        throw null;
                    }
                    bVar3.injectMembers(jVar);
                }
                return jVar;
            case 1:
                e0 e0Var3 = this.b;
                return new f(e0Var3.H(), new y(e0Var3, 15), new y(e0Var3, 17), new y(e0Var3, 18), new k(e0Var3, i3), new SearchItemsActionManager$guidedSearchUiCoordinator$2$5(0, e0Var3, e0.class, "clearBauStickyFacetState", "clearBauStickyFacetState()V", 0), new SearchItemsActionManager$guidedSearchUiCoordinator$2$6(1, e0Var3.k3, ObservableInt.class, "set", "set(I)V", 0), e0Var3.H().n(in.swiggy.android.commonsui.ui.g.dimen_5dp));
            case 2:
                in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) e0Var.f50234a;
                in.swiggy.android.commonapp.worker.a aVar = lVar.f51580k;
                if (aVar == null) {
                    Intrinsics.l("workerService");
                    throw null;
                }
                AppCompatActivity appCompatActivityA0 = ((in.swiggy.android.mvvm.services.m) lVar.f12629a).a0();
                appCompatActivityA0.getClass();
                IFeatureFlags iFeatureFlags = lVar.q;
                if (iFeatureFlags != null) {
                    aVar.a(appCompatActivityA0, iFeatureFlags);
                    return Unit.f87273a;
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 3:
                return new in.swiggy.android.feature.search.instamart.g(e0Var.k(), e0Var.q2, e0Var.M(), e0Var.t2, e0Var.X2, e0Var.L());
            case 4:
                in.swiggy.android.mxn.renderer.b bVar4 = e0Var.c2;
                v1 v1Var = null;
                if (bVar4 != null && (bVar = e0Var.d2) != null) {
                    v1Var = new v1(bVar4, bVar, e0Var.u, PageType.PAGE_TYPE_COLLECTION.INSTANCE, null);
                }
                return v1Var;
            case 5:
                int i4 = d0.f50228a[e0Var.f50236d.ordinal()];
                int iIntValue = 3;
                if (i4 != 1 && i4 != 2) {
                    String str = APIConstants.AUTH_OUTSIDE_PAYU;
                    if (i4 != 3) {
                        String value = ((IFeatureFlags) e0Var.m().get()).getValue("search_query_length");
                        if (value != null) {
                            str = value;
                        }
                        Integer intOrNull = StringsKt.toIntOrNull(str);
                        if (intOrNull != null) {
                            iIntValue = intOrNull.intValue();
                        } else {
                            iIntValue = 2;
                        }
                    } else {
                        String value2 = ((IFeatureFlags) e0Var.m().get()).getValue("im_search_query_length_xp");
                        if (value2 != null) {
                            str = value2;
                        }
                        Integer intOrNull2 = StringsKt.toIntOrNull(str);
                        if (intOrNull2 != null) {
                            iIntValue = intOrNull2.intValue();
                        } else {
                            iIntValue = 2;
                        }
                    }
                }
                return Integer.valueOf(iIntValue);
            case 6:
                return new ObservableInt(e0Var.H().n(in.swiggy.android.commonsui.ui.g.dimen_0_2dp));
            case 7:
                return new ObservableInt(e0Var.H().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            case 8:
                in.swiggy.android.fragments.h hVar = e0Var.o3;
                if (hVar != null) {
                    hVar.invoke();
                }
                return Unit.f87273a;
            case 9:
                return Float.valueOf(e0Var.H().s(in.swiggy.android.commonsui.ui.g.dimen_12dp));
            case 10:
                return Float.valueOf(e0Var.H().s(in.swiggy.android.commonsui.ui.g.dimen_2dp));
            case 11:
                Object obj = e0Var.j().get();
                obj.getClass();
                r1 r1Var = new r1((in.swiggy.android.analytics.interfaces.a) obj, e0Var.p2);
                in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) e0Var.B;
                AppType appTypeA = dVar.a();
                appTypeA.getClass();
                int[] iArr = in.swiggy.android.feature.search.util.a.f50506a;
                float f2 = iArr[appTypeA.ordinal()] == 1 ? 1.4f : 0.875f;
                AppType appTypeA2 = dVar.a();
                appTypeA2.getClass();
                int i5 = iArr[appTypeA2.ordinal()] == 1 ? in.swiggy.android.commonsui.ui.g.dimen_49dp : 0;
                int iN = i5 != 0 ? e0Var.H().n(i5) : 0;
                AppType appTypeA3 = dVar.a();
                appTypeA3.getClass();
                TextStyleV2 textStyleV2 = iArr[appTypeA3.ordinal()] == 1 ? TextStyleV2.OVERLINE_NEUTRAL_BLACK : TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                in.swiggy.android.mvvm.services.k kVarH = e0Var.H();
                AppType appTypeA4 = dVar.a();
                appTypeA4.getClass();
                int iN2 = kVarH.n(iArr[appTypeA4.ordinal()] == 1 ? in.swiggy.android.commonsui.ui.g.dimen_1dp : in.swiggy.android.commonsui.ui.g.dimen_3dp);
                AppType appTypeA5 = dVar.a();
                appTypeA5.getClass();
                Integer numValueOf = iArr[appTypeA5.ordinal()] == 1 ? null : Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_54dp);
                Integer numValueOf2 = numValueOf != null ? Integer.valueOf(e0Var.H().n(numValueOf.intValue())) : null;
                in.swiggy.android.apputils.c0 c0Var = e0Var.b2;
                if (c0Var != null) {
                    return new in.swiggy.android.pageconfigs.d(new a0(e0Var, 4), new a0(e0Var, 5), r1Var, new y(e0Var, 22), null, f2, iN, iN2, textStyleV2, numValueOf2, c0Var.c(), 192);
                }
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            case 12:
                return new in.swiggy.android.searchresults.c(e0Var.M(), e0Var.f50236d);
            case 13:
                return e0Var.H().f(in.swiggy.android.commonapp.g.bg_guided_sticky_facets_container);
            case 14:
                Object obj2 = e0Var.m().get();
                obj2.getClass();
                return (IFeatureFlags) obj2;
            case 15:
                return e0Var.k();
            case 16:
                return in.swiggy.android.dagger.r1.b((in.swiggy.android.dependencyconfig.d) e0Var.B);
            case 17:
                return e0Var.l();
            case 18:
                o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(e0Var.q2);
                if (o0VarY != null && o0VarY.V2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object obj3 = e0Var.N().get();
                obj3.getClass();
                com.facebook.appevents.internal.e.P((SharedPreferences) obj3, "search_facet_tool_tip_shown", Boolean.TRUE);
                return Unit.f87273a;
            case 20:
                Object obj4 = e0Var.m().get();
                obj4.getClass();
                return (IFeatureFlags) obj4;
            case 21:
                return e0Var.f50241i;
            case 22:
                return e0Var.y();
            case 23:
                return e0Var.f50241i;
            case 24:
                return e0Var.f50241i;
            case 25:
                return Boolean.valueOf(e0Var.p2);
            case 26:
                e0Var.v().b();
                e0Var.x0(false, false);
                return Unit.f87273a;
            default:
                return e0Var.L().o();
        }
    }
}
