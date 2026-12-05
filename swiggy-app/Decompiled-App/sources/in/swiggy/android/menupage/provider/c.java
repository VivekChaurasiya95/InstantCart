package in.swiggy.android.menupage.provider;

import android.content.SharedPreferences;
import androidx.activity.compose.h;
import androidx.compose.material.b2;
import com.facebook.internal.x;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.menupage.viewmodel.q;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.nux.loginsignup.e0;
import in.swiggy.android.nux.onboarding.viewmodel.g;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements io.reactivex.functions.b, OnCompleteListener, io.reactivex.functions.c, com.google.android.gms.tasks.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56515a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f56515a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f56515a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.dls.span.d) obj2).invoke(obj);
                break;
            case 1:
                ((r1) obj2).invoke(obj);
                break;
            case 2:
            case 4:
            case 18:
            case 20:
            default:
                ((in.swiggy.android.mxn.feature.reels.analytics.a) obj2).invoke(obj);
                break;
            case 3:
                ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.d) obj2).invoke(obj);
                break;
            case 5:
                ((h) obj2).invoke(obj);
                break;
            case 6:
                ((in.swiggy.android.menupage.service.a) obj2).invoke(obj);
                break;
            case 7:
                ((q) obj2).invoke(obj);
                break;
            case 8:
                ((in.swiggy.android.mxn.grid.basevm.a) obj2).invoke(obj);
                break;
            case 9:
                ((in.swiggy.android.mxn.feature.reels.analytics.a) obj2).invoke(obj);
                break;
            case 10:
                ((in.swiggy.android.menupage.service.a) obj2).invoke(obj);
                break;
            case 11:
                ((in.swiggy.android.mxn.feature.reels.analytics.a) obj2).invoke(obj);
                break;
            case 12:
                ((in.swiggy.android.mxn.grid.viewmodels.remotelottie.b) obj2).invoke(obj);
                break;
            case 13:
                ((in.swiggy.android.menupage.service.a) obj2).invoke(obj);
                break;
            case 14:
                ((in.swiggy.android.menupage.service.a) obj2).invoke(obj);
                break;
            case 15:
                ((in.swiggy.android.dls.span.d) obj2).invoke(obj);
                break;
            case 16:
                ((in.swiggy.android.menupage.service.a) obj2).invoke(obj);
                break;
            case 17:
                w.l("SwiggyInternalErrorHandler", (Throwable) obj);
                ((in.swiggy.android.orderdetails.viewmodel.account.a) obj2).invoke();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                e0 e0Var = (e0) obj2;
                e0Var.c1.f(false);
                String string = e0Var.f4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again_later);
                e0Var.I.S(0, string);
                e0Var.w4(e0.t4(null, string));
                break;
            case 21:
                ((in.swiggy.android.mxn.feature.reels.analytics.a) obj2).invoke(obj);
                break;
            case 22:
                ((in.swiggy.android.mxn.feature.reels.analytics.a) obj2).invoke(obj);
                break;
            case 23:
                ((g) obj2).invoke(obj);
                break;
            case 24:
                ((g) obj2).invoke(obj);
                break;
            case 25:
                ((in.swiggy.android.mxn.feature.reels.analytics.a) obj2).invoke(obj);
                break;
            case 26:
                ((in.swiggy.android.nux.services.b) obj2).invoke(obj);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.mxn.feature.reels.analytics.a) obj2).invoke(obj);
                break;
            case 28:
                ((in.swiggy.android.nux.viewmodels.loginsignup.d) obj2).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        x.F(new androidx.work.impl.utils.g((in.swiggy.android.networkutils.c) this.b, 14));
        return io.reactivex.d.h(obj);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        o oVar = (o) this.b;
        task.getClass();
        if (!task.r()) {
            w.p("HomeActUICompService", "Fetching FCM registration token failed", task.m());
            return;
        }
        String str = (String) task.n();
        w.e("HomeActUICompService", "Fetched FCM registration token, token: " + str);
        in.swiggy.android.analytics.impl.a aVar = oVar.f57683k;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventLogger");
            throw null;
        }
        aVar.y(str);
        g0.f30334g = true;
        SharedPreferences.Editor editorEdit = oVar.s().edit();
        editorEdit.putString("FCM_KEY", str);
        editorEdit.apply();
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        ((b2) this.b).invoke(obj);
    }
}
