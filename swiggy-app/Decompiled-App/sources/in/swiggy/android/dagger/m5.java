package in.swiggy.android.dagger;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.feature.address.smartNudges.SmartNudgeLoudFragment;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListFragment;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListHalfCardFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListVariantSelectionFragment;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.systemcheck.ui.SystemCheckFragment;
import in.swiggy.android.track.addressUpdate.TrackAddressHalfCardFragment;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import in.swiggy.grouporder.GroupOrderInteractionFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class m5 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39998a;
    public final dagger.android.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40000d;

    public m5(w1 w1Var, m3 m3Var, int i2) {
        this.f39998a = i2;
        switch (i2) {
            case 5:
                this.b = w1Var;
                this.f39999c = m3Var;
                this.f40000d = new u(w1Var, 26);
                break;
            default:
                this.b = w1Var;
                this.f39999c = m3Var;
                this.f40000d = new com.bureau.backendconfig.di.c(23, w1Var, this);
                break;
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39998a;
        Object obj2 = this.f39999c;
        dagger.android.b bVar = this.b;
        dagger.internal.e eVar = this.f40000d;
        switch (i2) {
            case 0:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment.x1 = (dagger.android.c) ((x5) obj2).f40573i.get();
                v2ProgressiveCustomizationFragment.A1 = (l5) eVar;
                v2ProgressiveCustomizationFragment.f2 = (in.swiggy.android.commons.utils.a) ((w1) bVar).f40467l.get();
                break;
            case 1:
                SingleStepCustomizationFragment singleStepCustomizationFragment = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment.x1 = (dagger.android.c) ((x5) obj2).f40573i.get();
                singleStepCustomizationFragment.A1 = (l5) eVar;
                w1 w1Var = (w1) bVar;
                singleStepCustomizationFragment.e2 = (IFeatureFlags) w1Var.f40463h.get();
                singleStepCustomizationFragment.h2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 2:
                ShoppingListFragment shoppingListFragment = (ShoppingListFragment) obj;
                shoppingListFragment.O = (dagger.android.c) ((q4) ((c2) obj2).t).get();
                shoppingListFragment.Q = (u) eVar;
                w1 w1Var2 = (w1) bVar;
                shoppingListFragment.X = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                shoppingListFragment.Y = dagger.internal.b.a(w1Var2.E2);
                shoppingListFragment.A0 = dagger.internal.b.a(w1Var2.r);
                break;
            case 3:
                ShoppingListHalfCardFragment shoppingListHalfCardFragment = (ShoppingListHalfCardFragment) obj;
                shoppingListHalfCardFragment.N = (dagger.android.c) ((m3) obj2).C0.get();
                w1 w1Var3 = (w1) bVar;
                shoppingListHalfCardFragment.P = dagger.internal.b.a(w1Var3.f40459d);
                dagger.internal.b.a(w1Var3.r);
                shoppingListHalfCardFragment.S = (com.bureau.backendconfig.di.c) eVar;
                break;
            case 4:
                ShoppingListVariantSelectionFragment shoppingListVariantSelectionFragment = (ShoppingListVariantSelectionFragment) obj;
                shoppingListVariantSelectionFragment.x1 = (dagger.android.c) ((q4) ((p4) bVar).u2).get();
                shoppingListVariantSelectionFragment.A1 = (com.bureau.backendconfig.di.c) eVar;
                break;
            case 5:
                SmartNudgeLoudFragment smartNudgeLoudFragment = (SmartNudgeLoudFragment) obj;
                smartNudgeLoudFragment.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                smartNudgeLoudFragment.A1 = (u) eVar;
                w1 w1Var4 = (w1) bVar;
                smartNudgeLoudFragment.Z1 = (in.swiggy.android.overlay.handler.b) w1Var4.J6.get();
                smartNudgeLoudFragment.a2 = (in.swiggy.android.nudgeFramework.d) w1Var4.H3.get();
                smartNudgeLoudFragment.b2 = (IFeatureFlags) w1Var4.f40463h.get();
                break;
            case 6:
                ((SystemCheckActivity) obj).f27359i = (dagger.android.c) ((b6) eVar).get();
                break;
            case 7:
                SystemCheckFragment systemCheckFragment = (SystemCheckFragment) obj;
                systemCheckFragment.O = (dagger.android.c) ((b6) ((m5) obj2).f40000d).get();
                systemCheckFragment.Q = (defpackage.a) eVar;
                w1 w1Var5 = (w1) bVar;
                systemCheckFragment.X = (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get();
                systemCheckFragment.Y = dagger.internal.b.a(w1Var5.E2);
                break;
            case 8:
                AddressChangeDeclineBottomFragment addressChangeDeclineBottomFragment = (AddressChangeDeclineBottomFragment) obj;
                addressChangeDeclineBottomFragment.x1 = (dagger.android.c) ((g6) obj2).r.get();
                addressChangeDeclineBottomFragment.A1 = (u) eVar;
                addressChangeDeclineBottomFragment.f2 = (in.swiggy.android.commons.utils.a) ((w1) bVar).f40467l.get();
                break;
            case 9:
                TrackAddressHalfCardFragment trackAddressHalfCardFragment = (TrackAddressHalfCardFragment) obj;
                g6 g6Var = (g6) obj2;
                trackAddressHalfCardFragment.N = (dagger.android.c) g6Var.r.get();
                trackAddressHalfCardFragment.S = (l5) eVar;
                trackAddressHalfCardFragment.Z = (in.swiggy.android.navigation.a) g6Var.A.get();
                trackAddressHalfCardFragment.c0 = (in.swiggy.android.commons.utils.a) ((w1) bVar).f40467l.get();
                break;
            default:
                ((GroupOrderInteractionFragment) obj).V = (a6) eVar;
                break;
        }
    }

    public m5(w1 w1Var, p4 p4Var) {
        this.f39998a = 4;
        this.b = p4Var;
        this.f39999c = dagger.internal.c.a(dagger.internal.d.a());
        this.f40000d = new com.bureau.backendconfig.di.c(24, w1Var, this);
    }

    public m5(w1 w1Var, m5 m5Var) {
        this.f39998a = 7;
        this.b = w1Var;
        this.f39999c = m5Var;
        this.f40000d = new defpackage.a(15);
    }

    public m5(w1 w1Var) {
        this.f39998a = 6;
        this.b = w1Var;
        int i2 = 1;
        this.f39999c = new b6(w1Var, this, 1, i2);
        this.f40000d = new b6(w1Var, this, 0, i2);
    }

    public m5(w1 w1Var, x5 x5Var, int i2) {
        this.f39998a = i2;
        switch (i2) {
            case 1:
                this.b = w1Var;
                this.f39999c = x5Var;
                this.f40000d = new l5(this, 4);
                break;
            default:
                this.b = w1Var;
                this.f39999c = x5Var;
                this.f40000d = new l5(this, 3);
                break;
        }
    }

    public m5(w1 w1Var, c2 c2Var) {
        this.f39998a = 2;
        this.b = w1Var;
        this.f39999c = c2Var;
        this.f40000d = new u(w1Var, 25);
    }

    public m5(w1 w1Var, l6 l6Var) {
        this.f39998a = 10;
        this.b = w1Var;
        this.f39999c = new a6(w1Var, l6Var, this, 1, 7);
        this.f40000d = new a6(w1Var, l6Var, this, 0, 7);
    }

    public m5(w1 w1Var, g6 g6Var, int i2) {
        this.f39998a = i2;
        switch (i2) {
            case 9:
                this.b = w1Var;
                this.f39999c = g6Var;
                this.f40000d = new l5(this, 6);
                break;
            default:
                this.b = w1Var;
                this.f39999c = g6Var;
                this.f40000d = new u(w1Var, 27);
                break;
        }
    }
}
