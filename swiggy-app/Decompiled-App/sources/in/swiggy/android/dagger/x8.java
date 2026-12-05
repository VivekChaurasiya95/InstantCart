package in.swiggy.android.dagger;

import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.compose.screen.host.MenuRoute;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class x8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f40579a;
    public final /* synthetic */ AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.compass.core.b f40580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j9 f40581d;

    public x8(MenuRoute menuRoute, AppCompatActivity appCompatActivity, in.swiggy.koordinates.compass.core.b bVar, j9 j9Var) {
        this.b = appCompatActivity;
        this.f40580c = bVar;
        this.f40581d = j9Var;
        String str = menuRoute.v;
        this.f40579a = str == null || StringsKt.T(str);
    }
}
