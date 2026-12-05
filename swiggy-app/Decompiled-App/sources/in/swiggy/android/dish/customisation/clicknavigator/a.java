package in.swiggy.android.dish.customisation.clicknavigator;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.menucommons.ui.MenuNavEntryBottomSheetDialogFragment;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuNavEntryBottomSheetDialogFragment f43389a;
    public final MenuNavEntryBottomSheetDialogFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsFeature.interfaces.a f43390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f43391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsFeature.interfaces.a f43392e;

    public a(MenuNavEntryBottomSheetDialogFragment menuNavEntryBottomSheetDialogFragment, MenuNavEntryBottomSheetDialogFragment menuNavEntryBottomSheetDialogFragment2, in.swiggy.android.commonsFeature.interfaces.a aVar, View view, in.swiggy.android.commonsFeature.interfaces.a aVar2) {
        aVar.getClass();
        view.getClass();
        this.f43389a = menuNavEntryBottomSheetDialogFragment;
        this.b = menuNavEntryBottomSheetDialogFragment2;
        this.f43390c = aVar;
        this.f43391d = view;
        this.f43392e = aVar2;
    }

    public final void a(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        mutableLiveData.observe(this.b, new m(new in.swiggy.android.dinersone.ui.scenes.a(this, 15)));
    }
}
