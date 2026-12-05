package in.swiggy.android.menupage.viewmodel;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.menucommons.datamodel.w0;
import in.swiggy.android.menupage.viewmodel.s;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56920a;
    public final /* synthetic */ s b;

    public /* synthetic */ i(s sVar, int i2) {
        this.f56920a = i2;
        this.b = sVar;
    }

    /* JADX WARN: Code duplicated, block: B:215:0x055e  */
    /* JADX WARN: Type inference failed for: r0v106, types: [in.swiggy.android.menupage.helper.a] */
    /* JADX WARN: Type inference failed for: r14v12, types: [in.swiggy.android.menupage.helper.a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar2;
        PostableMenuRequest postableMenuRequest;
        int i2 = this.f56920a;
        long j2 = 0;
        final int i3 = 3;
        final int i4 = 2;
        boolean z = true;
        boolean zEquals = false;
        final s sVar = this.b;
        switch (i2) {
            case 0:
                s sVar2 = this.b;
                d dVar = sVar2.M4;
                ObservableArrayList observableArrayList = sVar2.k4;
                m mVar = new m(sVar2);
                f fVar = sVar2.D4;
                f fVar2 = sVar2.E4;
                i iVar = new i(sVar2, z ? 1 : 0);
                f fVar3 = sVar2.F4;
                MenuFragmentViewModel$menuVmProvider$2$1 menuFragmentViewModel$menuVmProvider$2$1 = new MenuFragmentViewModel$menuVmProvider$2$1(0, sVar2, s.class, "showBackToTopButton", "showBackToTopButton()V", 0);
                g gVar = sVar2.S4;
                in.swiggy.android.menu.impl.a aVarY4 = sVar2.Y4();
                in.swiggy.android.tejas.feature.relevance.b bVar = sVar2.H;
                io.reactivex.disposables.a aVar = sVar2.v;
                aVar.getClass();
                in.swiggy.koordinates.compass.core.b bVar2 = sVar2.Y;
                if (bVar2 == null) {
                    Intrinsics.l("locationContext");
                    throw null;
                }
                in.swiggy.android.menupage.provider.e eVar3 = new in.swiggy.android.menupage.provider.e(dVar, observableArrayList, mVar, fVar, fVar2, iVar, fVar3, menuFragmentViewModel$menuVmProvider$2$1, gVar, aVarY4, bVar, aVar, bVar2, ViewModelKt.getViewModelScope(sVar2), sVar2.l4, sVar2.q5(), new i(sVar2, 29), new MenuFragmentViewModel$menuVmProvider$2$3(0, sVar2, s.class, "isMenuComparisonFixtureMode", "isMenuComparisonFixtureMode()Z", 0));
                eVar3.e().b = sVar2.f5().getItemId();
                eVar3.e().f56702d = (String) sVar2.B3.getF87262a();
                eVar3.x1 = new MenuFragmentViewModel$menuVmProvider$2$4$1(0, sVar2, s.class, "shouldScrollToMenuPosition", "shouldScrollToMenuPosition()Z", 0);
                eVar3.y1 = new MenuFragmentViewModel$menuVmProvider$2$4$2(0, sVar2, s.class, "willShowExclusivityCommsHalfCard", "willShowExclusivityCommsHalfCard$menupage()Z", 0);
                eVar3.A1 = new MenuFragmentViewModel$menuVmProvider$2$4$3(0, sVar2, s.class, "isEoRestaurant", "isEoRestaurant()Z", 0);
                return eVar3;
            case 1:
                in.swiggy.android.menupage.utils.cart.e eVarC4 = sVar.C4();
                in.swiggy.grouporder.a aVar2 = sVar.M;
                eVarC4.b();
                String string = sVar.N3;
                if (string == null || string.length() == 0) {
                    Bundle bundle = sVar.f57508a;
                    string = bundle != null ? bundle.getString("launchReferrer") : null;
                }
                if (string != null && StringsKt.K(string, "meta-brandverse", false) && !sVar.V3) {
                    kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                    Map mapQ = androidx.compose.ui.unit.a.q("deeplink", string);
                    kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                    rVar2.getClass();
                    z1 z1Var = z1.f88597a;
                    sVar.b4().a(sVar.b4().f(9999, sVar.x2, "realtime_deeplink_instrumentation", "back_press", rVar2.d(new r0(z1Var, com.facebook.appevents.j.x(z1Var)), mapQ)));
                }
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                sVar.Y4().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.m(new u(ref$BooleanRef, i4))));
                if (sVar.h4.b) {
                    sVar.G4.invoke();
                } else {
                    d dVar2 = sVar.M4;
                    if (dVar2.r.b) {
                        dVar2.W.invoke();
                    } else if (ref$BooleanRef.f87424a) {
                        sVar.Y4().a(3);
                    } else {
                        if (Intrinsics.e(sVar.c5().Y1.b, Boolean.TRUE)) {
                            sVar.U4().f55871k.f(true);
                        }
                        sVar.b4().d(sVar.b4().t("menu", "click-back-button", sVar.l4, 9999));
                        sVar.Y4().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.c()));
                        Restaurant restaurant = sVar.M3;
                        if (restaurant != null && !Intrinsics.e(sVar.q3, "similar_restaurants")) {
                            Double latitude = (!aVar2.b.b || (eVar2 = aVar2.f84375d) == null) ? null : eVar2.getLatitude();
                            Double longitude = (!aVar2.b.b || (eVar = aVar2.f84375d) == null) ? null : eVar.getLongitude();
                            in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar4 = (latitude == null || longitude == null) ? null : new in.swiggy.android.tejas.commons.oldapi.models.restaurant.e(latitude, longitude);
                            if (sVar.a4 != null) {
                                int iS = com.facebook.appevents.j.S(com.facebook.appevents.j.S(60, "60"), sVar.J4().getValue("android_food_similar_rest_cache_ttl"));
                                Long l2 = sVar.Z4().f56067e;
                                if ((l2 != null ? l2.longValue() : 0L) + ((long) (iS * 1000)) <= System.currentTimeMillis()) {
                                    sVar.a4 = null;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            in.swiggy.android.mxn.feature.menu.model.a aVar3 = new in.swiggy.android.mxn.feature.menu.model.a(sVar.a4, p0.i(new Pair("is_cache_enabled", Boolean.valueOf(sVar.F5())), new Pair("is_cache_expired", Boolean.valueOf(z))));
                            in.swiggy.android.mxn.feature.menu.a aVar4 = sVar.p0;
                            if (aVar4 == null) {
                                Intrinsics.l("callbacksObservable");
                                throw null;
                            }
                            aVar4.c(restaurant, eVar4, aVar3);
                        }
                    }
                }
                return Unit.f87273a;
            case 2:
                Bundle bundle2 = sVar.f57508a;
                return (bundle2 == null || (postableMenuRequest = (PostableMenuRequest) bundle2.getParcelable("postable_data")) == null) ? new PostableMenuRequest(null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554431) : postableMenuRequest;
            case 3:
                String value = sVar.J4().getValue("menu_toolbar_hide_on_scroll");
                sVar.T3.f(!Intrinsics.e(value, "v3"));
                sVar.S3.f(Boolean.valueOf(Intrinsics.e(value, "v2")));
                return value;
            case 4:
                in.swiggy.grouporder.m mVar2 = sVar.L;
                in.swiggy.grouporder.a aVar5 = sVar.M;
                in.swiggy.grouporder.analytics.a aVar6 = sVar.f2;
                if (aVar6 == null) {
                    Intrinsics.l("groupCartAnalyticsHandler");
                    throw null;
                }
                in.swiggy.android.menu.impl.a aVarY5 = sVar.Y4();
                in.swiggy.grouporder.data.usecase.b bVar3 = sVar.I;
                in.swiggy.grouporder.data.usecase.a aVar7 = sVar.J;
                in.swiggy.grouporder.data.usecase.a aVar8 = sVar.K;
                ICartService iCartServiceD4 = sVar.D4();
                in.swiggy.android.mvvm.services.k kVarF4 = sVar.f4();
                in.swiggy.android.repositories.interfaces.a aVar9 = sVar.N;
                dagger.a aVar10 = sVar.o2;
                if (aVar10 != null) {
                    return new in.swiggy.android.menu.footer.b(mVar2, aVar5, aVar6, aVarY5, bVar3, aVar8, aVar7, iCartServiceD4, kVarF4, aVar9, new f(sVar, 6), new in.swiggy.android.lottieloader.b(18), new in.swiggy.android.lottieloader.b(19), new i(sVar, 28), aVar10);
                }
                Intrinsics.l("userDetailsUseCase");
                throw null;
            case 5:
                d0 viewModelScope = ViewModelKt.getViewModelScope(sVar);
                String str = sVar.x2;
                dagger.a aVar11 = sVar.k2;
                if (aVar11 == null) {
                    Intrinsics.l("matchHourStatePollingUsecase");
                    throw null;
                }
                dagger.a aVar12 = sVar.n2;
                if (aVar12 == null) {
                    Intrinsics.l("matchStateManagerFactory");
                    throw null;
                }
                Object obj = aVar12.get();
                obj.getClass();
                in.swiggy.matchhours.state.c cVar = (in.swiggy.matchhours.state.c) obj;
                dagger.a aVar13 = sVar.j2;
                if (aVar13 == null) {
                    Intrinsics.l("matchStateEventHandler");
                    throw null;
                }
                IFeatureFlags iFeatureFlagsJ4 = sVar.J4();
                dagger.a aVar14 = sVar.i2;
                if (aVar14 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                Object obj2 = aVar14.get();
                obj2.getClass();
                in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj2;
                in.swiggy.android.commons.utils.contextservice.c cVarV3 = sVar.V3();
                in.swiggy.android.mvvm.services.k kVarF5 = sVar.f4();
                dagger.a aVar15 = sVar.l2;
                if (aVar15 == null) {
                    Intrinsics.l("globalEventFloatyTracker");
                    throw null;
                }
                Object obj3 = aVar15.get();
                obj3.getClass();
                in.swiggy.matchhours.utils.c cVar2 = (in.swiggy.matchhours.utils.c) obj3;
                in.swiggy.android.cappingsdk.b bVar4 = sVar.W;
                if (bVar4 != null) {
                    return new in.swiggy.matchhours.viewmodel.b(viewModelScope, str, aVar11, cVar, aVar13, iFeatureFlagsJ4, cVarV3, kVarF5, kVar, new r1(27), new f(sVar, 7), cVar2, bVar4, (Function1) null, 24576);
                }
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            case 6:
                return Float.valueOf((float) (((double) ((in.swiggy.android.commons.utils.contextservice.b) sVar.V3()).b.c()) * 0.2d));
            case 7:
                return new in.swiggy.android.listingkit.f((List) sVar.k4, sVar.g4(), sVar.J4(), Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) sVar.V3()).b.d()), Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) sVar.V3()).b.c()), (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 448);
            case 8:
                return ((in.swiggy.android.listingkit.f) sVar.n4.getF87262a()).f();
            case 9:
                return com.airbnb.lottie.compose.a.i("true", sVar.J4().getValue("use_frame_layout_for_menu_search_instead_of_vstub"), false);
            case 10:
                in.swiggy.android.menupage.usecase.d dVar3 = sVar.R;
                in.swiggy.android.menupage.lpg.d dVarE = dVar3.e();
                if (dVarE != null && dVar3.d(dVarE)) {
                    in.swiggy.android.menupage.lpg.a aVar16 = dVar3.f56709f;
                    String str2 = dVar3.f56710g;
                    aVar16.getClass();
                    if (!in.swiggy.android.menupage.lpg.a.a(str2)) {
                        IFeatureFlags iFeatureFlags = dVar3.f56705a;
                        in.swiggy.android.commons.utils.a aVar17 = dVar3.f56707d;
                        iFeatureFlags.getClass();
                        aVar17.getClass();
                        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar17).a())) {
                            String value2 = iFeatureFlags.getValue("lpg_app");
                            if (value2 == null) {
                                value2 = "old";
                            }
                            zEquals = value2.equals("new");
                        }
                        if (zEquals) {
                            j2 = dVarE.f56316g;
                        }
                    }
                }
                return Long.valueOf(j2);
            case 11:
                ObservableBoolean observableBoolean = sVar.i4;
                Bundle bundle3 = sVar.f57508a;
                observableBoolean.f(bundle3 != null ? bundle3.getBoolean("menuComparisonChrome", true) : true);
                sVar.H4.X.invoke();
                sVar.S5(false);
                sVar.M4.f56907e.v.b();
                sVar.h4.f(false);
                Integer num = sVar.A3;
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue == 103) {
                        sVar.Y4().i();
                    } else if (iIntValue == 104) {
                        sVar.Y4().j();
                    }
                }
                sVar.A3 = null;
                sVar.H5();
                return Unit.f87273a;
            case 12:
                new i(sVar, z ? 1 : 0).invoke();
                return Unit.f87273a;
            case 13:
                return new in.swiggy.android.menu.header.g(sVar.I4, sVar.Y4());
            case 14:
                in.swiggy.android.dish.impl.c cVar3 = sVar.X1;
                io.reactivex.disposables.a aVar18 = sVar.v;
                aVar18.getClass();
                return new in.swiggy.android.feature.menuv2.viewmodel.d(cVar3, aVar18, sVar.Y4(), sVar.H, sVar.M);
            case 15:
                sVar.H5();
                return Unit.f87273a;
            case 16:
                boolean zBooleanValue = ((Boolean) sVar.N4.getF87262a()).booleanValue();
                d dVar4 = sVar.M4;
                in.swiggy.android.mvvm.viewmodels.k kVar2 = sVar.D;
                io.reactivex.disposables.a aVar19 = sVar.v;
                if (!zBooleanValue) {
                    aVar19.getClass();
                    return new in.swiggy.android.menu.componentviewmodel.pop.b(aVar19, kVar2.u4(), new Function0() { // from class: in.swiggy.android.menupage.helper.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i4;
                            s sVar3 = sVar;
                            switch (i5) {
                                case 0:
                                    sVar3.D.J.f(false);
                                    break;
                                case 1:
                                    sVar3.D.F4();
                                    break;
                                case 2:
                                    sVar3.D.J.f(false);
                                    break;
                                default:
                                    sVar3.D.F4();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, dVar4.U, new Function0() { // from class: in.swiggy.android.menupage.helper.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i3;
                            s sVar3 = sVar;
                            switch (i5) {
                                case 0:
                                    sVar3.D.J.f(false);
                                    break;
                                case 1:
                                    sVar3.D.F4();
                                    break;
                                case 2:
                                    sVar3.D.J.f(false);
                                    break;
                                default:
                                    sVar3.D.F4();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    });
                }
                aVar19.getClass();
                kotlin.jvm.functions.i iVarU4 = kVar2.u4();
                final int i5 = zEquals ? 1 : 0;
                ?? r14 = new Function0() { // from class: in.swiggy.android.menupage.helper.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i5;
                        s sVar3 = sVar;
                        switch (i6) {
                            case 0:
                                sVar3.D.J.f(false);
                                break;
                            case 1:
                                sVar3.D.F4();
                                break;
                            case 2:
                                sVar3.D.J.f(false);
                                break;
                            default:
                                sVar3.D.F4();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                a aVar20 = dVar4.U;
                final int i6 = z ? 1 : 0;
                return new in.swiggy.android.menupage.componentviewmodel.toing.a(aVar19, iVarU4, r14, aVar20, new Function0() { // from class: in.swiggy.android.menupage.helper.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7 = i6;
                        s sVar3 = sVar;
                        switch (i7) {
                            case 0:
                                sVar3.D.J.f(false);
                                break;
                            case 1:
                                sVar3.D.F4();
                                break;
                            case 2:
                                sVar3.D.J.f(false);
                                break;
                            default:
                                sVar3.D.F4();
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
            case 17:
                return new in.swiggy.android.menupage.usecase.e(ViewModelKt.getViewModelScope(sVar), new j(sVar, 1));
            case 18:
                return (com.facebook.appevents.j.O(sVar.J4().getValue("menu_customization_veg_filter"), false) && sVar.c5().T) ? MenuItem.VEG : MenuItem.NON_VEG;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) sVar.V3()).u().z();
                if (numZ != null) {
                    sVar.I2.f(numZ.intValue());
                }
                return Unit.f87273a;
            case 20:
                return new in.swiggy.android.menupage.usecase.impl.a(sVar.k4, new j(sVar, 0));
            case 21:
                return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, sVar.J4().getValue("show_back_to_top_button_menu_page"), false);
            case 22:
                return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, sVar.J4().getValue("menu_browsability_feature_flag"), false);
            case 23:
                return sVar.J4().getValue("cart_page_preheat");
            case 24:
                sVar.Y4().g();
                return Unit.f87273a;
            case 25:
                return Boolean.valueOf(StringsKt.K(((in.swiggy.android.repositories.saveablecontexts.h) sVar.g4()).b("browsability_xp", "old_ui"), "new_ui", false) && !((in.swiggy.android.commons.utils.contextservice.b) sVar.V3()).H());
            case 26:
                return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, sVar.J4().getValue("android_menu_refresh_kill_switch"), false);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (sVar.M.b.b) {
                    sVar.Y4().f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.l.f56075a));
                } else {
                    ICartServiceProvider iCartServiceProvider = sVar.S;
                    if (ICartServiceProvider.isMultiCartEnabledForScope$default(iCartServiceProvider, null, 1, null) ? !iCartServiceProvider.getActiveCartEntries().isEmpty() : false) {
                        in.swiggy.android.menu.impl.a aVarY6 = sVar.Y4();
                        String str3 = sVar.l4;
                        aVarY6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new w0(str3 != null ? str3 : "", new l(sVar, 1), new l(sVar, 2))));
                    } else {
                        in.swiggy.android.menu.impl.a aVarY7 = sVar.Y4();
                        String str4 = sVar.l4;
                        aVarY7.b(str4 != null ? str4 : "", new l(sVar, 3));
                    }
                }
                return Unit.f87273a;
            case 28:
                sVar.L5(true);
                return Unit.f87273a;
            default:
                return Boolean.valueOf(sVar.t4());
        }
    }
}
