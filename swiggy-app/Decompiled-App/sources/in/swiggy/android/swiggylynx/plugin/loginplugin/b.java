package in.swiggy.android.swiggylynx.plugin.loginplugin;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.searchpagecommons.l;
import in.swiggy.android.swiggylynx.plugin.cart.h;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.login.LoginRequestPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d {

    @NotNull
    public static final a Companion = a.f65409a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            f fVar = cVar.f26938c;
            fVar.getClass();
            LoginRequestPayload loginRequestPayload = (LoginRequestPayload) fVar;
            String str = cVar.b;
            d dVar2 = (d) this;
            str.getClass();
            int i2 = LoginActivity.I;
            AppCompatActivity appCompatActivity = dVar2.b;
            Intent intent = new Intent(appCompatActivity, (Class<?>) LoginActivity.class);
            intent.putExtra("LoginControllerViewModellaunchScenario", "LoginControllerViewModelAlmost there");
            intent.putExtra("comingFrom", "");
            appCompatActivity.startActivity(intent);
            in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) dVar2.f65411d;
            io.reactivex.disposables.b bVarK = fVar2.O.i(io.reactivex.android.schedulers.b.a()).k(new l(new androidx.activity.compose.c(dVar2, swiggyLynxWebView, str, loginRequestPayload, cVar2, 10), 6));
            io.reactivex.disposables.a aVar = dVar2.f65410c;
            aVar.b(bVarK);
            io.reactivex.disposables.b bVarL = fVar2.Q.i(io.reactivex.android.schedulers.b.a()).l(new l(new in.swiggy.android.nux.login.b(dVar2, 26), 7), new l(new h(3), 8));
            dVar2.f65413f = (LambdaSubscriber) bVarL;
            aVar.b(bVarL);
        }
    }
}
