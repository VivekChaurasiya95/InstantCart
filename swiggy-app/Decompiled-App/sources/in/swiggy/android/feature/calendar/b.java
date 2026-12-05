package in.swiggy.android.feature.calendar;

import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import com.facebook.appevents.internal.e;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47810a;
    public final /* synthetic */ CalendarBottomSheetFragment b;

    public /* synthetic */ b(CalendarBottomSheetFragment calendarBottomSheetFragment, int i2) {
        this.f47810a = i2;
        this.b = calendarBottomSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f47810a;
        CalendarBottomSheetFragment calendarBottomSheetFragment = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                int i4 = CalendarBottomSheetFragment.Y;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e.e(ThemeColorMode.Light, g.d(-1043894007, new b(calendarBottomSheetFragment, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                int i5 = CalendarBottomSheetFragment.Y;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    CalendarData calendarDataJ3 = calendarBottomSheetFragment.x1().J3();
                    in.swiggy.android.feature.calendar.viewmodel.a aVar = calendarBottomSheetFragment.x1().f47820i;
                    if (aVar == null) {
                        Intrinsics.l("calendarDataModel");
                        throw null;
                    }
                    int i6 = aVar.f47829h;
                    in.swiggy.android.feature.calendar.viewmodel.a aVar2 = calendarBottomSheetFragment.x1().f47820i;
                    if (aVar2 == null) {
                        Intrinsics.l("calendarDataModel");
                        throw null;
                    }
                    ArrayList arrayList = aVar2.f47824c;
                    in.swiggy.android.feature.calendar.viewmodel.a aVar3 = calendarBottomSheetFragment.x1().f47820i;
                    if (aVar3 == null) {
                        Intrinsics.l("calendarDataModel");
                        throw null;
                    }
                    int i7 = aVar3.f47833l;
                    in.swiggy.android.feature.calendar.viewmodel.a aVar4 = calendarBottomSheetFragment.x1().f47820i;
                    if (aVar4 == null) {
                        Intrinsics.l("calendarDataModel");
                        throw null;
                    }
                    in.swiggy.android.dls.compose.filterchip.c cVar = aVar4.f47834m;
                    boolean zI = i0Var2.i(calendarBottomSheetFragment);
                    Object objU = i0Var2.U();
                    if (zI || objU == l.f6605a) {
                        objU = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(calendarBottomSheetFragment, 12);
                        i0Var2.t0(objU);
                    }
                    i.d(calendarDataJ3, i6, arrayList, i7, cVar, (Function0) objU, calendarBottomSheetFragment.x1().f47821j, null, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }
}
