package in.swiggy.android.feature.fraudDetection;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClonedAppDetectFragment f48843a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ClonedAppDetectFragment f48844c;

    public d(ClonedAppDetectFragment clonedAppDetectFragment, f fVar, ClonedAppDetectFragment clonedAppDetectFragment2) {
        this.f48843a = clonedAppDetectFragment;
        this.b = fVar;
        this.f48844c = clonedAppDetectFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.bureau.backendconfig.di.c cVar = this.f48844c.O;
        if (cVar != null) {
            return new ViewModelProvider(this.f48843a, new i(cVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
