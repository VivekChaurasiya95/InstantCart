package in.swiggy.android.dagger;

import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.compose.screen.host.MenuRoute;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class v8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f40444a;
    public final /* synthetic */ AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j9 f40445c;

    public v8(MenuRoute menuRoute, AppCompatActivity appCompatActivity, j9 j9Var) {
        this.b = appCompatActivity;
        this.f40445c = j9Var;
        String str = menuRoute.v;
        this.f40444a = str == null || StringsKt.T(str);
    }
}
