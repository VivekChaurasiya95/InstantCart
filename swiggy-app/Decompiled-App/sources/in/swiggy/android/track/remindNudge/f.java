package in.swiggy.android.track.remindNudge;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.dagger.u;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemindNudgeBottomSheetFragment f66398a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RemindNudgeBottomSheetFragment f66399c;

    public f(RemindNudgeBottomSheetFragment remindNudgeBottomSheetFragment, kotlin.jvm.internal.f fVar, RemindNudgeBottomSheetFragment remindNudgeBottomSheetFragment2) {
        this.f66398a = remindNudgeBottomSheetFragment;
        this.b = fVar;
        this.f66399c = remindNudgeBottomSheetFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        u uVar = this.f66399c.P;
        if (uVar != null) {
            return new ViewModelProvider(this.f66398a, new i(uVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
