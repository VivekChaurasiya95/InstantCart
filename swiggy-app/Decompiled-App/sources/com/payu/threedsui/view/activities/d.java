package com.payu.threedsui.view.activities;

import android.content.Intent;
import android.os.Bundle;
import com.newrelic.agent.android.harvest.AgentHealth;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.otpparser.OtpParser;
import com.payu.threedsbase.constants.APIConstants;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25307a;
    public final /* synthetic */ FallbackActivity b;

    public /* synthetic */ d(FallbackActivity fallbackActivity, int i2) {
        this.f25307a = i2;
        this.b = fallbackActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle extras;
        int i2 = this.f25307a;
        FallbackActivity fallbackActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = FallbackActivity.r;
                try {
                    FileInputStream fileInputStreamOpenFileInput = fallbackActivity.openFileInput(APIConstants.INITIAILIZE);
                    fileInputStreamOpenFileInput.getClass();
                    StringBuilder sb = new StringBuilder();
                    int i4 = 0;
                    while (true) {
                        try {
                            int i5 = fileInputStreamOpenFileInput.read();
                            if (i5 == -1) {
                                fileInputStreamOpenFileInput.close();
                            } else {
                                if (i4 % 2 == 0) {
                                    sb.append((char) (i5 - ((i4 % 5) + 1)));
                                } else {
                                    sb.append((char) ((i4 % 5) + 1 + i5));
                                }
                                i4++;
                            }
                            break;
                        } catch (IOException unused) {
                        }
                        fallbackActivity.f25299j = new JSONObject(sb.toString());
                    }
                } catch (Exception e2) {
                    LogInstrumentation.d(AgentHealth.DEFAULT_KEY, "" + e2.getMessage());
                    return;
                }
                break;
            default:
                int i6 = FallbackActivity.r;
                if (fallbackActivity.f25302m) {
                    OtpParser companion = OtpParser.INSTANCE.getInstance(fallbackActivity);
                    fallbackActivity.f25300k = companion;
                    if (companion != null) {
                        companion.startListening(fallbackActivity);
                    }
                    Intent intent = fallbackActivity.getIntent();
                    if (intent != null && (extras = intent.getExtras()) != null) {
                        extras.getBoolean(APIConstants.AUTO_SUBMIT);
                        break;
                    }
                }
                break;
        }
    }
}
