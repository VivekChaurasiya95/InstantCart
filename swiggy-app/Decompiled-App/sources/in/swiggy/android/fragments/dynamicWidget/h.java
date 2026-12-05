package in.swiggy.android.fragments.dynamicWidget;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.dagger.a2;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DynamicWidgetFragment f51408a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DynamicWidgetFragment f51409c;

    public h(DynamicWidgetFragment dynamicWidgetFragment, kotlin.jvm.internal.f fVar, DynamicWidgetFragment dynamicWidgetFragment2) {
        this.f51408a = dynamicWidgetFragment;
        this.b = fVar;
        this.f51409c = dynamicWidgetFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a2 a2Var = this.f51409c.k2;
        if (a2Var != null) {
            return new ViewModelProvider(this.f51408a, new i(a2Var)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
