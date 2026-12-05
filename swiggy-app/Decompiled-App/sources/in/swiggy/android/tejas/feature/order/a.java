package in.swiggy.android.tejas.feature.order;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.k;
import in.swiggy.android.tejas.feature.order.model.network.m;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import in.swiggy.android.tejas.feature.recommends.i;
import io.reactivex.t;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements io.reactivex.functions.c, io.reactivex.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66146a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ a(int i2, Function1 function1) {
        this.f66146a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f66146a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                obj.getClass();
                return (in.swiggy.android.tejas.feature.order.model.network.serialized.c) ((in.swiggy.android.tejas.feature.dishfirst.b) function1).invoke(obj);
            case 1:
                obj.getClass();
                return (m) ((in.swiggy.android.swiggylynx.webchromeclient.a) function1).invoke(obj);
            case 2:
            case 3:
            case 4:
            case 7:
            case 22:
            case 25:
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            default:
                obj.getClass();
                return (k) ((in.swiggy.android.tejas.payment.manager.a) function1).invoke(obj);
            case 5:
                obj.getClass();
                return (List) ((in.swiggy.android.tejas.feature.dishfirst.b) function1).invoke(obj);
            case 6:
                obj.getClass();
                return (DashOrderDetails) ((in.swiggy.android.swiggylynx.webchromeclient.a) function1).invoke(obj);
            case 8:
                obj.getClass();
                return (i) ((in.swiggy.android.tejas.feature.dishfirst.b) function1).invoke(obj);
            case 9:
                obj.getClass();
                return (in.swiggy.android.tejas.f) ((in.swiggy.android.tejas.feature.relevance.a) function1).invoke(obj);
            case 10:
                obj.getClass();
                return (t) ((in.swiggy.android.tejas.feature.relevance.a) function1).invoke(obj);
            case 11:
                obj.getClass();
                return (t) ((in.swiggy.android.tejas.feature.search.a) function1).invoke(obj);
            case 12:
                obj.getClass();
                return (in.swiggy.android.tejas.f) ((in.swiggy.android.tejas.feature.search.a) function1).invoke(obj);
            case 13:
                obj.getClass();
                return (t) ((in.swiggy.android.tejas.feature.search.a) function1).invoke(obj);
            case 14:
                obj.getClass();
                return (in.swiggy.android.tejas.f) ((in.swiggy.android.tejas.feature.search.a) function1).invoke(obj);
            case 15:
                obj.getClass();
                return (t) ((in.swiggy.android.tejas.feature.search.a) function1).invoke(obj);
            case 16:
                obj.getClass();
                return (in.swiggy.android.tejas.f) ((in.swiggy.android.tejas.feature.search.a) function1).invoke(obj);
            case 17:
                obj.getClass();
                return (t) ((in.swiggy.android.tejas.feature.search.a) function1).invoke(obj);
            case 18:
                obj.getClass();
                return (in.swiggy.android.tejas.f) ((in.swiggy.android.tejas.feature.search.a) function1).invoke(obj);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                obj.getClass();
                return (in.swiggy.android.tejas.f) ((in.swiggy.android.swiggylynx.webchromeclient.a) function1).invoke(obj);
            case 20:
                obj.getClass();
                return (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.feature.timeline.a) function1).invoke(obj);
            case 21:
                obj.getClass();
                return (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.feature.timeline.a) function1).invoke(obj);
            case 23:
                obj.getClass();
                return (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.feature.tracking.a) function1).invoke(obj);
            case 24:
                obj.getClass();
                return (in.swiggy.android.tejas.feature.tracking.model.consumable.c) ((in.swiggy.android.swiggylynx.webchromeclient.a) function1).invoke(obj);
            case 26:
                obj.getClass();
                return (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.feature.tracking.a) function1).invoke(obj);
            case 28:
                obj.getClass();
                return (List) ((in.swiggy.android.swiggylynx.webchromeclient.a) function1).invoke(obj);
        }
    }

    @Override // io.reactivex.functions.d
    public boolean test(Object obj) {
        int i2 = this.f66146a;
        Function1 function1 = this.b;
        switch (i2) {
            case 2:
                obj.getClass();
                return ((Boolean) ((in.swiggy.android.tejas.feature.dishfirst.b) function1).invoke(obj)).booleanValue();
            case 3:
                obj.getClass();
                return ((Boolean) ((in.swiggy.android.tejas.feature.dishfirst.b) function1).invoke(obj)).booleanValue();
            case 4:
                obj.getClass();
                return ((Boolean) ((in.swiggy.android.tejas.feature.dishfirst.b) function1).invoke(obj)).booleanValue();
            case 7:
                obj.getClass();
                return ((Boolean) ((in.swiggy.android.tejas.feature.dishfirst.b) function1).invoke(obj)).booleanValue();
            case 22:
                obj.getClass();
                return ((Boolean) ((in.swiggy.android.tejas.feature.tracking.a) function1).invoke(obj)).booleanValue();
            case 25:
                obj.getClass();
                return ((Boolean) ((in.swiggy.android.tejas.feature.tracking.a) function1).invoke(obj)).booleanValue();
            default:
                obj.getClass();
                return ((Boolean) ((in.swiggy.android.tejas.feature.tracking.a) function1).invoke(obj)).booleanValue();
        }
    }
}
