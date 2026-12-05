package io.ktor.http;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsui.constants.UIConstant;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f86189a;

    static {
        EmptyList emptyList = EmptyList.f87280a;
        new e(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, ComposeSessionReplayConstants.Masking.MASK_CHARACTER, emptyList);
        f86189a = new e(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "plain", emptyList);
        new e(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "css", emptyList);
        new e(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "csv", emptyList);
        new e(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "html", emptyList);
        new e(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, UIConstant.JAVASCRIPT, emptyList);
        new e(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "vcard", emptyList);
        new e(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "xml", emptyList);
        new e(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "event-stream", emptyList);
    }
}
