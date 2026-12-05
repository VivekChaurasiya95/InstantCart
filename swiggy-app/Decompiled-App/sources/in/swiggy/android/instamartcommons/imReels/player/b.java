package in.swiggy.android.instamartcommons.imReels.player;

import android.net.Uri;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.commonsui.exoplayer.f;
import in.swiggy.android.instamartcommons.imReels.fragment.e;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f55191a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f55192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f55193d;

    public b(d dVar, int i2, e0 e0Var, f fVar) {
        this.f55191a = dVar;
        this.b = i2;
        this.f55192c = e0Var;
        this.f55193d = fVar;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onIsPlayingChanged(boolean z) {
        in.swiggy.android.instamartcommons.imReels.adapter.c cVar;
        in.swiggy.android.instamartcommons.imReels.fragment.d dVar;
        if (z) {
            d dVar2 = this.f55191a;
            int i2 = dVar2.v[this.b];
            if (i2 >= 0 && (cVar = dVar2.f55199e) != null && i2 == cVar.f55128h && (dVar = dVar2.f55202h) != null) {
                dVar.invoke(Integer.valueOf(i2));
            }
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onMediaItemTransition(x0 x0Var, int i2) throws JSONException {
        in.swiggy.android.instamartcommons.imReels.adapter.c cVar;
        e eVar;
        if (i2 == 0) {
            d dVar = this.f55191a;
            int i3 = dVar.v[this.b];
            if (i3 >= 0 && (cVar = dVar.f55199e) != null && i3 == cVar.f55128h && (eVar = dVar.f55203i) != null) {
                eVar.invoke(Integer.valueOf(i3), Long.valueOf(this.f55192c.getDuration()));
            }
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) throws JSONException {
        d dVar = this.f55191a;
        int[] iArr = dVar.v;
        int i3 = this.b;
        int i4 = iArr[i3];
        if (i4 < 0) {
            return;
        }
        if (i2 == 2) {
            in.swiggy.android.instamartcommons.imReels.adapter.c cVar = dVar.f55199e;
            if (cVar == null || i4 != cVar.f55128h) {
                return;
            }
            cVar.z(true);
            return;
        }
        in.swiggy.android.instamartcommons.imReels.adapter.c cVar2 = dVar.f55199e;
        if (i2 != 3) {
            if (cVar2 == null || i4 != cVar2.f55128h) {
                return;
            }
            cVar2.z(false);
            return;
        }
        if (cVar2 != null && i4 == cVar2.f55128h) {
            cVar2.z(false);
        }
        e eVar = dVar.f55201g;
        if (eVar != null) {
            eVar.invoke(Integer.valueOf(i4), Boolean.TRUE);
        }
        e0 e0Var = this.f55192c;
        dVar.e(e0Var, i3);
        dVar.g(e0Var, i3);
        dVar.f(e0Var, i3);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) throws JSONException {
        v0 v0Var;
        Uri uri;
        in.swiggy.android.instamartcommons.imReels.model.a aVarY;
        playbackException.getClass();
        if (this.f55193d.d(playbackException)) {
            return;
        }
        d dVar = this.f55191a;
        int i2 = dVar.v[this.b];
        if (i2 < 0) {
            return;
        }
        in.swiggy.android.instamartcommons.imReels.adapter.c cVar = dVar.f55199e;
        String string = null;
        String str = (cVar == null || (aVarY = cVar.y(i2)) == null) ? null : aVarY.b;
        if (str == null) {
            str = "";
        }
        x0 x0VarI = this.f55192c.i();
        if (x0VarI != null && (v0Var = x0VarI.b) != null && (uri = v0Var.f19772a) != null) {
            string = uri.toString();
        }
        String str2 = string != null ? string : "";
        in.swiggy.android.instamartcommons.imReels.fragment.a aVar = dVar.n;
        if (aVar != null) {
            aVar.invoke(Integer.valueOf(i2), str, str2, playbackException);
        }
        in.swiggy.android.instamartcommons.imReels.adapter.c cVar2 = dVar.f55199e;
        if (cVar2 == null || i2 != cVar2.f55128h) {
            return;
        }
        cVar2.z(false);
        e eVar = dVar.f55201g;
        if (eVar != null) {
            eVar.invoke(Integer.valueOf(i2), Boolean.FALSE);
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        this.f55193d.c();
    }
}
