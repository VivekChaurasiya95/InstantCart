package in.swiggy.android.feature.menuv2.service.menuclickservice;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.f;
import in.swiggy.android.cartkit.interfaces.b;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f49577a;

    public a(k kVar, in.swiggy.android.cartkit.interfaces.a aVar, in.swiggy.android.menu.impl.a aVar2, f fVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar) {
        kVar.getClass();
        aVar.getClass();
        fVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        this.f49577a = aVar2;
    }

    @Override // in.swiggy.android.cartkit.interfaces.b
    public final void s() {
        in.swiggy.android.menu.impl.a aVar = this.f49577a;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // in.swiggy.android.cartkit.interfaces.b
    public final void v(EgregiousCartComms egregiousCartComms) {
        in.swiggy.android.menu.impl.a aVar = this.f49577a;
        if (aVar != null) {
            aVar.d(egregiousCartComms);
        }
    }
}
