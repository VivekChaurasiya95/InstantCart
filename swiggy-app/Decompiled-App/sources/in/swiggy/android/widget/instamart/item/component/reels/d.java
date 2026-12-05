package in.swiggy.android.widget.instamart.item.component.reels;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.q0;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.source.y0;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.upstream.cache.p;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.commonsui.view.video.VideoCache;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f74031a = new d();
    public static volatile in.swiggy.android.commonsui.exoplayer.datasource.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile y0 f74032c;

    public final z0 a(Context context, String str, String str2) {
        p videoCache;
        context.getClass();
        str.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.exoplayer.datasource.a aVar = b;
        if (aVar == null) {
            synchronized (this) {
                try {
                    aVar = b;
                    if (aVar == null) {
                        VideoCache videoCache2 = VideoCache.INSTANCE;
                        synchronized (videoCache2) {
                            videoCache = videoCache2.getInstance(applicationContext);
                        }
                        aVar = new in.swiggy.android.commonsui.exoplayer.datasource.a();
                        aVar.b = new w();
                        aVar.f32236d = new in.swiggy.android.commonapp.navigator.e(1);
                        aVar.f32234a = videoCache;
                        com.google.android.exoplayer2.ext.okhttp.a aVarA = in.swiggy.android.commonsui.exoplayer.datasource.b.a();
                        aVarA.f17204c = LoggingConstants.THREE_DS_ANDROID;
                        aVar.f32235c = aVarA;
                        b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        y0 y0Var = f74032c;
        if (y0Var == null) {
            synchronized (this) {
                y0Var = f74032c;
                if (y0Var == null) {
                    y0Var = new y0(aVar, new h());
                    f74032c = y0Var;
                }
            }
        }
        q0 q0Var = new q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListM = ImmutableList.m();
        String str3 = str2 == null ? str : str2;
        Uri uri = Uri.parse(str);
        return y0Var.a(new x0(str3, new s0(q0Var), uri != null ? new v0(uri, null, null, list, null, immutableListM, str2) : null, new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), com.google.android.exoplayer2.z0.H));
    }
}
