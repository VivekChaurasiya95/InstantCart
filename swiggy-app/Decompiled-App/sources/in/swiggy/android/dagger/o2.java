package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.OFOEntryPointBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.instamartcommons.fragments.ItemPassInvalidHalfCardFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class o2 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40051a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m3 f40052c;

    public /* synthetic */ o2(w1 w1Var, m3 m3Var, int i2) {
        this.f40051a = i2;
        this.b = w1Var;
        this.f40052c = m3Var;
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40051a;
        w1 w1Var = this.b;
        m3 m3Var = this.f40052c;
        switch (i2) {
            case 0:
                FloatingVideoFragment floatingVideoFragment = (FloatingVideoFragment) obj;
                floatingVideoFragment.N = (dagger.android.c) m3Var.C0.get();
                floatingVideoFragment.R = dagger.internal.b.a(w1Var.e1);
                floatingVideoFragment.S = dagger.internal.b.a(w1Var.j3);
                floatingVideoFragment.T = (SharedPreferences) w1Var.f40459d.get();
                floatingVideoFragment.U = new in.swiggy.android.customisationsheets.analytics.interfaces.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), 1);
                in.swiggy.android.feature.homevideopopup.a aVar = new in.swiggy.android.feature.homevideopopup.a();
                aVar.f49119d = new in.swiggy.android.feature.homevideopopup.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
                aVar.f49120e = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                floatingVideoFragment.V = aVar;
                floatingVideoFragment.W = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                floatingVideoFragment.X = new in.swiggy.android.widget.compact.item.compose.factory.j((SharedPreferences) w1Var.f40459d.get());
                floatingVideoFragment.Y = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                floatingVideoFragment.Z = dagger.internal.b.a(w1Var.f40465j);
                floatingVideoFragment.c0 = (in.swiggy.android.instamart.utils.g) w1Var.ta.get();
                floatingVideoFragment.p0 = (in.swiggy.android.imCart.y) w1Var.E3.get();
                floatingVideoFragment.A0 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                floatingVideoFragment.C0 = dagger.internal.b.a(w1Var.f40463h);
                break;
            case 1:
                ItemPassInvalidHalfCardFragment itemPassInvalidHalfCardFragment = (ItemPassInvalidHalfCardFragment) obj;
                itemPassInvalidHalfCardFragment.N = (dagger.android.c) m3Var.C0.get();
                itemPassInvalidHalfCardFragment.O = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                itemPassInvalidHalfCardFragment.P = (IFeatureFlags) w1Var.f40463h.get();
                break;
            case 2:
                OFOEntryPointBottomDialogFragment oFOEntryPointBottomDialogFragment = (OFOEntryPointBottomDialogFragment) obj;
                oFOEntryPointBottomDialogFragment.x1 = (dagger.android.c) m3Var.C0.get();
                oFOEntryPointBottomDialogFragment.A1 = w1Var.M7;
                oFOEntryPointBottomDialogFragment.Z1 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                break;
            case 3:
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = (DirectionsToReachBottomDialogFragment) obj;
                directionsToReachBottomDialogFragment.x1 = (dagger.android.c) m3Var.C0.get();
                directionsToReachBottomDialogFragment.A1 = w1Var.g8;
                directionsToReachBottomDialogFragment.f2 = (dagger.b) w1Var.h8.f27364a;
                directionsToReachBottomDialogFragment.g2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                break;
            case 4:
                DeleteVDConfirmationDialogFragment deleteVDConfirmationDialogFragment = (DeleteVDConfirmationDialogFragment) obj;
                deleteVDConfirmationDialogFragment.N = (dagger.android.c) m3Var.C0.get();
                deleteVDConfirmationDialogFragment.P = w1Var.Z7;
                break;
            default:
                SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment = (SaveRecipientDetailsBottomDialogFragment) obj;
                saveRecipientDetailsBottomDialogFragment.x1 = (dagger.android.c) m3Var.C0.get();
                saveRecipientDetailsBottomDialogFragment.A1 = w1Var.z5;
                saveRecipientDetailsBottomDialogFragment.e2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                saveRecipientDetailsBottomDialogFragment.f2 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                break;
        }
    }
}
