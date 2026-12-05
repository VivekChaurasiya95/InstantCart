package in.swiggy.android.searchsuggestion;

import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class z implements io.reactivex.functions.b, io.reactivex.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64230a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ z(int i2, Function1 function1) {
        this.f64230a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) throws JSONException {
        int i2 = this.f64230a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((b0) function1).invoke(obj);
                break;
            case 1:
                ((a0) function1).invoke(obj);
                break;
            case 2:
            default:
                ((d0) function1).invoke(obj);
                break;
            case 3:
                ((b0) function1).invoke(obj);
                break;
            case 4:
                ((in.swiggy.android.referral.c) function1).invoke(obj);
                break;
            case 5:
                ((in.swiggy.android.orderdetails.viewmodel.account.c) function1).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f64230a;
        Function1 function1 = this.b;
        switch (i2) {
            case 2:
                obj.getClass();
                return (in.swiggy.android.searchkit.h) ((a0) function1).invoke(obj);
            default:
                obj.getClass();
                return (in.swiggy.android.searchkit.h) ((in.swiggy.address.formV2.ui.common.c) function1).invoke(obj);
        }
    }
}
