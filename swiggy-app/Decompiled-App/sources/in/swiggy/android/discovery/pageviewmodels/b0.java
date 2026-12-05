package in.swiggy.android.discovery.pageviewmodels;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b0 implements in.swiggy.android.commons.utils.e0, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42189a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ b0(int i2, Function0 function0) {
        this.f42189a = i2;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        switch (this.f42189a) {
            case 0:
                if ((obj instanceof in.swiggy.android.commons.utils.e0) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof in.swiggy.android.commons.utils.e0) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof in.swiggy.android.commons.utils.e0) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        int i2 = this.f42189a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                return (w) function0;
            case 1:
                return (in.swiggy.android.feature.landing.viewmodel.q) function0;
            default:
                return (in.swiggy.android.searchresults.q) function0;
        }
    }

    public final int hashCode() {
        switch (this.f42189a) {
            case 0:
                break;
            case 1:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final /* synthetic */ void run() {
        int i2 = this.f42189a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                ((w) function0).invoke();
                break;
            case 1:
                ((in.swiggy.android.feature.landing.viewmodel.q) function0).invoke();
                break;
            default:
                ((in.swiggy.android.searchresults.q) function0).invoke();
                break;
        }
    }
}
