package in.swiggy.android.dinersone.ui.bookingDeals;

import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.perfmetrics.b;
import in.swiggy.android.perfmetrics.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41573a;
    public final /* synthetic */ BookingCardListFragment b;

    public /* synthetic */ a(BookingCardListFragment bookingCardListFragment, int i2) {
        this.f41573a = i2;
        this.b = bookingCardListFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f41573a;
        BookingCardListFragment bookingCardListFragment = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj).getClass();
                int i3 = BookingCardListFragment.A0;
                in.swiggy.android.dobookinglist.viewmodels.a aVar = (in.swiggy.android.dobookinglist.viewmodels.a) bookingCardListFragment.u1();
                String str = aVar.f45360d;
                str.getClass();
                b bVar = h.f62120a;
                com.swiggy.gandalf.widgets.v2.h.A("-", str);
                aVar.f45365i.f(false);
                aVar.R3();
                return Unit.f87273a;
            default:
                u4 u4Var = (u4) obj;
                int i4 = BookingCardListFragment.A0;
                u4Var.getClass();
                if (u4Var instanceof r0) {
                    in.swiggy.android.discovery.services.a aVar2 = bookingCardListFragment.c0;
                    if (aVar2 == null) {
                        Intrinsics.l("clickNavigatorService");
                        throw null;
                    }
                    r0 r0Var = (r0) u4Var;
                    aVar2.c(r0Var.f57366a, null, r0Var.b);
                }
                return Unit.f87273a;
        }
    }
}
