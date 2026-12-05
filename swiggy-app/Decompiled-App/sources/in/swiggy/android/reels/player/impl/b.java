package in.swiggy.android.reels.player.impl;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.exoplayer.f;
import in.swiggy.android.feature.collection.i;
import in.swiggy.android.mvvm.viewmodels.address.e;
import java.io.EOFException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f62479a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f62480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f62481d;

    public b(r rVar, int i2, d dVar, f fVar) {
        this.f62479a = rVar;
        this.b = i2;
        this.f62480c = dVar;
        this.f62481d = fVar;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        r rVar = this.f62479a;
        int iE0 = (rVar.e0() * 3) + this.b;
        if (i2 == 3) {
            d dVar = this.f62480c;
            dVar.v.put(Integer.valueOf(iE0), Long.valueOf(rVar.getDuration()));
            e eVar = dVar.f62494l;
            if (eVar != null) {
                eVar.invoke(Integer.valueOf(iE0), Boolean.TRUE);
            }
            x0 x0VarI = rVar.i();
            String str = x0VarI != null ? x0VarI.f19913a : null;
            if (str != null) {
                dVar.q.remove(str);
            }
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        String str;
        Throwable cause;
        String message;
        v0 v0Var;
        Uri uri;
        r rVar = this.f62479a;
        d dVar = this.f62480c;
        Handler handler = dVar.n;
        LinkedHashMap linkedHashMap = dVar.t;
        List list = dVar.s;
        LinkedHashMap linkedHashMap2 = dVar.q;
        playbackException.getClass();
        try {
            int iE0 = (rVar.e0() * 3) + this.b;
            x0 x0VarI = rVar.i();
            String str2 = "";
            if (x0VarI == null || (str = x0VarI.f19913a) == null) {
                str = "";
            }
            x0 x0VarI2 = rVar.i();
            String string = (x0VarI2 == null || (v0Var = x0VarI2.b) == null || (uri = v0Var.f19772a) == null) ? null : uri.toString();
            if (string != null) {
                str2 = string;
            }
            dVar.i("playback_error", str, str2);
            if (this.f62481d.d(playbackException)) {
                return;
            }
            if ((playbackException.getCause() instanceof EOFException) || (((cause = playbackException.getCause()) != null && (message = cause.getMessage()) != null && StringsKt.K(message, "5", false)) || (playbackException.getCause() instanceof SocketTimeoutException) || (playbackException.getCause() instanceof IOException))) {
                Integer num = (Integer) linkedHashMap2.get(str);
                int iIntValue = num != null ? num.intValue() : 0;
                if (iIntValue < dVar.r) {
                    int i2 = iIntValue + 1;
                    linkedHashMap2.put(str, Integer.valueOf(i2));
                    Long l2 = (Long) CollectionsKt.W(iIntValue, list);
                    long jLongValue = l2 != null ? l2.longValue() : ((Number) CollectionsKt.c0(list)).longValue();
                    w.d("Retrying video load for mediaId: " + str + ", attempt: " + i2 + ", delay: " + jLongValue + "ms");
                    Runnable runnable = (Runnable) linkedHashMap.get(str);
                    if (runnable != null) {
                        handler.removeCallbacks(runnable);
                    }
                    i iVar = new i(dVar, rVar, iE0, str);
                    linkedHashMap.put(str, iVar);
                    handler.postDelayed(iVar, jLongValue);
                    return;
                }
                w.g("Max retry attempts reached for mediaId: ".concat(str));
            }
            dVar.f62487e.a(str, playbackException, str2);
            dVar.g(iE0, str);
        } catch (Exception e2) {
            w.g(e2.getMessage());
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        this.f62481d.c();
    }
}
