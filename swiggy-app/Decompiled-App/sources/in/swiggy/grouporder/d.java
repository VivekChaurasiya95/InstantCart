package in.swiggy.grouporder;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GroupOrderInteractionFragment f84386a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GroupOrderInteractionFragment f84387c;

    public d(GroupOrderInteractionFragment groupOrderInteractionFragment, kotlin.jvm.internal.f fVar, GroupOrderInteractionFragment groupOrderInteractionFragment2) {
        this.f84386a = groupOrderInteractionFragment;
        this.b = fVar;
        this.f84387c = groupOrderInteractionFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f84387c.V;
        if (aVar != null) {
            return new ViewModelProvider(this.f84386a, new in.swiggy.android.mvvm.utils.i(aVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
