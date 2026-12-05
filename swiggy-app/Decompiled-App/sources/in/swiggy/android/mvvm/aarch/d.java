package in.swiggy.android.mvvm.aarch;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MvvmDialogFragment f57514a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MvvmDialogFragment f57515c;

    public d(MvvmDialogFragment mvvmDialogFragment, kotlin.jvm.internal.f fVar, MvvmDialogFragment mvvmDialogFragment2) {
        this.f57514a = mvvmDialogFragment;
        this.b = fVar;
        this.f57515c = mvvmDialogFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f57515c.P;
        if (aVar != null) {
            return new ViewModelProvider(this.f57514a, new i(aVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
