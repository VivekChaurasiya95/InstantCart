package in.swiggy.android.mvvm.aarch;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseMvvmActivity f57510a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseMvvmActivity f57511c;

    public b(BaseMvvmActivity baseMvvmActivity, kotlin.jvm.internal.f fVar, BaseMvvmActivity baseMvvmActivity2) {
        this.f57510a = baseMvvmActivity;
        this.b = fVar;
        this.f57511c = baseMvvmActivity2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f57511c.f57505k;
        if (aVar != null) {
            return new ViewModelProvider(this.f57510a, new i(aVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
