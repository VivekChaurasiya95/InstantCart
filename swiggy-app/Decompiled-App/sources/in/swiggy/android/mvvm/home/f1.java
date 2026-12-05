package in.swiggy.android.mvvm.home;

import android.content.SharedPreferences;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f57570f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f57571a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f57572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f57573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d1 f57574e;

    public f1(kotlinx.coroutines.d0 d0Var, in.swiggy.android.repositories.interfaces.a aVar, SharedPreferences sharedPreferences, dagger.a aVar2, d1 d1Var) {
        d0Var.getClass();
        aVar2.getClass();
        d1Var.getClass();
        this.f57571a = d0Var;
        this.b = aVar;
        this.f57572c = sharedPreferences;
        this.f57573d = aVar2;
        this.f57574e = d1Var;
    }

    public final void a() {
        in.swiggy.android.feature.chatbubble.a.e();
        androidx.compose.ui.unit.a.s(this.f57572c, "multi_chat_data");
    }

    public final void b() {
        in.swiggy.android.chat.polling.a aVar = (in.swiggy.android.chat.polling.a) this.f57573d.get();
        aVar.getClass();
        u1 u1Var = aVar.f31084e;
        if (u1Var != null) {
            u1Var.y(new CancellationException("cancelledJob: ChatVM"));
        }
    }
}
