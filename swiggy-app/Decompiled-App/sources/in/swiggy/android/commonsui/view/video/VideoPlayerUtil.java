package in.swiggy.android.commonsui.view.video;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.camera.core.b0;
import com.google.android.exoplayer2.q0;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hyper.constants.LogCategory;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/commonsui/view/video/VideoPlayerUtil;", "", "<init>", "()V", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/commonsui/exoplayer/datasource/a;", "provideDataSourceForVideo", "(Landroid/content/Context;Landroid/content/SharedPreferences;)Lin/swiggy/android/commonsui/exoplayer/datasource/a;", "", "videoUrl", "videoTag", "Lcom/google/android/exoplayer2/source/j0;", "providesMediaSource", "(Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/j0;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VideoPlayerUtil {

    @NotNull
    public static final VideoPlayerUtil INSTANCE = new VideoPlayerUtil();

    private VideoPlayerUtil() {
    }

    public static /* synthetic */ j0 providesMediaSource$default(VideoPlayerUtil videoPlayerUtil, Context context, SharedPreferences sharedPreferences, String str, String str2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        return videoPlayerUtil.providesMediaSource(context, sharedPreferences, str, str2);
    }

    @NotNull
    public final in.swiggy.android.commonsui.exoplayer.datasource.a provideDataSourceForVideo(@NotNull Context context, @NotNull SharedPreferences sharedPreferences) {
        context.getClass();
        sharedPreferences.getClass();
        in.swiggy.android.commonsui.exoplayer.datasource.a aVar = new in.swiggy.android.commonsui.exoplayer.datasource.a();
        aVar.b = new w();
        aVar.f32236d = new in.swiggy.android.commonapp.navigator.e(1);
        aVar.f32234a = VideoCache.INSTANCE.getInstance(context);
        com.google.android.exoplayer2.ext.okhttp.a aVarA = in.swiggy.android.commonsui.exoplayer.datasource.b.a();
        aVarA.f17204c = LoggingConstants.THREE_DS_ANDROID;
        aVar.f32235c = aVarA;
        return aVar;
    }

    @NotNull
    public final j0 providesMediaSource(@NotNull Context context, @NotNull SharedPreferences sharedPreferences, @NotNull String videoUrl, String videoTag) {
        context.getClass();
        sharedPreferences.getClass();
        videoUrl.getClass();
        in.swiggy.android.commonsui.exoplayer.datasource.a aVarProvideDataSourceForVideo = provideDataSourceForVideo(context, sharedPreferences);
        b0 b0Var = new b0(new com.google.android.exoplayer2.extractor.h(), 25);
        w wVar = new w();
        q0 q0Var = new q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListM = ImmutableList.m();
        String str = videoTag == null ? videoUrl : videoTag;
        Uri uri = Uri.parse(videoUrl);
        v0 v0Var = uri != null ? new v0(uri, null, null, list, null, immutableListM, videoTag) : null;
        x0 x0Var = new x0(str, new s0(q0Var), v0Var, new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), z0.H);
        v0Var.getClass();
        v0 v0Var2 = x0Var.b;
        v0Var2.getClass();
        v0Var2.getClass();
        return new com.google.android.exoplayer2.source.z0(x0Var, aVarProvideDataSourceForVideo, b0Var, com.google.android.exoplayer2.drm.g.f17176a, wVar, 1048576);
    }
}
