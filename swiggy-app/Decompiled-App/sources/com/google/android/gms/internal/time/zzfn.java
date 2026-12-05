package com.google.android.gms.internal.time;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes4.dex */
final class zzfn {
    private static final zzfp zza = zzb(zzfp.zzd);

    private static zzfp zzb(String[] strArr) {
        zzfv zzfvVar;
        try {
            zzfvVar = zzfw.zza;
        } catch (NoClassDefFoundError unused) {
            zzfvVar = null;
        }
        if (zzfvVar != null) {
            return zzfvVar;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            try {
                return (zzfp) Class.forName(str).getConstructor(null).newInstance(null);
            } catch (Throwable th) {
                th = th;
                sb.append('\n');
                sb.append(str);
                sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                if (th instanceof InvocationTargetException) {
                    th = th.getCause();
                }
                sb.append(th);
            }
        }
        throw new IllegalStateException(sb.insert(0, "No logging platforms found:").toString());
    }
}
