package in.swiggy.android.commonsui.utils.dls;

import androidx.compose.material.b2;
import androidx.work.p;
import com.bumptech.glide.load.model.n;
import com.google.android.gms.maps.model.LatLng;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.dash.orderdetails.viewmodels.s;
import in.swiggy.android.dash.timeline.list.viewModel.component.k;
import in.swiggy.android.dash.timeline.list.viewModel.component.m;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import io.reactivex.t;
import java.util.List;
import java.util.Map;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements n, io.reactivex.functions.b, io.reactivex.functions.c, com.google.android.gms.maps.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32585a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f32585a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f32585a;
        Object obj2 = this.b;
        switch (i2) {
            case 1:
                ((in.swiggy.android.commonsui.ui.arch.c) obj2).invoke(obj);
                break;
            case 2:
                ((in.swiggy.android.compose.search.cart.f) obj2).invoke(obj);
                break;
            case 3:
                ((in.swiggy.android.compose.search.cart.f) obj2).invoke(obj);
                break;
            case 4:
                ((l0) obj2).invoke(obj);
                break;
            case 5:
                ((in.swiggy.android.customisationsheets.sheets.viewmodels.e) obj2).invoke(obj);
                break;
            case 6:
                ((in.swiggy.android.customisationsheets.sheets.viewmodels.f) obj2).invoke(obj);
                break;
            case 7:
                ((in.swiggy.android.customisationsheets.sheets.viewmodels.e) obj2).invoke(obj);
                break;
            case 8:
                ((androidx.compose.foundation.i) obj2).invoke(obj);
                break;
            case 9:
            case 10:
            case 12:
            case 17:
            case 18:
            default:
                ((m) obj2).invoke(obj);
                break;
            case 11:
                ((b2) obj2).invoke(obj);
                break;
            case 13:
                ((in.swiggy.android.dash.alternativeselection.c) obj2).invoke(obj);
                break;
            case 14:
                ((in.swiggy.android.dash.alternativeselection.c) obj2).invoke(obj);
                break;
            case 15:
                ((in.swiggy.android.dash.alternativeselection.e) obj2).invoke(obj);
                break;
            case 16:
                ((in.swiggy.android.dash.alternativeselection.e) obj2).invoke(obj);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((s) obj2).invoke(obj);
                break;
            case 20:
                ((s) obj2).invoke(obj);
                break;
            case 21:
                ((s) obj2).invoke(obj);
                break;
            case 22:
                ((s) obj2).invoke(obj);
                break;
            case 23:
                ((in.swiggy.android.commonsui.ui.arch.c) obj2).invoke(obj);
                break;
            case 24:
                ((in.swiggy.android.dagger.generated.c) obj2).invoke(obj);
                break;
            case 25:
                DashOrderDetails dashOrderDetails = (DashOrderDetails) obj;
                dashOrderDetails.getClass();
                ((in.swiggy.android.dash.timeline.c) obj2).e(dashOrderDetails);
                break;
            case 26:
                ((in.swiggy.android.dash.timeline.list.viewModel.e) obj2).invoke(obj);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.dash.timeline.list.viewModel.e) obj2).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f32585a;
        Object obj2 = this.b;
        switch (i2) {
            case 12:
                obj.getClass();
                return (List) ((l0) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (p) ((in.swiggy.android.dagger.generated.c) obj2).invoke(obj);
            default:
                obj.getClass();
                return (t) ((in.swiggy.android.commonsui.ui.arch.c) obj2).invoke(obj);
        }
    }

    @Override // com.google.android.gms.maps.e
    public void b(LatLng latLng) {
        k kVar = (k) this.b;
        latLng.getClass();
        kVar.f41063e.invoke(kVar.f41064f);
    }

    @Override // com.bumptech.glide.load.model.n
    public Map getHeaders() {
        return (Map) this.b;
    }
}
