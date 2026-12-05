package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.submitfeedback;

import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final Function1 b;

    public d(AppCompatActivity appCompatActivity, in.swiggy.android.deeplink.c cVar, Function1 function1) {
        cVar.getClass();
        this.b = function1;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b);
    }
}
