package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.tejas.api.BaseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.k0;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class s implements in.swiggy.android.overlays.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f57856a;

    public /* synthetic */ s(w wVar) {
        this.f57856a = wVar;
    }

    @Override // in.swiggy.android.overlays.i
    public int a(int i2) {
        return this.f57856a.k5().a(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public void b(BaseException baseException) {
        ?? failure;
        Integer numValueOf = baseException != null ? Integer.valueOf(baseException.errorCode) : null;
        w wVar = this.f57856a;
        String value = wVar.L4().getValue("android_cart_clear_status_code_config");
        boolean zContains = false;
        if (numValueOf != null && value != null && !StringsKt.T(value)) {
            try {
                kotlin.k kVar = Result.b;
                JSONArray jSONArray = new JSONObject(value).getJSONArray("statusCodes");
                IntRange intRangeK = kotlin.ranges.r.k(0, jSONArray.length());
                failure = new ArrayList();
                Iterator it = intRangeK.iterator();
                while (((kotlin.ranges.j) it).hasNext()) {
                    Object objOpt = jSONArray.opt(((k0) it).nextInt());
                    Number number = objOpt instanceof Number ? (Number) objOpt : null;
                    Integer numValueOf2 = number != null ? Integer.valueOf(number.intValue()) : null;
                    if (numValueOf2 != null) {
                        failure.add(numValueOf2);
                    }
                }
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (Result.a(failure) == null) {
                zContains = ((List) failure).contains(numValueOf);
            }
        }
        if (zContains) {
            ((ICartOperationsService) wVar.A4().get()).clearAllFoodCartsForAllScopes();
        }
    }

    @Override // in.swiggy.android.overlays.i
    public String getString(int i2) {
        return this.f57856a.k5().getString(i2);
    }
}
