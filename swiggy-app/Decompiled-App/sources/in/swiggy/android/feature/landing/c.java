package in.swiggy.android.feature.landing;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.work.impl.model.p;
import com.google.android.material.shape.q;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.o2;
import in.swiggy.android.commonapp.databinding.p2;
import in.swiggy.android.commonapp.databinding.r2;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonType;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f49247a;
    public final ObservableBoolean b = new ObservableBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commonapp.databinding.f f49248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f49249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HomeActivity f49250e;

    public static final androidx.compose.runtime.internal.b a(c cVar, r2 r2Var, CroutonType croutonType) {
        switch (b.f49246a[croutonType.ordinal()]) {
            case 1:
                androidx.compose.runtime.internal.b bVar = r2Var.z.w;
                bVar.getClass();
                return bVar;
            case 2:
                androidx.compose.runtime.internal.b bVar2 = r2Var.A.w;
                bVar2.getClass();
                return bVar2;
            case 3:
                androidx.compose.runtime.internal.b bVar3 = r2Var.E.w;
                bVar3.getClass();
                return bVar3;
            case 4:
                androidx.compose.runtime.internal.b bVar4 = r2Var.C.w;
                bVar4.getClass();
                return bVar4;
            case 5:
                androidx.compose.runtime.internal.b bVar5 = r2Var.B.w;
                bVar5.getClass();
                return bVar5;
            case 6:
                androidx.compose.runtime.internal.b bVar6 = r2Var.x.w;
                bVar6.getClass();
                return bVar6;
            case 7:
                androidx.compose.runtime.internal.b bVar7 = r2Var.y.w;
                bVar7.getClass();
                return bVar7;
            case 8:
                androidx.compose.runtime.internal.b bVar8 = r2Var.z.y;
                bVar8.getClass();
                return bVar8;
            default:
                p.j();
                return null;
        }
    }

    public final r2 b() {
        o2 o2Var;
        androidx.compose.runtime.internal.b bVar;
        in.swiggy.android.commonapp.databinding.f fVar = this.f49248c;
        z zVar = (fVar == null || (o2Var = fVar.Y) == null || (bVar = o2Var.w) == null) ? null : (z) bVar.b;
        p2 p2Var = zVar instanceof p2 ? (p2) zVar : null;
        if (p2Var != null) {
            return p2Var.x;
        }
        return null;
    }
}
