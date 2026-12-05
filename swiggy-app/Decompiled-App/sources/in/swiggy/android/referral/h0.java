package in.swiggy.android.referral;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62609a;
    public final /* synthetic */ l0 b;

    public /* synthetic */ h0(l0 l0Var, int i2) {
        this.f62609a = i2;
        this.b = l0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.analytics.gtm.c cVarG;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.analytics.gtm.c cVarG2;
        in.swiggy.android.analytics.interfaces.a aVar2;
        in.swiggy.android.analytics.gtm.c cVarT;
        in.swiggy.android.analytics.interfaces.a aVar3;
        in.swiggy.android.analytics.gtm.c cVarT2;
        in.swiggy.android.analytics.interfaces.a aVar4;
        in.swiggy.android.analytics.gtm.c cVarG3;
        in.swiggy.android.analytics.interfaces.a aVar5;
        in.swiggy.android.analytics.gtm.c cVarT3;
        in.swiggy.android.analytics.interfaces.a aVar6;
        in.swiggy.android.analytics.gtm.c cVarG4;
        in.swiggy.android.analytics.interfaces.a aVar7;
        int i2 = this.f62609a;
        boolean zO = false;
        l0 l0Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = l0Var.f62568a;
                in.swiggy.android.analytics.interfaces.a aVar8 = bVar.f39164a;
                if (aVar8 != null && (cVarG = aVar8.g("referral-landing", "impression-referral-tracker", "-", "-")) != null && (aVar = bVar.f39164a) != null) {
                    aVar.a(cVarG);
                }
                return Unit.f87273a;
            case 1:
                try {
                    IFeatureFlags iFeatureFlags = l0Var.f62579m;
                    if (iFeatureFlags == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    String value = iFeatureFlags.getValue("toing_referral_rive_config");
                    if (value == null) {
                        value = "{\"minOSVersion\":0,\"blacklistedModels\":\"\",\"blacklistedManufactures\":\"\"}";
                    }
                    kotlinx.serialization.json.a aVar9 = kotlinx.serialization.json.b.f88604d;
                    aVar9.getClass();
                    return (g0) aVar9.b(value, g0.Companion.serializer());
                } catch (Exception unused) {
                    return new g0();
                }
            case 2:
                try {
                    IFeatureFlags iFeatureFlags2 = l0Var.f62579m;
                    if (iFeatureFlags2 == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    String value2 = iFeatureFlags2.getValue("toing_referral_rive_enable_v2");
                    if (value2 == null) {
                        value2 = "true";
                    }
                    zO = com.facebook.appevents.j.O(value2, false);
                    return Boolean.valueOf(zO);
                } catch (Exception unused2) {
                }
                break;
            case 3:
                try {
                    IFeatureFlags iFeatureFlags3 = l0Var.f62579m;
                    if (iFeatureFlags3 == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    String value3 = iFeatureFlags3.getValue("toing_referral_rive_enable_v3");
                    if (value3 == null) {
                        value3 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    }
                    zO = com.facebook.appevents.j.O(value3, false);
                    return Boolean.valueOf(zO);
                } catch (Exception unused3) {
                }
                break;
            case 4:
                IFeatureFlags iFeatureFlags4 = l0Var.f62579m;
                if (iFeatureFlags4 == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                String value4 = iFeatureFlags4.getValue("android_toing_referral_rive_asset_timeout_config");
                if (value4 == null) {
                    value4 = ComposeSessionReplayConstants.CSS.WEIGHT_EXTRA_BOLD;
                }
                return Long.valueOf(com.facebook.appevents.j.U(800L, value4));
            case 5:
                l0Var.o4(l0Var.T3());
                return Unit.f87273a;
            case 6:
                l0Var.n4(l0Var.T3());
                return Unit.f87273a;
            case 7:
                l0Var.k4(l0Var.T3());
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar2 = l0Var.f62568a;
                in.swiggy.android.analytics.interfaces.a aVar10 = bVar2.f39164a;
                if (aVar10 != null && (cVarG2 = aVar10.g("referral-landing", "impression-search-bar", "-", "-")) != null && (aVar2 = bVar2.f39164a) != null) {
                    aVar2.a(cVarG2);
                }
                return Unit.f87273a;
            case 8:
                l0Var.j4(l0Var.T3());
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar3 = l0Var.f62568a;
                in.swiggy.android.analytics.interfaces.a aVar11 = bVar3.f39164a;
                if (aVar11 != null && (cVarT = aVar11.t("referral-landing", "click-search-bar", "", 9999)) != null && (aVar3 = bVar3.f39164a) != null) {
                    aVar3.d(cVarT);
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar4 = l0Var.f62568a;
                in.swiggy.android.analytics.interfaces.a aVar12 = bVar4.f39164a;
                if (aVar12 != null && (cVarT2 = aVar12.t("referral-landing", "click-referral-tracker", "-", 9999)) != null && (aVar4 = bVar4.f39164a) != null) {
                    aVar4.d(cVarT2);
                }
                return Unit.f87273a;
            case 10:
                l0Var.o4(l0Var.T3());
                return Unit.f87273a;
            case 11:
                l0Var.n4(l0Var.T3());
                return Unit.f87273a;
            case 12:
                l0Var.f62568a.e(l0Var.T3());
                return Unit.f87273a;
            case 13:
                l0Var.a4(l0Var.T3());
                return Unit.f87273a;
            case 14:
                l0Var.Z3(l0Var.T3());
                return Unit.f87273a;
            case 15:
                l0Var.f4(l0Var.T3());
                return Unit.f87273a;
            case 16:
                l0Var.V3(l0Var.T3());
                return Unit.f87273a;
            case 17:
                l0Var.U3(l0Var.T3());
                return Unit.f87273a;
            case 18:
                l0Var.m4(l0Var.T3());
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                l0Var.l4(l0Var.T3());
                return Unit.f87273a;
            case 20:
                l0Var.o4(l0Var.T3());
                return Unit.f87273a;
            case 21:
                l0Var.n4(l0Var.T3());
                return Unit.f87273a;
            case 22:
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar5 = l0Var.f62568a;
                in.swiggy.android.analytics.interfaces.a aVar13 = bVar5.f39164a;
                if (aVar13 != null && (cVarG3 = aVar13.g("referral-landing", "impression-contact-sync", "-", "-")) != null && (aVar5 = bVar5.f39164a) != null) {
                    aVar5.a(cVarG3);
                }
                return Unit.f87273a;
            case 23:
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar6 = l0Var.f62568a;
                in.swiggy.android.analytics.interfaces.a aVar14 = bVar6.f39164a;
                if (aVar14 != null && (cVarT3 = aVar14.t("referral-landing", "click-contact-sync", "", 9999)) != null && (aVar6 = bVar6.f39164a) != null) {
                    aVar6.d(cVarT3);
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar7 = l0Var.f62568a;
                in.swiggy.android.analytics.interfaces.a aVar15 = bVar7.f39164a;
                if (aVar15 != null && (cVarG4 = aVar15.g("referral-landing", "impression-see-all-friend", "-", "-")) != null && (aVar7 = bVar7.f39164a) != null) {
                    aVar7.a(cVarG4);
                }
                return Unit.f87273a;
        }
    }
}
