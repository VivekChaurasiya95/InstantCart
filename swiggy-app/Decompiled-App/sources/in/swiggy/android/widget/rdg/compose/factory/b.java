package in.swiggy.android.widget.rdg.compose.factory;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget.rig.compose.p0;
import in.swiggy.android.widget.rxcards.viewmodels.item.n;
import in.swiggy.android.widget.rxcards.viewmodels.rig.g;
import in.swiggy.android.widget_item_dinersone_restaurant.k;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76611a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ b(int i2, Function1 function1) {
        this.f76611a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f76611a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((a) function1).invoke(obj);
                break;
            case 1:
                ((a0) function1).invoke(obj);
                break;
            case 2:
                ((p0) function1).invoke(obj);
                break;
            case 3:
                ((n) function1).invoke(obj);
                break;
            case 4:
                ((p0) function1).invoke(obj);
                break;
            case 5:
                ((n) function1).invoke(obj);
                break;
            case 6:
                ((a0) function1).invoke(obj);
                break;
            case 7:
                ((p0) function1).invoke(obj);
                break;
            case 8:
                ((in.swiggy.android.widget.rxcards.viewmodels.rdg.d) function1).invoke(obj);
                break;
            case 9:
                ((p0) function1).invoke(obj);
                break;
            case 10:
                ((in.swiggy.android.widget.rxcards.viewmodels.rdg.f) function1).invoke(obj);
                break;
            case 11:
                ((in.swiggy.android.widget.rxcards.viewmodels.rdg.f) function1).invoke(obj);
                break;
            case 12:
                ((in.swiggy.android.widget.rxcards.viewmodels.rdg.f) function1).invoke(obj);
                break;
            case 13:
                ((in.swiggy.android.widget.rxcards.viewmodels.rdg.f) function1).invoke(obj);
                break;
            case 14:
                ((a0) function1).invoke(obj);
                break;
            case 15:
                ((p0) function1).invoke(obj);
                break;
            case 16:
                ((a0) function1).invoke(obj);
                break;
            case 17:
                ((p0) function1).invoke(obj);
                break;
            case 18:
                ((g) function1).invoke(obj);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((p0) function1).invoke(obj);
                break;
            case 20:
                ((a0) function1).invoke(obj);
                break;
            case 21:
                ((p0) function1).invoke(obj);
                break;
            case 22:
                ((p0) function1).invoke(obj);
                break;
            case 23:
                ((a0) function1).invoke(obj);
                break;
            case 24:
                ((a0) function1).invoke(obj);
                break;
            case 25:
                ((p0) function1).invoke(obj);
                break;
            case 26:
                ((k) function1).invoke(obj);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.widget_item_dinersone_restaurant_kit.b) function1).invoke(obj);
                break;
            case 28:
                ((in.swiggy.android.widget_item_dinersone_restaurant_kit.b) function1).invoke(obj);
                break;
            default:
                ((in.swiggy.android.widget_item_dinersone_restaurant_kit.b) function1).invoke(obj);
                break;
        }
    }
}
