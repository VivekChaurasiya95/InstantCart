package in.swiggy.android.swiggylynx.ui.fragment;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LynxFragment f65974a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LynxFragment f65975c;

    public k(LynxFragment lynxFragment, kotlin.jvm.internal.f fVar, LynxFragment lynxFragment2) {
        this.f65974a = lynxFragment;
        this.b = fVar;
        this.f65975c = lynxFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f65975c.Q;
        if (aVar != null) {
            return new ViewModelProvider(this.f65974a, new in.swiggy.android.mvvm.utils.i(aVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
