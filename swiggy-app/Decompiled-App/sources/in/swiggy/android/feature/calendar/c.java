package in.swiggy.android.feature.calendar;

import androidx.lifecycle.ViewModelProvider;
import dagger.internal.e;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CalendarBottomSheetFragment f47811a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CalendarBottomSheetFragment f47812c;

    public c(CalendarBottomSheetFragment calendarBottomSheetFragment, f fVar, CalendarBottomSheetFragment calendarBottomSheetFragment2) {
        this.f47811a = calendarBottomSheetFragment;
        this.b = fVar;
        this.f47812c = calendarBottomSheetFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e eVar = this.f47812c.W;
        if (eVar != null) {
            return new ViewModelProvider(this.f47811a, new i(eVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
