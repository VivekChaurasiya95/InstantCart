package in.swiggy.android.dogallery.ui;

import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Observer, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47101a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ b(int i2, Function1 function1) {
        this.f47101a = i2;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        switch (this.f47101a) {
            case 0:
                if ((obj instanceof Observer) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof Observer) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof Observer) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        int i2 = this.f47101a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                return (in.swiggy.android.dls.span.d) function1;
            case 1:
                return (in.swiggy.android.dodigitalmenu.navigator.b) function1;
            default:
                return (d) function1;
        }
    }

    public final int hashCode() {
        switch (this.f47101a) {
            case 0:
                break;
            case 1:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i2 = this.f47101a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.dls.span.d) function1).invoke(obj);
                break;
            case 1:
                ((in.swiggy.android.dodigitalmenu.navigator.b) function1).invoke(obj);
                break;
            default:
                ((d) function1).invoke(obj);
                break;
        }
    }
}
