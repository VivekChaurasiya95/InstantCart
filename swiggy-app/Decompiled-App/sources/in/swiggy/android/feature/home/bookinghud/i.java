package in.swiggy.android.feature.home.bookinghud;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.m;
import androidx.databinding.n;

/* JADX INFO: loaded from: classes.dex */
public final class i extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49013a;
    public final /* synthetic */ j b;

    public /* synthetic */ i(j jVar, int i2) {
        this.f49013a = i2;
        this.b = jVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        int i3 = this.f49013a;
        j jVar = this.b;
        nVar.getClass();
        switch (i3) {
            case 0:
                in.swiggy.android.feature.bottombar.a aVar = jVar.q;
                if (aVar != null && jVar.f49017e.b) {
                    ObservableBoolean observableBoolean = aVar.b;
                    if (observableBoolean.b) {
                        observableBoolean.f(false);
                    }
                }
                break;
            case 1:
                ObservableInt observableInt = jVar.f49018f;
                if (observableInt != null && jVar.f49017e.b && observableInt.b != 8) {
                    observableInt.f(8);
                }
                break;
            case 2:
                in.swiggy.android.feature.bottombar.a aVar2 = jVar.f49019g;
                if (aVar2 != null) {
                    ObservableBoolean observableBoolean2 = aVar2.b;
                    if (jVar.f49017e.b && observableBoolean2.b) {
                        observableBoolean2.f(false);
                        break;
                    }
                }
                break;
            default:
                jVar.b();
                break;
        }
    }
}
