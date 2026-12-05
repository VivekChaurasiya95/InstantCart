package in.swiggy.android.feature.themedrop;

import android.content.SharedPreferences;
import dagger.internal.e;
import in.swiggy.android.commoninterfaces.d;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.mvvm.viewmodels.address.k;

/* JADX INFO: loaded from: classes.dex */
public final class b implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50524a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f50525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f50526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f50527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f50528f;

    public /* synthetic */ b(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, int i2) {
        this.f50524a = i2;
        this.b = eVar;
        this.f50525c = eVar2;
        this.f50526d = eVar3;
        this.f50527e = eVar4;
        this.f50528f = eVar5;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f50524a;
        e eVar = this.f50528f;
        e eVar2 = this.f50527e;
        e eVar3 = this.f50526d;
        e eVar4 = this.f50525c;
        e eVar5 = this.b;
        switch (i2) {
            case 0:
                ThemeDropPopupDialog themeDropPopupDialog = (ThemeDropPopupDialog) obj;
                dagger.android.support.a.d(themeDropPopupDialog, (dagger.android.c) eVar5.get());
                dagger.android.support.a.d0(themeDropPopupDialog, eVar4);
                themeDropPopupDialog.a2 = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                themeDropPopupDialog.b2 = (in.swiggy.android.deeplink.c) eVar2.get();
                themeDropPopupDialog.c2 = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 1:
                SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment = (SaveRecipientDetailsBottomDialogFragment) obj;
                dagger.android.support.a.d(saveRecipientDetailsBottomDialogFragment, (dagger.android.c) eVar5.get());
                dagger.android.support.a.d0(saveRecipientDetailsBottomDialogFragment, eVar4);
                saveRecipientDetailsBottomDialogFragment.e2 = (in.swiggy.android.commons.utils.a) eVar2.get();
                saveRecipientDetailsBottomDialogFragment.f2 = (d) eVar.get();
                break;
            default:
                k kVar = (k) obj;
                kVar.T = (in.swiggy.android.tejas.feature.voiceDirections.useCase.a) eVar5.get();
                kVar.U = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                kVar.V = (in.swiggy.android.repositories.interfaces.a) eVar3.get();
                kVar.W = (SharedPreferences) eVar2.get();
                kVar.X = (in.swiggy.android.analytics.newrelic.b) eVar.get();
                break;
        }
    }
}
