package in.swiggy.android.swiggylynx.plugin.quizplugin;

import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final io.reactivex.processors.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatActivity f65679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f65680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f65681e;

    public d(io.reactivex.processors.a aVar, AppCompatActivity appCompatActivity, in.swiggy.android.navigation.a aVar2, Function0 function0) {
        aVar.getClass();
        this.b = aVar;
        this.f65679c = appCompatActivity;
        this.f65680d = aVar2;
        this.f65681e = function0;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b);
    }
}
