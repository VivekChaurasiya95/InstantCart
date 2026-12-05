package androidx.navigation.fragment;

import androidx.compose.foundation.text.e0;
import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Observer, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10976a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ j(int i2, Function1 function1) {
        this.f10976a = i2;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        switch (this.f10976a) {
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
        int i2 = this.f10976a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                return (e0) function1;
            case 1:
                return function1;
            default:
                return (in.swiggy.android.nux.loginsignup.phonenumber.d) function1;
        }
    }

    public final int hashCode() {
        switch (this.f10976a) {
            case 0:
                break;
            case 1:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i2 = this.f10976a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((e0) function1).invoke(obj);
                break;
            case 1:
                function1.invoke(obj);
                break;
            default:
                ((in.swiggy.android.nux.loginsignup.phonenumber.d) function1).invoke(obj);
                break;
        }
    }
}
