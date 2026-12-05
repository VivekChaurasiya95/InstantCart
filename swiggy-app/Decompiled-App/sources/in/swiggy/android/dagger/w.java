package in.swiggy.android.dagger;

import androidx.fragment.app.Fragment;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.DineoutOfferDetailsBottomSheetFragment;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.fragments.actionButton.ActionButtonDialogFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.print.DocumentUploadStatusBottomSheetFragment;
import in.swiggy.android.print.FileUploadBottomSheetFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40447a = 6;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fragment f40449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.android.b f40450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f40451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40453h;

    public w(w1 w1Var, r rVar, AddressFragment addressFragment) {
        this.b = w1Var;
        this.f40450e = rVar;
        this.f40449d = addressFragment;
        int i2 = 4;
        this.f40448c = dagger.internal.b.b(new k(w1Var, this, 1, i2));
        this.f40451f = new k(w1Var, this, 2, i2);
        this.f40453h = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.f40452g = new k(w1Var, this, 0, i2);
    }

    public in.swiggy.android.dodineoutwidgets.viewmodels.offers.a a() {
        int i2 = this.f40447a;
        w1 w1Var = this.b;
        switch (i2) {
            case 2:
                break;
        }
        return new in.swiggy.android.dodineoutwidgets.viewmodels.offers.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.doutils.e((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), 0));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40447a;
        Object obj2 = this.f40451f;
        dagger.android.b bVar = this.f40450e;
        dagger.internal.e eVar = this.f40448c;
        dagger.internal.e eVar2 = this.f40453h;
        w1 w1Var = this.b;
        dagger.internal.e eVar3 = this.f40452g;
        switch (i2) {
            case 0:
                AddressFragment addressFragment = (AddressFragment) obj;
                addressFragment.O = (dagger.android.c) ((k) ((r) bVar).f40210d).get();
                addressFragment.Q = (k) eVar3;
                addressFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                addressFragment.Y = dagger.internal.b.a(w1Var.E2);
                addressFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                addressFragment.A0 = new in.swiggy.android.dochatbot.databinding.b(dagger.internal.b.a(w1Var.f40464i));
                break;
            case 1:
                ActionButtonDialogFragment actionButtonDialogFragment = (ActionButtonDialogFragment) obj;
                actionButtonDialogFragment.x1 = (dagger.android.c) ((a2) ((n) bVar).p).get();
                actionButtonDialogFragment.A1 = (k) obj2;
                actionButtonDialogFragment.c2 = (in.swiggy.android.listingkit.interfaces.k) eVar3.get();
                actionButtonDialogFragment.d2 = (in.swiggy.android.mndutils.interfaces.p) eVar.get();
                actionButtonDialogFragment.e2 = (in.swiggy.android.discovery.services.a) eVar2.get();
                actionButtonDialogFragment.f2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 2:
                DineoutOfferDetailsBottomSheetFragment dineoutOfferDetailsBottomSheetFragment = (DineoutOfferDetailsBottomSheetFragment) obj;
                dineoutOfferDetailsBottomSheetFragment.x1 = (dagger.android.c) ((a2) ((n) bVar).p).get();
                dineoutOfferDetailsBottomSheetFragment.A1 = (k) eVar3;
                dineoutOfferDetailsBottomSheetFragment.a2 = (in.swiggy.android.mndutils.interfaces.p) eVar.get();
                dineoutOfferDetailsBottomSheetFragment.b2 = (in.swiggy.android.discovery.services.a) eVar2.get();
                dineoutOfferDetailsBottomSheetFragment.c2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                dineoutOfferDetailsBottomSheetFragment.d2 = a();
                dineoutOfferDetailsBottomSheetFragment.e2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 3:
                ActionButtonDialogFragment actionButtonDialogFragment2 = (ActionButtonDialogFragment) obj;
                actionButtonDialogFragment2.x1 = (dagger.android.c) ((a2) ((l2) bVar).f39879m).get();
                actionButtonDialogFragment2.A1 = (a2) obj2;
                actionButtonDialogFragment2.c2 = (in.swiggy.android.listingkit.interfaces.k) eVar3.get();
                actionButtonDialogFragment2.d2 = (in.swiggy.android.mndutils.interfaces.p) eVar.get();
                actionButtonDialogFragment2.e2 = (in.swiggy.android.discovery.services.a) eVar2.get();
                actionButtonDialogFragment2.f2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 4:
                DineoutOfferDetailsBottomSheetFragment dineoutOfferDetailsBottomSheetFragment2 = (DineoutOfferDetailsBottomSheetFragment) obj;
                dineoutOfferDetailsBottomSheetFragment2.x1 = (dagger.android.c) ((a2) ((l2) bVar).f39879m).get();
                dineoutOfferDetailsBottomSheetFragment2.A1 = (a2) eVar3;
                dineoutOfferDetailsBottomSheetFragment2.a2 = (in.swiggy.android.mndutils.interfaces.p) eVar.get();
                dineoutOfferDetailsBottomSheetFragment2.b2 = (in.swiggy.android.discovery.services.a) eVar2.get();
                dineoutOfferDetailsBottomSheetFragment2.c2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                dineoutOfferDetailsBottomSheetFragment2.d2 = a();
                dineoutOfferDetailsBottomSheetFragment2.e2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 5:
                FileUploadBottomSheetFragment fileUploadBottomSheetFragment = (FileUploadBottomSheetFragment) obj;
                fileUploadBottomSheetFragment.x1 = (dagger.android.c) ((o0) eVar3).get();
                fileUploadBottomSheetFragment.A1 = (o0) eVar2;
                fileUploadBottomSheetFragment.Z1 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                fileUploadBottomSheetFragment.a2 = (in.swiggy.android.feature.print.b) eVar.get();
                fileUploadBottomSheetFragment.b2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                break;
            case 6:
                MenuOutletSelectorFragment menuOutletSelectorFragment = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment.x1 = (dagger.android.c) ((v2) obj2).R.get();
                menuOutletSelectorFragment.A1 = (v3) eVar3;
                menuOutletSelectorFragment.b2 = (in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a) eVar2.get();
                menuOutletSelectorFragment.c2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 7:
                DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = (DocumentUploadStatusBottomSheetFragment) obj;
                documentUploadStatusBottomSheetFragment.x1 = (dagger.android.c) ((f3) eVar3).get();
                documentUploadStatusBottomSheetFragment.A1 = (f3) eVar2;
                documentUploadStatusBottomSheetFragment.Z1 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                documentUploadStatusBottomSheetFragment.a2 = dagger.internal.b.a(w1Var.t);
                documentUploadStatusBottomSheetFragment.b2 = (in.swiggy.android.feature.print.b) eVar.get();
                break;
            case 8:
                DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment2 = (DocumentUploadStatusBottomSheetFragment) obj;
                documentUploadStatusBottomSheetFragment2.x1 = (dagger.android.c) ((f3) eVar3).get();
                documentUploadStatusBottomSheetFragment2.A1 = (f3) eVar2;
                documentUploadStatusBottomSheetFragment2.Z1 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                documentUploadStatusBottomSheetFragment2.a2 = dagger.internal.b.a(w1Var.t);
                documentUploadStatusBottomSheetFragment2.b2 = (in.swiggy.android.feature.print.b) eVar.get();
                break;
            default:
                MenuOutletSelectorFragment menuOutletSelectorFragment2 = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment2.x1 = (dagger.android.c) ((x2) obj2).h0.get();
                menuOutletSelectorFragment2.A1 = (q4) eVar3;
                menuOutletSelectorFragment2.b2 = (in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a) eVar2.get();
                menuOutletSelectorFragment2.c2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
        }
    }

    public w(w1 w1Var, n nVar, ActionButtonDialogFragment actionButtonDialogFragment) {
        this.b = w1Var;
        this.f40450e = nVar;
        this.f40449d = actionButtonDialogFragment;
        int i2 = 20;
        this.f40451f = new k(w1Var, this, 0, i2);
        this.f40448c = dagger.internal.b.b(new k(w1Var, this, 2, i2));
        this.f40452g = dagger.internal.b.b(new k(w1Var, this, 1, i2));
        this.f40453h = dagger.internal.b.b(new k(w1Var, this, 3, i2));
    }

    public w(w1 w1Var, j1 j1Var, v2 v2Var, MenuOutletSelectorFragment menuOutletSelectorFragment) {
        this.b = w1Var;
        this.f40450e = j1Var;
        this.f40451f = v2Var;
        this.f40449d = menuOutletSelectorFragment;
        int i2 = 17;
        this.f40448c = dagger.internal.f.a(new v3(w1Var, this, 1, i2));
        this.f40452g = new v3(w1Var, this, 0, i2);
        this.f40453h = dagger.internal.b.b(new v3(w1Var, this, 2, i2));
    }

    public w(w1 w1Var, j1 j1Var, x2 x2Var, MenuOutletSelectorFragment menuOutletSelectorFragment) {
        this.b = w1Var;
        this.f40450e = j1Var;
        this.f40451f = x2Var;
        this.f40449d = menuOutletSelectorFragment;
        int i2 = 14;
        this.f40448c = dagger.internal.f.a(new q4(w1Var, this, 1, i2));
        this.f40452g = new q4(w1Var, this, 0, i2);
        this.f40453h = dagger.internal.b.b(new q4(w1Var, this, 2, i2));
    }

    public w(w1 w1Var, l2 l2Var, DineoutOfferDetailsBottomSheetFragment dineoutOfferDetailsBottomSheetFragment) {
        this.b = w1Var;
        this.f40450e = l2Var;
        this.f40449d = dineoutOfferDetailsBottomSheetFragment;
        int i2 = 6;
        this.f40448c = dagger.internal.b.b(new a2(w1Var, this, 2, i2));
        this.f40451f = dagger.internal.b.b(new a2(w1Var, this, 1, i2));
        this.f40452g = new a2(w1Var, this, 0, i2);
        this.f40453h = dagger.internal.b.b(new a2(w1Var, this, 3, i2));
    }

    public w(w1 w1Var, l2 l2Var, ActionButtonDialogFragment actionButtonDialogFragment) {
        this.b = w1Var;
        this.f40450e = l2Var;
        this.f40449d = actionButtonDialogFragment;
        int i2 = 4;
        this.f40451f = new a2(w1Var, this, 0, i2);
        this.f40448c = dagger.internal.b.b(new a2(w1Var, this, 2, i2));
        this.f40452g = dagger.internal.b.b(new a2(w1Var, this, 1, i2));
        this.f40453h = dagger.internal.b.b(new a2(w1Var, this, 3, i2));
    }

    public w(w1 w1Var, n nVar, DineoutOfferDetailsBottomSheetFragment dineoutOfferDetailsBottomSheetFragment) {
        this.b = w1Var;
        this.f40450e = nVar;
        this.f40449d = dineoutOfferDetailsBottomSheetFragment;
        int i2 = 22;
        this.f40448c = dagger.internal.b.b(new k(w1Var, this, 2, i2));
        this.f40451f = dagger.internal.b.b(new k(w1Var, this, 1, i2));
        this.f40452g = new k(w1Var, this, 0, i2);
        this.f40453h = dagger.internal.b.b(new k(w1Var, this, 3, i2));
    }

    public w(w1 w1Var, s0 s0Var, DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment) {
        this.b = w1Var;
        this.f40450e = s0Var;
        this.f40449d = documentUploadStatusBottomSheetFragment;
        int i2 = 18;
        this.f40451f = new f3(w1Var, s0Var, this, 1, i2);
        this.f40452g = new f3(w1Var, s0Var, this, 0, i2);
        this.f40448c = dagger.internal.b.b(new f3(w1Var, s0Var, this, 3, i2));
        this.f40453h = new f3(w1Var, s0Var, this, 2, i2);
    }

    public w(w1 w1Var, l lVar, FileUploadBottomSheetFragment fileUploadBottomSheetFragment) {
        this.b = w1Var;
        this.f40450e = lVar;
        this.f40449d = fileUploadBottomSheetFragment;
        int i2 = 15;
        this.f40451f = new o0(w1Var, lVar, this, 1, i2);
        this.f40452g = new o0(w1Var, lVar, this, 0, i2);
        this.f40448c = dagger.internal.b.b(new o0(w1Var, lVar, this, 3, i2));
        this.f40453h = new o0(w1Var, lVar, this, 2, i2);
    }

    public w(w1 w1Var, l lVar, DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment) {
        this.b = w1Var;
        this.f40450e = lVar;
        this.f40449d = documentUploadStatusBottomSheetFragment;
        int i2 = 19;
        this.f40451f = new f3(w1Var, lVar, this, 1, i2);
        this.f40452g = new f3(w1Var, lVar, this, 0, i2);
        this.f40448c = dagger.internal.b.b(new f3(w1Var, lVar, this, 3, i2));
        this.f40453h = new f3(w1Var, lVar, this, 2, i2);
    }
}
