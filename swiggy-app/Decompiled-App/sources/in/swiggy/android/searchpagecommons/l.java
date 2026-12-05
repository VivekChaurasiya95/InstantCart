package in.swiggy.android.searchpagecommons;

import android.content.Context;
import android.content.IntentSender;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.x;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylocation.location.InvalidLocation;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l implements io.reactivex.functions.b, com.google.android.gms.tasks.f, com.google.android.gms.tasks.e, x, io.reactivex.functions.c, io.reactivex.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63853a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i2) {
        this.f63853a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) throws Exception {
        int i2 = this.f63853a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((k) obj2).invoke(obj);
                break;
            case 1:
                ((in.swiggy.android.referral.c) obj2).invoke(obj);
                break;
            case 2:
                ((in.swiggy.android.header_widget.c) obj2).invoke(obj);
                break;
            case 3:
                ((in.swiggy.android.header_widget.c) obj2).invoke(obj);
                break;
            case 4:
            case 5:
            case 10:
            case 11:
            case 12:
            case 13:
            default:
                ((in.swiggy.android.nux.login.b) obj2).invoke(obj);
                break;
            case 6:
                ((androidx.activity.compose.c) obj2).invoke(obj);
                break;
            case 7:
                ((in.swiggy.android.nux.login.b) obj2).invoke(obj);
                break;
            case 8:
                ((in.swiggy.android.swiggylynx.plugin.cart.h) obj2).invoke(obj);
                break;
            case 9:
                ((in.swiggy.android.dls.compose.filterchip.dropdown.a) obj2).invoke(obj);
                break;
            case 14:
                ((in.swiggy.android.swiggylynx.ui.fragment.viewmodel.b) obj2).invoke(obj);
                break;
            case 15:
                ((in.swiggy.android.swiggylynx.ui.fragment.viewmodel.b) obj2).invoke(obj);
                break;
            case 16:
                ((in.swiggy.android.swiggylynx.ui.fragment.viewmodel.b) obj2).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f63853a;
        Object obj2 = this.b;
        switch (i2) {
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                obj.getClass();
                return (Boolean) ((in.swiggy.android.tejas.feature.dishfirst.b) obj2).invoke(obj);
            case 20:
            case 21:
            case 23:
            default:
                obj.getClass();
                return (Boolean) ((in.swiggy.android.tejas.feature.dishfirst.b) obj2).invoke(obj);
            case 22:
                obj.getClass();
                return (Boolean) ((in.swiggy.android.tejas.feature.dishfirst.b) obj2).invoke(obj);
            case 24:
                obj.getClass();
                return (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.feature.dishfirst.b) obj2).invoke(obj);
            case 25:
                obj.getClass();
                return (in.swiggy.android.tejas.feature.locationbased.h) ((in.swiggy.android.tejas.feature.dishfirst.b) obj2).invoke(obj);
            case 26:
                obj.getClass();
                return (Map) ((in.swiggy.android.swiggylynx.webchromeclient.a) obj2).invoke(obj);
        }
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        int iA;
        Resources resources;
        in.swiggy.android.swiggylynx.utils.j jVar = (in.swiggy.android.swiggylynx.utils.j) this.b;
        view.getClass();
        h2 h2Var = k2Var.f9964a;
        Context context = view.getContext();
        if (context != null && (resources = context.getResources()) != null) {
            resources.getDisplayMetrics();
        }
        androidx.core.graphics.c cVarG = h2Var.g(8);
        androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 519);
        if (Build.VERSION.SDK_INT <= 29) {
            Context context2 = view.getContext();
            context2.getClass();
            iA = u.A(context2);
        } else {
            iA = cVarD.f9753d;
        }
        int i2 = cVarG.f9753d - iA;
        if (i2 == jVar.f66062c) {
            return k2Var;
        }
        View view2 = jVar.b;
        if (view2 == null) {
            Intrinsics.l("mChildOfContent");
            throw null;
        }
        int height = view2.getRootView().getHeight();
        in.swiggy.android.swiggylynx.utils.i iVar = jVar.f66066g;
        if (i2 > 0) {
            if (iVar == null) {
                Intrinsics.l("source");
                throw null;
            }
            if (iVar instanceof in.swiggy.android.swiggylynx.utils.h) {
                height += 200;
            }
            FrameLayout.LayoutParams layoutParams = jVar.f66063d;
            if (layoutParams != null) {
                layoutParams.height = height - i2;
            }
        } else {
            if (iVar == null) {
                Intrinsics.l("source");
                throw null;
            }
            if (iVar instanceof in.swiggy.android.swiggylynx.utils.g) {
                height -= 200;
            }
            FrameLayout.LayoutParams layoutParams2 = jVar.f66063d;
            if (layoutParams2 != null) {
                layoutParams2.height = height;
            }
        }
        View view3 = jVar.b;
        if (view3 == null) {
            Intrinsics.l("mChildOfContent");
            throw null;
        }
        view3.requestLayout();
        jVar.f66062c = i2;
        return k2Var;
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        AppCompatActivity appCompatActivity;
        int i2 = this.f63853a;
        Object obj = this.b;
        switch (i2) {
            case 5:
                w.e("LOCRES", "addOnFailureListener " + exc);
                ((kotlinx.coroutines.channels.m) ((kotlinx.coroutines.channels.n) obj)).k0(new InvalidLocation(null, exc, 1));
                break;
            default:
                in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i iVar = (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i) obj;
                if ((exc instanceof ResolvableApiException) && (appCompatActivity = iVar.f65759f) != null) {
                    try {
                        ((ResolvableApiException) exc).f20577a.x1(appCompatActivity);
                    } catch (IntentSender.SendIntentException e2) {
                        w.l("SwiggyLynxCorePlugin", e2);
                    }
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        int i2 = this.f63853a;
        Object obj2 = this.b;
        switch (i2) {
            case 4:
                ((in.swiggy.android.swiggylocation.location.g) obj2).invoke(obj);
                break;
            case 11:
                ((androidx.compose.animation.core.a) obj2).invoke(obj);
                break;
            default:
                ((in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.e) obj2).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.d
    public boolean test(Object obj) {
        int i2 = this.f63853a;
        in.swiggy.android.tejas.feature.dishfirst.b bVar = (in.swiggy.android.tejas.feature.dishfirst.b) this.b;
        switch (i2) {
            case 20:
                obj.getClass();
                break;
            case 21:
                obj.getClass();
                break;
            case 23:
                obj.getClass();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                obj.getClass();
                break;
            default:
                obj.getClass();
                break;
        }
        return ((Boolean) bVar.invoke(obj)).booleanValue();
    }
}
