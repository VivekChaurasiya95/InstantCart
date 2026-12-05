package in.swiggy.android.dodigitalmenu.ui.bottomsheet;

import androidx.lifecycle.ViewModelProvider;
import com.facebook.appevents.internal.e;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TablePinBottomSheetFragment f46088a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TablePinBottomSheetFragment f46089c;

    public d(TablePinBottomSheetFragment tablePinBottomSheetFragment, f fVar, TablePinBottomSheetFragment tablePinBottomSheetFragment2) {
        this.f46088a = tablePinBottomSheetFragment;
        this.b = fVar;
        this.f46089c = tablePinBottomSheetFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.bureau.backendconfig.di.c cVar = this.f46089c.V;
        if (cVar != null) {
            return new ViewModelProvider(this.f46088a, new i(cVar)).get(e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
