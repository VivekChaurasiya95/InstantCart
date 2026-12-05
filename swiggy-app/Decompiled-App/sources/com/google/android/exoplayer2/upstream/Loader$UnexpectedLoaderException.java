package com.google.android.exoplayer2.upstream;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class Loader$UnexpectedLoaderException extends IOException {
    public Loader$UnexpectedLoaderException(Throwable th) {
        String simpleName = th.getClass().getSimpleName();
        String message = th.getMessage();
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(simpleName.length() + 13, message));
        sb.append("Unexpected ");
        sb.append(simpleName);
        sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
        sb.append(message);
        super(sb.toString(), th);
    }
}
