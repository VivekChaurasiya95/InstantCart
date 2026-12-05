package in.swiggy.android.widget.instamart.item.component.reels;

import android.content.Context;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.widget.grid.dish.first.compose.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f74027a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commonsui.exoplayer.f f74028c;

    public a(r rVar) {
        rVar.getClass();
        this.f74027a = rVar;
        this.b = "";
    }

    public final void a(ImReelsPlayerView imReelsPlayerView, String str, String str2, int i2, int i3) {
        v0 v0Var;
        in.swiggy.android.commonsui.exoplayer.f fVar = this.f74028c;
        r rVar = this.f74027a;
        if (fVar == null) {
            this.f74028c = new in.swiggy.android.commonsui.exoplayer.f(rVar, new e0(14, this, imReelsPlayerView.getContext().getApplicationContext()));
        }
        x0 x0VarI = rVar.i();
        Object obj = (x0VarI == null || (v0Var = x0VarI.b) == null) ? null : v0Var.f19776f;
        String str3 = obj instanceof String ? (String) obj : null;
        if (str3 == null) {
            str3 = "";
        }
        boolean z = (str3.equals(str2) && Intrinsics.e(this.b, str)) ? false : true;
        if (imReelsPlayerView.getPlayer() != rVar) {
            imReelsPlayerView.setPlayer(null);
            imReelsPlayerView.setPlayer(rVar);
        }
        if (z) {
            this.b = str;
            if (i2 > 0 && i3 > 0) {
                rVar.Y(rVar.C().a().d(i2, i3).a());
            }
            Context context = imReelsPlayerView.getContext();
            context.getClass();
            rVar.k(d.f74031a.a(context, str, str2));
            rVar.b();
        }
    }
}
