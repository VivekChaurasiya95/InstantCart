package in.swiggy.android.commonsui.view.video;

import android.content.Context;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.m;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.upstream.n;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoPlayerFactory;", "", "<init>", "()V", "Landroid/content/Context;", LogCategory.CONTEXT, "Lcom/google/android/exoplayer2/r;", "build", "(Landroid/content/Context;)Lcom/google/android/exoplayer2/r;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExoPlayerCustomVideoPlayerFactory {

    @NotNull
    public static final ExoPlayerCustomVideoPlayerFactory INSTANCE = new ExoPlayerCustomVideoPlayerFactory();

    private ExoPlayerCustomVideoPlayerFactory() {
    }

    @NotNull
    public final r build(@NotNull Context context) {
        context.getClass();
        in.swiggy.android.commonsui.ui.fragment.e eVar = new in.swiggy.android.commonsui.ui.fragment.e(28);
        n nVar = new n();
        j.a(500, 0, "bufferForPlaybackMs", "0");
        j.a(700, 0, "bufferForPlaybackAfterRebufferMs", "0");
        j.a(1000, 500, "minBufferMs", "bufferForPlaybackMs");
        j.a(1000, 700, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        j.a(5000, 1000, "maxBufferMs", "minBufferMs");
        j jVar = new j(nVar, 1000, 5000, 500, 700);
        q qVar = new q(context);
        k kVar = new k(context);
        com.google.android.exoplayer2.util.c.i(!qVar.s);
        qVar.f18103c = new m(kVar, 2);
        com.google.android.exoplayer2.util.c.i(!qVar.s);
        qVar.f18106f = new m(jVar, 0);
        com.google.android.exoplayer2.trackselection.n nVar2 = new com.google.android.exoplayer2.trackselection.n(com.google.android.exoplayer2.trackselection.g.O, eVar);
        com.google.android.exoplayer2.util.c.i(!qVar.s);
        qVar.f18105e = new m(nVar2, 1);
        return qVar.a();
    }
}
