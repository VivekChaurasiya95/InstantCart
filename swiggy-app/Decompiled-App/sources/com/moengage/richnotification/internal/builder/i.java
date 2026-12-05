package com.moengage.richnotification.internal.builder;

import androidx.compose.runtime.z2;
import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.android.dw.renderer.compose.o;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24801a;

    public /* synthetic */ i(int i2) {
        this.f24801a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24801a) {
            case 0:
                return "RichPush_6.4.1_TemplateBuilder buildTemplate() : Will attempt to build template.";
            case 1:
                return "RichPush_6.4.1_TemplateBuilder buildTemplate() : Talkback is enabled. Will not show carousel.";
            case 2:
                return "RichPush_6.4.1_TemplateBuilder buildTemplate() : Updated payload: ";
            case 3:
                return "RichPush_6.4.1_TemplateBuilder buildTemplate() : Will add big text to notification";
            case 4:
                return "RichPush_6.4.1_TemplateBuilder buildTemplate() : ";
            case 5:
                return "RichPush_6.4.1_TemplateBuilder buildBigTextStyleNotification() :";
            case 6:
                return "RichPush_6.4.1_TemplateHelper setAssetsIfRequired() : Not a valid asset color, using default.";
            case 7:
                return "RichPush_6.4.1_TemplateHelper scaleBitmap() : ";
            case 8:
                return "RichPush_6.4.1_TimerTemplateBuilder buildCollapsedTimerTemplate() : Does not have minimum text.";
            case 9:
                return "RichPush_6.4.1_TimerTemplateBuilder buildExpandedProgressTemplate() : Does not have permission to schedule exact alarm.";
            case 10:
                return "RichPush_6.4.1_TimerTemplateBuilder buildExpandedProgressTemplate() : Does not have minimum text.";
            case 11:
                return "RichPush_6.4.1_TimerTemplateBuilder buildExpandedTimerTemplate() : Does not have minimum text.";
            case 12:
                return "RichPush_6.4.1_TimerTemplateBuilder buildCollapsedProgressTemplate() : Does not have minimum text.";
            case 13:
                return "RichPush_6.4.1_RichNotificationObserver deInitialise(): ";
            case 14:
                return "RichPush_6.4.1_RichNotificationObserver deInitialise() : ";
            case 15:
                return "RichPush_6.4.1_ImageManager getImageFromUrl() : ";
            case 16:
                return "RichPush_6.4.1_ImageManager isImageExist() : ";
            case 17:
                return "RichPush_6.4.1_ImageManager saveImage() : ";
            case 18:
                return "RichPush_6.4.1_PayloadParser parseTemplate() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "SDKDebugger_2.2.0_Utils shareText(): ";
            case 20:
                return "SDKDebugger_2.2.0_Utils getInstanceFromDeepLink() : Workspace id not present in extras.";
            case 21:
                return "SDKDebugger_2.2.0_Utils getInstanceFromDeepLink() : Instance not found.";
            case 22:
                return "SDKDebugger_2.2.0DebuggerStateObserver deInitialise(): ";
            case 23:
                return "SDKDebugger_2.2.0DebuggerStateObserver deInitialise() : ";
            case 24:
                return "SDKDebugger_2.2.0_DebuggerViewModelFactory create(): ";
            case 25:
                return ReverseProtoWriter.forwardBuffer_delegate$lambda$0();
            case 26:
                throw new IllegalStateException("No view context found");
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new com.swiggy.android.dw.renderer.compose.a();
            case 28:
                z2 z2Var = o.f25522a;
                return null;
            default:
                return EmptyList.f87280a;
        }
    }

    public /* synthetic */ i(Object obj, int i2) {
        this.f24801a = i2;
    }
}
