package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.activities.SettingsActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dodigitalmenu.ui.bottomsheet.TablePinBottomSheetFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.ShoppingListGenericPopup;
import in.swiggy.android.track.relay.TrackRelayInfoBottomFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class j5 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39799a;
    public final dagger.android.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39800c;

    public j5(w1 w1Var) {
        this.f39799a = 2;
        this.b = w1Var;
        dagger.internal.e eVar = w1Var.v;
        v1 v1Var = w1Var.w7;
        dagger.internal.e eVar2 = w1Var.x1;
        v1 v1Var2 = w1Var.m3;
        dagger.internal.e eVar3 = w1Var.I5;
        dagger.internal.e eVar4 = w1Var.o;
        dagger.internal.e eVar5 = w1Var.f40459d;
        v1 v1Var3 = w1Var.r;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar6 = w1Var.t;
        this.f39800c = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.f40463h, w1Var.s, w1Var.w8, w1Var.x8, w1Var.y8, eVar5, w1Var.z8, 3));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39799a;
        Object obj2 = this.f39800c;
        dagger.android.b bVar = this.b;
        switch (i2) {
            case 0:
                ShoppingListGenericPopup shoppingListGenericPopup = (ShoppingListGenericPopup) obj;
                shoppingListGenericPopup.N = (dagger.android.c) ((q4) ((p4) bVar).u2).get();
                shoppingListGenericPopup.P = (defpackage.a) obj2;
                break;
            case 1:
                ShoppingListGenericPopup shoppingListGenericPopup2 = (ShoppingListGenericPopup) obj;
                shoppingListGenericPopup2.N = (dagger.android.c) ((q4) ((c2) bVar).u).get();
                shoppingListGenericPopup2.P = (defpackage.a) obj2;
                break;
            case 2:
                SettingsActivity settingsActivity = (SettingsActivity) obj;
                w1 w1Var = (w1) bVar;
                settingsActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                settingsActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                settingsActivity.n = dagger.internal.b.a(w1Var.N);
                settingsActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                settingsActivity.p = (SharedPreferences) w1Var.f40459d.get();
                settingsActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                settingsActivity.r = w1Var.M0();
                settingsActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                settingsActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                settingsActivity.u = dagger.internal.b.a(w1Var.t);
                settingsActivity.v = (dagger.b) w1Var.x7.f27364a;
                settingsActivity.C = (dagger.b) ((dagger.internal.c) obj2).f27364a;
                settingsActivity.D = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                settingsActivity.E = new in.swiggy.android.dochatbot.databinding.b(dagger.internal.b.a(w1Var.f40464i));
                settingsActivity.F = (in.swiggy.android.apputils.e) w1Var.F3.get();
                break;
            case 3:
                DeleteVDConfirmationDialogFragment deleteVDConfirmationDialogFragment = (DeleteVDConfirmationDialogFragment) obj;
                deleteVDConfirmationDialogFragment.N = (dagger.android.c) ((g6) obj2).r.get();
                deleteVDConfirmationDialogFragment.P = ((w1) bVar).Z7;
                break;
            case 4:
                TablePinBottomSheetFragment tablePinBottomSheetFragment = (TablePinBottomSheetFragment) obj;
                tablePinBottomSheetFragment.N = (dagger.android.c) ((e2) bVar).f39522k.get();
                tablePinBottomSheetFragment.V = (com.bureau.backendconfig.di.c) obj2;
                break;
            default:
                TrackRelayInfoBottomFragment trackRelayInfoBottomFragment = (TrackRelayInfoBottomFragment) obj;
                g6 g6Var = (g6) bVar;
                trackRelayInfoBottomFragment.x1 = (dagger.android.c) g6Var.r.get();
                trackRelayInfoBottomFragment.A1 = (u) obj2;
                trackRelayInfoBottomFragment.a2 = (in.swiggy.android.track.v4.repository.e) g6Var.B.get();
                break;
        }
    }

    public j5(w1 w1Var, e2 e2Var) {
        this.f39799a = 4;
        this.b = e2Var;
        this.f39800c = new com.bureau.backendconfig.di.c(26, w1Var, this);
    }

    public j5(w1 w1Var, p4 p4Var) {
        this.f39799a = 0;
        this.b = p4Var;
        this.f39800c = new defpackage.a(13);
    }

    public j5(w1 w1Var, c2 c2Var) {
        this.f39799a = 1;
        this.b = c2Var;
        this.f39800c = new defpackage.a(14);
    }

    public j5(w1 w1Var, g6 g6Var, int i2) {
        this.f39799a = i2;
        switch (i2) {
            case 5:
                this.b = g6Var;
                this.f39800c = new u(w1Var, 28);
                break;
            default:
                this.b = w1Var;
                this.f39800c = g6Var;
                break;
        }
    }
}
