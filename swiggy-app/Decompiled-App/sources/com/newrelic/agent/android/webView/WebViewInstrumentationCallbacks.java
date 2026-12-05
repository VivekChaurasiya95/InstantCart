package com.newrelic.agent.android.webView;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;

/* JADX INFO: loaded from: classes4.dex */
public class WebViewInstrumentationCallbacks {
    private static final AgentLog log = AgentLogManager.getAgentLog();

    public static void ButtonClicked(View view) {
        try {
            String resourceName = view.getResources().getResourceName(view.getId());
            log.debug("ViewCapture ButtonClicked: " + resourceName);
        } catch (Exception unused) {
        }
    }

    public static void ButtonLongClicked(View view) {
        try {
            String resourceName = view.getResources().getResourceName(view.getId());
            log.debug("ViewCapture ButtonLongClicked: " + resourceName);
        } catch (Exception unused) {
        }
    }

    public static void OnCheckedChange(RadioGroup radioGroup, int i2) {
        for (int i3 = 0; i3 < radioGroup.getChildCount(); i3++) {
            try {
                View childAt = radioGroup.getChildAt(i3);
                if (childAt instanceof CompoundButton) {
                    CompoundButton compoundButton = (CompoundButton) childAt;
                    if (compoundButton.getId() == i2) {
                        log.debug("ViewCapture: " + compoundButton.getText().toString() + " Checked: " + i2);
                    } else {
                        continue;
                    }
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    public static void OnDialogButtonClicked(DialogInterface dialogInterface, int i2) {
        try {
            if (dialogInterface instanceof AlertDialog) {
                String string = ((AlertDialog) dialogInterface).getButton(i2).getText().toString();
                log.debug("ViewCapture: Dialog Button Clicked: " + string);
            }
            log.debug("ViewCapture: Dialog Button Clicked");
        } catch (Exception unused) {
        }
    }

    public static void OnListItemClicked(AdapterView adapterView, View view) {
        try {
            String resourceName = view.getResources().getResourceName(view.getId());
            log.debug("ViewCapture ListItemClicked: " + resourceName);
        } catch (Exception unused) {
        }
    }

    public static void loadUrlCalled(WebView webView) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBVIEW_LOAD_URL);
    }

    public static void onPageFinishedCalled(WebViewClient webViewClient, WebView webView, String str) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBVIEW_PAGE_FINISHED);
    }

    public static void postUrlCalled(WebView webView) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_WEBVIEW_POST_URL);
    }

    public static void OnCheckedChange(CompoundButton compoundButton, boolean z) {
        try {
            log.debug("ViewCapture: " + compoundButton.getText().toString() + " Checked: " + z);
        } catch (Exception unused) {
        }
    }
}
