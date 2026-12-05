package io.ktor.http;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsui.constants.UIConstant;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f86125a;

    static {
        EmptyList emptyList = EmptyList.f87280a;
        new e("application", ComposeSessionReplayConstants.Masking.MASK_CHARACTER, emptyList);
        new e("application", "atom+xml", emptyList);
        new e("application", "cbor", emptyList);
        new e("application", "json", emptyList);
        new e("application", "hal+json", emptyList);
        new e("application", UIConstant.JAVASCRIPT, emptyList);
        f86125a = new e("application", "octet-stream", emptyList);
        new e("application", "rss+xml", emptyList);
        new e("application", "soap+xml", emptyList);
        new e("application", "xml", emptyList);
        new e("application", "xml-dtd", emptyList);
        new e("application", "yaml", emptyList);
        new e("application", "zip", emptyList);
        new e("application", "gzip", emptyList);
        new e("application", "x-www-form-urlencoded", emptyList);
        new e("application", "pdf", emptyList);
        new e("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet", emptyList);
        new e("application", "vnd.openxmlformats-officedocument.wordprocessingml.document", emptyList);
        new e("application", "vnd.openxmlformats-officedocument.presentationml.presentation", emptyList);
        new e("application", "protobuf", emptyList);
        new e("application", "wasm", emptyList);
        new e("application", "problem+json", emptyList);
        new e("application", "problem+xml", emptyList);
    }
}
