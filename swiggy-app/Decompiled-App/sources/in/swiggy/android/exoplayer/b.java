package in.swiggy.android.exoplayer;

import android.media.MediaCodec;
import com.google.android.exoplayer2.PlaybackException;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f47605a;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.f47605a = aVar;
    }

    public final void a(String str, PlaybackException playbackException, String str2) {
        MediaCodec.CodecException codecException;
        a aVar;
        str.getClass();
        playbackException.getClass();
        int i2 = playbackException.f16843a;
        str2.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Throwable cause = playbackException;
        while (true) {
            if (cause == null || !linkedHashSet.add(cause)) {
                codecException = null;
                break;
            } else {
                if (cause instanceof MediaCodec.CodecException) {
                    codecException = (MediaCodec.CodecException) cause;
                    break;
                }
                cause = cause.getCause();
            }
        }
        if (codecException == null) {
            String strA = playbackException.a();
            String message = playbackException.getMessage();
            aVar = new a(i2, strA, message != null ? message : "");
        } else {
            int errorCode = codecException.getErrorCode();
            String strA2 = playbackException.a();
            StringBuilder sb = new StringBuilder();
            sb.append("codec_diagnostic_info=" + codecException.getDiagnosticInfo());
            sb.append(" codec_is_transient=" + codecException.isTransient());
            sb.append(" codec_is_recoverable=" + codecException.isRecoverable());
            sb.append(" exoplayer_error_code=" + i2);
            sb.append(" exoplayer_error_code_name=".concat(playbackException.a()));
            String message2 = playbackException.getMessage();
            sb.append(" exoplayer_error_message=".concat(message2 != null ? message2 : ""));
            aVar = new a(errorCode, strA2, sb.toString());
        }
        Object obj = this.f47605a.get();
        obj.getClass();
        int i3 = aVar.f47603a;
        String str3 = aVar.b;
        String str4 = aVar.f47604c;
        in.swiggy.android.commonsFeature.utils.b.b(i3, str3, str4, str, (in.swiggy.android.analytics.newrelic.b) obj, str2);
        in.swiggy.android.commonsFeature.utils.b.a(aVar.f47603a, str3, str4, str, str2);
    }
}
