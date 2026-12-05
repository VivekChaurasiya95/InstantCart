package in.swiggy.android.dagger;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n8 implements kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.menuv2.service.a f40042a;

    public n8(in.swiggy.android.feature.menuv2.service.a aVar) {
        this.f40042a = aVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n8) {
            return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        return new FunctionReferenceImpl(2, this.f40042a, in.swiggy.android.feature.menuv2.service.a.class, CLConstants.CRED_SUB_TYPE_MANDATE_CREATE, "create(Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;Z)Lin/swiggy/dls/common_component_kit/model/NudgeCallOutDataModel;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
