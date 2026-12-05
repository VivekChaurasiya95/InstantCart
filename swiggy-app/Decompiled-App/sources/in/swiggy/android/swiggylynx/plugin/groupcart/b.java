package in.swiggy.android.swiggylynx.plugin.groupcart;

import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.dependencyconfig.g;
import java.util.List;
import kotlin.collections.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements d {

    @NotNull
    public static final a Companion = new a();
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatActivity f65366c;

    public b(g gVar, AppCompatActivity appCompatActivity) {
        this.b = gVar;
        this.f65366c = appCompatActivity;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        d.Companion.getClass();
        return a0.e(c.b, c.f65368c, c.f65369d);
    }
}
