package in.swiggy.android.feature.filters.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import com.facebook.internal.x;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.w;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48786a;
    public final /* synthetic */ h b;

    public /* synthetic */ e(h hVar, int i2) {
        this.f48786a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f48786a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.repositories.listing.c cVar = (in.swiggy.android.repositories.listing.c) obj;
                boolean z = cVar instanceof in.swiggy.android.repositories.listing.b;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (z) {
                    x.L(new com.airbnb.lottie.e(7, hVar, hVar.s4().a()), 400L, timeUnit, io.reactivex.android.schedulers.b.a());
                } else {
                    if (!(cVar instanceof in.swiggy.android.repositories.listing.a)) {
                        p.j();
                        return null;
                    }
                    x.L(new com.airbnb.lottie.e(8, hVar, cVar), 400L, timeUnit, io.reactivex.android.schedulers.b.a());
                }
                hVar.f4().getString(m.firebase_api_success_attribute_value);
                if (!com.bumptech.glide.d.a0(hVar.B)) {
                    String strI4 = hVar.i4();
                    hVar.s.g(com.bumptech.glide.d.a0(hVar.B) ? "" : hVar.f30504l.d(in.swiggy.android.base.f.firebase_screen_load_trace, hVar.B.toLowerCase()));
                    hVar.s.getClass();
                    hVar.s.g(strI4);
                }
                return Unit.f87273a;
            case 1:
                d dVar = (d) obj;
                dVar.getClass();
                hVar.b2.invoke(dVar, 0);
                ObservableInt observableInt = hVar.Y;
                observableInt.f(-1);
                observableInt.f(0);
                ObservableBoolean observableBoolean = hVar.X1;
                observableBoolean.f(true);
                observableBoolean.b();
                return Unit.f87273a;
            case 2:
                a aVar = (a) obj;
                aVar.getClass();
                for (in.swiggy.android.tejas.oldapi.models.listing.e eVar : hVar.e1) {
                    if (Intrinsics.e(eVar.getTitle(), aVar.v)) {
                        in.swiggy.android.tejas.oldapi.models.listing.e.INSTANCE.getClass();
                        eVar.j(in.swiggy.android.tejas.oldapi.models.listing.e.SELECTED);
                    } else {
                        in.swiggy.android.tejas.oldapi.models.listing.e.INSTANCE.getClass();
                        eVar.j(in.swiggy.android.tejas.oldapi.models.listing.e.UNSELECTED);
                    }
                }
                for (in.swiggy.android.mvvm.base.a aVar2 : hVar.N) {
                    if (aVar2 instanceof a) {
                        ((a) aVar2).i4(false);
                    }
                }
                aVar.i4(!Intrinsics.e((Boolean) aVar.B.b, Boolean.TRUE));
                hVar.x4();
                return Unit.f87273a;
            default:
                Throwable th = (Throwable) obj;
                int i3 = m.something_went_wrong_try_again;
                hVar.x1.f(false);
                in.swiggy.android.activityservices.impl.d dVar2 = hVar.P;
                if (dVar2 != null) {
                    ((in.swiggy.android.mvvm.services.m) dVar2.f12629a).c(hVar.f4().getString(i3));
                }
                w.l("FiltersActivityViewModelV3", th);
                return Unit.f87273a;
        }
    }
}
