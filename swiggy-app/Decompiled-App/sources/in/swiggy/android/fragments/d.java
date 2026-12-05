package in.swiggy.android.fragments;

import android.content.SharedPreferences;
import in.swiggy.android.commonsui.view.illustration.o;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51379a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f51380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f51381d;

    public /* synthetic */ d(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, int i2) {
        this.f51379a = i2;
        this.b = eVar;
        this.f51380c = eVar2;
        this.f51381d = eVar3;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f51379a;
        dagger.internal.e eVar = this.f51381d;
        dagger.internal.e eVar2 = this.f51380c;
        dagger.internal.e eVar3 = this.b;
        switch (i2) {
            case 0:
                OFOEntryPointBottomDialogFragment oFOEntryPointBottomDialogFragment = (OFOEntryPointBottomDialogFragment) obj;
                dagger.android.support.a.d(oFOEntryPointBottomDialogFragment, (dagger.android.c) eVar3.get());
                dagger.android.support.a.d0(oFOEntryPointBottomDialogFragment, eVar2);
                oFOEntryPointBottomDialogFragment.Z1 = (in.swiggy.android.overlay.handler.b) eVar.get();
                break;
            default:
                in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) obj;
                fVar.r = (o) eVar3.get();
                fVar.s = (k) eVar2.get();
                fVar.t = (SharedPreferences) eVar.get();
                break;
        }
    }
}
