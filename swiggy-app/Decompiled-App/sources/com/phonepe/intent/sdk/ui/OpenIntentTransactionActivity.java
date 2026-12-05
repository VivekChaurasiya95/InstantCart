package com.phonepe.intent.sdk.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.phonepe.intent.sdk.R;
import com.phonepe.intent.sdk.api.TransactionRequest;
import jmjou.jmjou;
import krrvc.adjic;
import krrvc.cqqlq;
import krrvc.gvumm;
import krrvc.rcibs;
import org.json.JSONObject;
import qwsnv.irjuc;
import qwsnv.qwsnv;
import rmqfk.uauho;
import wlgrx.npzhg;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class OpenIntentTransactionActivity extends Activity implements qwsnv, TraceFieldInterface {

    /* JADX INFO: renamed from: zihjx, reason: collision with root package name */
    public static final String f25371zihjx = Activity.class.getName();
    public Trace _nr_trace;

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public uauho f25372chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public TransactionRequest f25373cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou f25374irjuc;

    /* JADX INFO: renamed from: jmbjl, reason: collision with root package name */
    public cqqlq f25375jmbjl;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public irjuc f25376jmjou;

    /* JADX INFO: renamed from: qwsnv, reason: collision with root package name */
    public String f25377qwsnv;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public npzhg f25378rmqfk;

    /* JADX INFO: renamed from: wlgrx, reason: collision with root package name */
    public int f25379wlgrx = 0;

    @Override // qwsnv.qwsnv
    public final void cqqlq(String str) {
        npzhg npzhgVar = (npzhg) rmqfk.irjuc.fromJsonString(str, this.f25374irjuc, npzhg.class);
        this.f25378rmqfk = npzhgVar;
        if (npzhgVar == null) {
            this.f25375jmbjl.cqqlq(this.f25375jmbjl.irjuc("SDK_NETWORK_ERROR").irjuc("sdkFlowType", gvumm.OPEN_INTENT_CUSTOM).irjuc("openIntentWithApp", this.f25377qwsnv).irjuc("errorMessage", str));
            Intent intent = new Intent();
            intent.putExtra("key_txn_result", this.f25374irjuc.jmjou("NETWORK_ERROR").toJsonString());
            setResult(0, intent);
            finish();
            return;
        }
        if (this.f25377qwsnv != null) {
            Intent intent2 = new Intent();
            intent2.setAction("android.intent.action.VIEW");
            intent2.setPackage(this.f25377qwsnv);
            intent2.setData(Uri.parse((String) rmqfk.irjuc.get((JSONObject) this.f25378rmqfk.get("data"), "redirectURL")));
            try {
                startActivityForResult(intent2, 8888);
                irjuc("SDK_CUSTOM_OPEN_INTENT_APP_INVOKE_SUCCESS");
            } catch (Exception unused) {
                irjuc("SDK_CUSTOM_OPEN_INTENT_APP_INVOKE_FAILED");
            }
        }
    }

    public final void irjuc() {
        final int i2 = 0;
        if (this.f25379wlgrx >= 3) {
            irjuc("SDK_CUSTOM_OPEN_INTENT_RETRY_LIMIT_EXCEEDED");
            Intent intent = new Intent();
            intent.putExtra("key_txn_result", this.f25374irjuc.jmjou("RETRY_LIMIT_EXCEEDED").toJsonString());
            setResult(0, intent);
            finish();
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(R.string.error_message).setCancelable(false);
        final int i3 = 1;
        builder.setPositiveButton("Retry", new DialogInterface.OnClickListener(this) { // from class: com.phonepe.intent.sdk.ui.a
            public final /* synthetic */ OpenIntentTransactionActivity b;

            {
                this.b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                int i5 = i2;
                OpenIntentTransactionActivity openIntentTransactionActivity = this.b;
                switch (i5) {
                    case 0:
                        openIntentTransactionActivity.irjuc(dialogInterface, i4);
                        break;
                    default:
                        openIntentTransactionActivity.cqqlq(dialogInterface, i4);
                        break;
                }
            }
        }).setNegativeButton("Close", new DialogInterface.OnClickListener(this) { // from class: com.phonepe.intent.sdk.ui.a
            public final /* synthetic */ OpenIntentTransactionActivity b;

            {
                this.b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                int i5 = i3;
                OpenIntentTransactionActivity openIntentTransactionActivity = this.b;
                switch (i5) {
                    case 0:
                        openIntentTransactionActivity.irjuc(dialogInterface, i4);
                        break;
                    default:
                        openIntentTransactionActivity.cqqlq(dialogInterface, i4);
                        break;
                }
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        if (adjic.irjuc(this)) {
            alertDialogCreate.show();
            alertDialogCreate.getButton(-2).setTextColor(getResources().getColor(R.color.colorText));
            alertDialogCreate.getButton(-1).setTextColor(getResources().getColor(R.color.colorText));
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == 8888) {
            setResult(i3, intent);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        irjuc("SDK_BACK_BUTTON_CLICKED");
        Intent intent = new Intent();
        intent.putExtra("key_txn_result", this.f25374irjuc.jmjou("USER_CANCEL").toJsonString());
        setResult(0, intent);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("OpenIntentTransactionActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OpenIntentTransactionActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "OpenIntentTransactionActivity#onCreate", null);
        }
        super.onCreate(bundle);
        if (bundle != null) {
            this.f25374irjuc = (jmjou) bundle.getParcelable("data_factory");
            this.f25378rmqfk = (npzhg) bundle.getParcelable("redirect_response");
            this.f25373cqqlq = (TransactionRequest) bundle.getParcelable("request");
            this.f25372chmha = (uauho) bundle.getParcelable("sdk_context");
            this.f25377qwsnv = bundle.getString("openIntentWithApp");
            this.f25375jmbjl = (cqqlq) this.f25374irjuc.irjuc(cqqlq.class);
            this.f25376jmjou = (irjuc) this.f25374irjuc.irjuc(irjuc.class);
        } else if (getIntent() != null && getIntent().getExtras() != null && this.f25378rmqfk == null) {
            this.f25374irjuc = (jmjou) getIntent().getParcelableExtra("data_factory");
            this.f25377qwsnv = getIntent().getStringExtra("openIntentWithApp");
            this.f25373cqqlq = (TransactionRequest) getIntent().getParcelableExtra("request");
            this.f25372chmha = (uauho) getIntent().getParcelableExtra("sdk_context");
            this.f25376jmjou = (irjuc) this.f25374irjuc.irjuc(irjuc.class);
            this.f25375jmbjl = (cqqlq) this.f25374irjuc.irjuc(cqqlq.class);
            this.f25376jmjou.irjuc(this.f25373cqqlq, this.f25372chmha, this);
            irjuc("SDK_CUSTOM_OPEN_INTENT_ACTIVITY_STARTED");
        }
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("sdk_context", this.f25372chmha);
        bundle.putParcelable("data_factory", this.f25374irjuc);
        bundle.putParcelable("redirect_response", this.f25378rmqfk);
        bundle.putParcelable("request", this.f25373cqqlq);
        bundle.putString("openIntentWithApp", this.f25377qwsnv);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }

    public final void irjuc(String str) {
        this.f25375jmbjl.cqqlq(this.f25375jmbjl.irjuc(str).irjuc("sdkFlowType", gvumm.OPEN_INTENT_CUSTOM).irjuc("openIntentWithApp", this.f25377qwsnv));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void irjuc(DialogInterface dialogInterface, int i2) {
        this.f25376jmjou.irjuc(this.f25373cqqlq, this.f25372chmha, this);
        this.f25379wlgrx++;
        dialogInterface.dismiss();
    }

    @Override // qwsnv.qwsnv
    public final void irjuc(String str, int i2) {
        rcibs.irjuc(f25371zihjx, "onFailure: " + str);
        this.f25375jmbjl.cqqlq(this.f25375jmbjl.irjuc("SDK_NETWORK_ERROR").irjuc("sdkFlowType", gvumm.OPEN_INTENT_CUSTOM).irjuc("openIntentWithApp", this.f25377qwsnv).irjuc("errorMessage", str));
        irjuc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cqqlq(DialogInterface dialogInterface, int i2) {
        Intent intent = new Intent();
        intent.putExtra("key_txn_result", this.f25374irjuc.jmjou("FAILED").toJsonString());
        setResult(0, intent);
        finish();
        dialogInterface.dismiss();
    }
}
