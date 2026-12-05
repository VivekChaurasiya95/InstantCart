package in.swiggy.android.dish.dishviewmodels;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43559a;

    public /* synthetic */ f0(int i2) {
        this.f43559a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        String name2;
        String name3;
        String name4;
        switch (this.f43559a) {
            case 0:
                in.swiggy.android.commons.utils.w.l("GridDishItemViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commons.utils.w.l("GridDishItemViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 2:
                Throwable th = (Throwable) obj;
                if (p0.class.isAnonymousClass()) {
                    name = p0.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = p0.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, th);
                return Unit.f87273a;
            case 3:
                Throwable th2 = (Throwable) obj;
                if (p0.class.isAnonymousClass()) {
                    name2 = p0.class.getName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(name2.length() - 23, name2.length());
                    }
                } else {
                    name2 = p0.class.getSimpleName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name2, th2);
                return Unit.f87273a;
            case 4:
                Throwable th3 = (Throwable) obj;
                if (in.swiggy.android.dish.pdp.viewmodels.h.class.isAnonymousClass()) {
                    name3 = in.swiggy.android.dish.pdp.viewmodels.h.class.getName();
                    if (name3.length() > 23) {
                        name3 = name3.substring(name3.length() - 23, name3.length());
                    }
                } else {
                    name3 = in.swiggy.android.dish.pdp.viewmodels.h.class.getSimpleName();
                    if (name3.length() > 23) {
                        name3 = name3.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name3, th3);
                return Unit.f87273a;
            case 5:
                Throwable th4 = (Throwable) obj;
                if (in.swiggy.android.dish.pdp.viewmodels.h.class.isAnonymousClass()) {
                    name4 = in.swiggy.android.dish.pdp.viewmodels.h.class.getName();
                    if (name4.length() > 23) {
                        name4 = name4.substring(name4.length() - 23, name4.length());
                    }
                } else {
                    name4 = in.swiggy.android.dish.pdp.viewmodels.h.class.getSimpleName();
                    if (name4.length() > 23) {
                        name4 = name4.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name4, th4);
                return Unit.f87273a;
            case 6:
                in.swiggy.android.commons.utils.w.l("MenuV4ReorderRevampedViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 7:
                in.swiggy.android.commons.utils.w.l("f", (Throwable) obj);
                return Unit.f87273a;
            case 8:
                in.swiggy.android.commons.utils.w.l("MenuPreSearchItemViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 9:
                return Integer.valueOf((int) (((double) ((Integer) obj).intValue()) * 1.2d));
            case 10:
                return Integer.valueOf(-((int) (((double) ((Integer) obj).intValue()) * 1.2d)));
            case 11:
                return Integer.valueOf(-((int) (((double) ((Integer) obj).intValue()) * 1.2d)));
            case 12:
                return Integer.valueOf((int) (((double) ((Integer) obj).intValue()) * 1.2d));
            case 13:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 14:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 15:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 16:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 17:
                return Integer.valueOf((int) (((double) ((Integer) obj).intValue()) * 1.2d));
            case 18:
                return Integer.valueOf(-((int) (((double) ((Integer) obj).intValue()) * 1.2d)));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Integer.valueOf(-((int) (((double) ((Integer) obj).intValue()) * 1.2d)));
            case 20:
                return Integer.valueOf((int) (((double) ((Integer) obj).intValue()) * 1.2d));
            case 21:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 22:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 23:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 24:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 25:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 26:
                return Integer.valueOf(-((Integer) obj).intValue());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj;
                lVar.getClass();
                androidx.compose.animation.v vVar = ((Number) lVar.a()).intValue() > ((Number) lVar.b()).intValue() ? new androidx.compose.animation.v(androidx.compose.animation.c0.q(new f0(28)), androidx.compose.animation.c0.t(new f0(29))) : new androidx.compose.animation.v(androidx.compose.animation.c0.q(new in.swiggy.android.dls.compose.addbutton.u(0)), androidx.compose.animation.c0.t(new in.swiggy.android.dls.compose.addbutton.u(1)));
                vVar.f2843d = androidx.compose.animation.f.c(2, true);
                return vVar;
            case 28:
                return Integer.valueOf((int) (((double) ((Integer) obj).intValue()) * 1.2d));
            default:
                return Integer.valueOf(-((int) (((double) ((Integer) obj).intValue()) * 1.2d)));
        }
    }

    public /* synthetic */ f0(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f43559a = i2;
    }
}
