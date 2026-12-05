package in.swiggy.android.widget.animated.carousel.compose;

import androidx.compose.runtime.h1;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.x0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f68934a;
    public final /* synthetic */ com.google.android.exoplayer2.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f68935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f68936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f68937e;

    public n(h1 h1Var, com.google.android.exoplayer2.r rVar, h1 h1Var2, h1 h1Var3, h1 h1Var4) {
        this.f68934a = h1Var;
        this.b = rVar;
        this.f68935c = h1Var2;
        this.f68936d = h1Var3;
        this.f68937e = h1Var4;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        if (i2 == 3) {
            this.f68934a.setValue(Boolean.TRUE);
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        playbackException.getClass();
        this.f68934a.setValue(Boolean.FALSE);
        Function1 function1 = (Function1) this.f68935c.getValue();
        int i2 = playbackException.f16843a;
        String strA = playbackException.a();
        String message = playbackException.getMessage();
        if (message == null) {
            message = "";
        }
        h1 h1Var = this.f68936d;
        function1.invoke(new in.swiggy.android.widget.animated.carousel.compose.kit.h(i2, strA, message, (String) h1Var.getValue()));
        if (!((Boolean) this.f68937e.getValue()).booleanValue() || StringsKt.T((String) h1Var.getValue())) {
            return;
        }
        x0 x0VarB = x0.b((String) h1Var.getValue());
        com.google.android.exoplayer2.r rVar = this.b;
        rVar.G(x0VarB);
        rVar.b();
        rVar.v(true);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        this.f68934a.setValue(Boolean.TRUE);
    }
}
