package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements io.reactivex.functions.b, io.reactivex.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57844a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ f(int i2, Function1 function1) {
        this.f57844a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) throws Exception {
        int i2 = this.f57844a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((HomeActivityViewModel$subscribeAndSendLoginEvent$1) function1).invoke(obj);
                break;
            case 1:
                ((e) function1).invoke(obj);
                break;
            case 2:
                ((in.swiggy.android.analytics.newrelic.h) function1).invoke(obj);
                break;
            case 3:
            default:
                ((t) function1).invoke(obj);
                break;
            case 4:
                ((e) function1).invoke(obj);
                break;
            case 5:
                ((in.swiggy.android.analytics.newrelic.h) function1).invoke(obj);
                break;
            case 6:
                ((e) function1).invoke(obj);
                break;
            case 7:
                ((in.swiggy.android.analytics.newrelic.h) function1).invoke(obj);
                break;
            case 8:
                ((in.swiggy.android.analytics.newrelic.h) function1).invoke(obj);
                break;
            case 9:
                ((e) function1).invoke(obj);
                break;
            case 10:
                ((in.swiggy.android.analytics.newrelic.h) function1).invoke(obj);
                break;
            case 11:
                ((e) function1).invoke(obj);
                break;
            case 12:
                ((in.swiggy.android.analytics.newrelic.h) function1).invoke(obj);
                break;
            case 13:
                ((e) function1).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.d
    public boolean test(Object obj) {
        androidx.compose.foundation.y yVar = (androidx.compose.foundation.y) this.b;
        obj.getClass();
        return ((Boolean) yVar.invoke(obj)).booleanValue();
    }
}
