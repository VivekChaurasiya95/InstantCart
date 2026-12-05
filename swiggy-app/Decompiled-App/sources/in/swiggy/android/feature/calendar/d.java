package in.swiggy.android.feature.calendar;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f47813a;
    public in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f47814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CalendarData f47815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f47816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f47817f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.feature.calendar.viewmodel.a f47820i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f47818g = new MutableLiveData(Boolean.FALSE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f47819h = new MutableLiveData("");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.ui.bottomsheet.b f47821j = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 13);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.navigator.b f47822k = new in.swiggy.android.dodigitalmenu.navigator.b(this, 13);

    public final CalendarData J3() {
        CalendarData calendarData = this.f47815d;
        if (calendarData != null) {
            return calendarData;
        }
        Intrinsics.l("calendarData");
        throw null;
    }

    public final void K3(boolean z) {
        String str = z ? "impression-calendar-proceed-button" : "click-calendar-proceed-button";
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, this.f47817f, str, "-", String.valueOf(this.f47814c));
        in.swiggy.android.analytics.interfaces.a aVar2 = this.b;
        if (z) {
            if (aVar2 != null) {
                aVar2.a(cVarF);
                return;
            } else {
                Intrinsics.l("mSwiggyEventHandler");
                throw null;
            }
        }
        if (aVar2 != null) {
            aVar2.d(cVarF);
        } else {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
    }
}
