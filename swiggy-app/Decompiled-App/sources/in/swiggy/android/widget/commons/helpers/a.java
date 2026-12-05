package in.swiggy.android.widget.commons.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import in.swiggy.android.commonsui.exoplayer.f;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.feature.landing.service.b;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f69579a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f69580c;

    public a(r rVar) {
        rVar.getClass();
        this.f69579a = rVar;
        this.b = "";
    }

    public final void a(boolean z) {
        this.f69579a.v(z);
    }

    public final void b(Context context, SharedPreferences sharedPreferences) {
        f fVar = this.f69580c;
        if (fVar != null) {
            fVar.a();
        }
        this.f69580c = new f(this.f69579a, new b(9, this, context, sharedPreferences));
    }

    public final void c(StyledPlayerView styledPlayerView, SharedPreferences sharedPreferences, String str, String str2) {
        sharedPreferences.getClass();
        r rVar = this.f69579a;
        styledPlayerView.setPlayer(rVar);
        this.b = str;
        Context applicationContext = styledPlayerView.getContext().getApplicationContext();
        applicationContext.getClass();
        b(applicationContext, sharedPreferences);
        VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
        Context context = styledPlayerView.getContext();
        context.getClass();
        rVar.k(new o(videoPlayerUtil.providesMediaSource(context, sharedPreferences, str, str2)));
        rVar.b();
    }
}
