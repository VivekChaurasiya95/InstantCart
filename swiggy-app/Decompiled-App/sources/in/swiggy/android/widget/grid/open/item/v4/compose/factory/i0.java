package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import android.net.Uri;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import in.swiggy.dls.im.componentkit.items.d1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f72535a;

    public i0(j0 j0Var) {
        this.f72535a = j0Var;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        j0 j0Var = this.f72535a;
        in.swiggy.dls.im.componentkit.items.e0 e0Var = j0Var.f72536a;
        if (j0.a(j0Var)) {
            if (i2 != 4) {
                if (i2 != 3 || j0Var.f72546l) {
                    return;
                }
                d1 d1Var = e0Var.f83820f;
                if (d1Var != null) {
                    d1Var.k();
                }
                j0Var.f72546l = true;
                return;
            }
            if (!j0Var.f72547m) {
                d1 d1Var2 = e0Var.f83820f;
                if (d1Var2 != null) {
                    d1Var2.o();
                }
                j0Var.f72547m = true;
            }
            com.google.android.exoplayer2.r rVar = j0Var.f72542h;
            if (rVar != null) {
                rVar.seekTo(0L);
                if (!j0Var.n.equals(f0.f72519a) || j0Var.q) {
                    return;
                }
                rVar.d0();
            }
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        x0 x0VarI;
        v0 v0Var;
        Uri uri;
        playbackException.getClass();
        j0 j0Var = this.f72535a;
        if (j0.a(j0Var)) {
            in.swiggy.android.commonsui.exoplayer.f fVar = j0Var.f72544j;
            if (fVar == null || !fVar.d(playbackException)) {
                Function2 function2 = j0Var.f72536a.f83821g;
                com.google.android.exoplayer2.r rVar = j0Var.f72542h;
                String string = (rVar == null || (x0VarI = rVar.i()) == null || (v0Var = x0VarI.b) == null || (uri = v0Var.f19772a) == null) ? null : uri.toString();
                if (string == null) {
                    string = "";
                }
                function2.invoke(playbackException, string);
            }
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        j0 j0Var = this.f72535a;
        if (j0.a(j0Var)) {
            in.swiggy.android.commonsui.exoplayer.f fVar = j0Var.f72544j;
            if (fVar != null) {
                fVar.c();
            }
            j0Var.b.invoke(Boolean.FALSE);
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onVideoSizeChanged(com.google.android.exoplayer2.video.u uVar) {
        int i2;
        int i3;
        uVar.getClass();
        j0 j0Var = this.f72535a;
        if (!j0.a(j0Var) || (i2 = uVar.f19906a) == 0 || (i3 = uVar.b) == 0) {
            return;
        }
        j0Var.f72537c.invoke(new in.swiggy.android.widget.grid.open.item.v4.compose.kit.c0(uVar.f19908d, i2, i3, uVar.f19907c));
    }
}
