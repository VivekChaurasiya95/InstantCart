package androidx.loader.app;

import androidx.collection.a1;
import androidx.lifecycle.ViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class e extends ViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f10887c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f10888a = new a1(0);
    public boolean b = false;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        a1 a1Var = this.f10888a;
        int iE = a1Var.e();
        for (int i2 = 0; i2 < iE; i2++) {
            b bVar = (b) a1Var.f(i2);
            com.google.android.gms.auth.api.signin.internal.c cVar = bVar.f10884a;
            cVar.a();
            cVar.f20510c = true;
            c cVar2 = bVar.f10885c;
            if (cVar2 != null) {
                bVar.removeObserver(cVar2);
            }
            b bVar2 = cVar.f20509a;
            if (bVar2 == null) {
                defpackage.e.f("No listener register");
                return;
            }
            if (bVar2 != bVar) {
                com.google.gson.internal.c.t("Attempting to unregister the wrong listener");
                return;
            }
            cVar.f20509a = null;
            if (cVar2 != null) {
                boolean z = cVar2.b;
            }
            cVar.f20511d = true;
            cVar.b = false;
            cVar.f20510c = false;
            cVar.f20512e = false;
        }
        int i3 = a1Var.f2101d;
        Object[] objArr = a1Var.f2100c;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        a1Var.f2101d = 0;
        a1Var.f2099a = false;
    }
}
