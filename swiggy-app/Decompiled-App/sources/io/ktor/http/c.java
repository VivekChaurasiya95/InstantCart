package io.ktor.http;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f86126a;

    static {
        EmptyList emptyList = EmptyList.f87280a;
        new e("multipart", ComposeSessionReplayConstants.Masking.MASK_CHARACTER, emptyList);
        new e("multipart", "mixed", emptyList);
        new e("multipart", "alternative", emptyList);
        new e("multipart", "related", emptyList);
        f86126a = new e("multipart", "form-data", emptyList);
        new e("multipart", "signed", emptyList);
        new e("multipart", "encrypted", emptyList);
        new e("multipart", "byteranges", emptyList);
    }
}
