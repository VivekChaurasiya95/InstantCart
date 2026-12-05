package androidx.compose.ui.platform;

import android.content.ClipData;
import android.os.Build;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f8056a;

    public i(j jVar) {
        this.f8056a = jVar;
    }

    public final Unit a(a1 a1Var) {
        j jVar = this.f8056a;
        if (a1Var != null) {
            jVar.a().setPrimaryClip(a1Var.a());
        } else if (Build.VERSION.SDK_INT >= 28) {
            t0.a(jVar.a());
        } else {
            jVar.a().setPrimaryClip(ClipData.newPlainText("", ""));
        }
        return Unit.f87273a;
    }
}
