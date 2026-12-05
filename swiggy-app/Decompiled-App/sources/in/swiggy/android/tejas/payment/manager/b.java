package in.swiggy.android.tejas.payment.manager;

import androidx.compose.runtime.h1;
import androidx.compose.ui.text.u;
import androidx.compose.ui.text.v;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.k;
import in.swiggy.android.viewmodels.g;
import in.swiggy.android.web.tejas.resources.n;
import in.swiggy.android.web.tejas.resources.p;
import in.swiggy.android.widget.dish.compose.factory.j;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import in.swiggy.android.widget.grid.restaurant.collection.item.compose.h;
import in.swiggy.android.widget.meals.compose.factory.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okio.BufferedSource;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements io.reactivex.functions.c, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66156a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f66156a = i2;
        this.b = obj;
    }

    public void a(v vVar) {
        String str;
        Function1 function1;
        h1 h1Var = (h1) this.b;
        vVar.getClass();
        u uVar = vVar instanceof u ? (u) vVar : null;
        if (uVar == null || (str = uVar.f8677a) == null || (function1 = (Function1) h1Var.getValue()) == null) {
            return;
        }
        function1.invoke(str);
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f66156a;
        Object obj2 = this.b;
        switch (i2) {
            case 7:
                ((in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.b) obj2).invoke(obj);
                break;
            case 8:
                ((in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.b) obj2).invoke(obj);
                break;
            case 9:
                ((in.swiggy.android.widget.animated.carousel.compose.factory.a) obj2).invoke(obj);
                break;
            case 10:
                ((androidx.compose.animation.core.a) obj2).invoke(obj);
                break;
            case 11:
                ((j) obj2).invoke(obj);
                break;
            case 12:
                ((h) obj2).invoke(obj);
                break;
            case 13:
                ((h) obj2).invoke(obj);
                break;
            case 14:
            case 15:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            case 20:
            default:
                ((in.swiggy.android.widget.multisizemxn.b) obj2).invoke(obj);
                break;
            case 16:
                ((in.swiggy.android.widget.faq.compose.a) obj2).invoke(obj);
                break;
            case 17:
                ((b0) obj2).invoke(obj);
                break;
            case 18:
                ((f) obj2).invoke(obj);
                break;
            case 21:
                ((in.swiggy.android.widget.meals.compose.factory.d) obj2).invoke(obj);
                break;
            case 22:
                ((in.swiggy.android.widget.menu.combo.item.compose.factory.b) obj2).invoke(obj);
                break;
            case 23:
                ((f) obj2).invoke(obj);
                break;
            case 24:
                ((in.swiggy.android.widget.menu.combo.item.compose.factory.b) obj2).invoke(obj);
                break;
            case 25:
                ((f) obj2).invoke(obj);
                break;
            case 26:
                ((in.swiggy.android.widget.faq.compose.a) obj2).invoke(obj);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((j) obj2).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f66156a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                obj.getClass();
                return (k) ((a) obj2).invoke(obj);
            case 1:
                obj.getClass();
                return (k) ((a) obj2).invoke(obj);
            case 2:
                obj.getClass();
                return (BufferedSource) ((in.swiggy.android.swiggylynx.webchromeclient.a) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (org.reactivestreams.a) ((n) obj2).invoke(obj);
            case 5:
                obj.getClass();
                return (p) ((g) obj2).invoke(obj);
            case 6:
                obj.getClass();
                return (org.reactivestreams.a) ((n) obj2).invoke(obj);
            case 14:
                obj.getClass();
                return (Unit) ((b0) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (Unit) ((b0) obj2).invoke(obj);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                obj.getClass();
                return (Unit) ((b0) obj2).invoke(obj);
            default:
                obj.getClass();
                return (Unit) ((b0) obj2).invoke(obj);
        }
    }
}
