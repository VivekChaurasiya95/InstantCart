package com.phonepe.intent.sdk.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.phonepe.intent.sdk.R;
import com.phonepe.intent.sdk.api.TransactionRequest;
import jmjou.jmjou;
import krrvc.cqqlq;
import krrvc.gvumm;
import qwsnv.qwsnv;
import rmqfk.uauho;
import wlgrx.npzhg;
import zihjx.rmqfk;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class UpiAppsSelectionDialogActivity extends Activity implements qwsnv, DialogInterface.OnKeyListener, DialogInterface.OnCancelListener, TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public uauho f25387chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public TransactionRequest f25388cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou f25389irjuc;

    /* JADX INFO: renamed from: jmbjl, reason: collision with root package name */
    public npzhg f25390jmbjl;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public qwsnv.irjuc f25391jmjou;

    /* JADX INFO: renamed from: qwsnv, reason: collision with root package name */
    public cqqlq f25392qwsnv;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public irjuc f25393rmqfk;

    public class irjuc extends Dialog {
        public irjuc(@NonNull Context context, int i2) {
            super(context, i2);
        }

        @Override // android.app.Dialog
        public final void show() {
            Window window = getWindow();
            window.setGravity(80);
            window.setLayout(-1, -2);
            super.show();
        }
    }

    @Override // qwsnv.qwsnv
    public final void cqqlq(String str) {
        npzhg npzhgVar = (npzhg) rmqfk.irjuc.fromJsonString(str, this.f25389irjuc, npzhg.class);
        this.f25390jmbjl = npzhgVar;
        cqqlq cqqlqVar = this.f25392qwsnv;
        if (npzhgVar == null) {
            this.f25392qwsnv.cqqlq(cqqlqVar.irjuc("SDK_NETWORK_ERROR").irjuc("errorMessage", str));
            Intent intent = new Intent();
            intent.putExtra("key_txn_result", this.f25389irjuc.jmjou("NETWORK_ERROR").toJsonString());
            setResult(0, intent);
            finish();
            return;
        }
        this.f25392qwsnv.cqqlq(cqqlqVar.irjuc("SDK_TRANSACTION_TOKEN_RECEIVED"));
        this.f25393rmqfk.findViewById(R.id.loading_animation).setVisibility(8);
        this.f25390jmbjl.irjuc();
        boolean zIsEmpty = this.f25390jmbjl.irjuc().isEmpty();
        irjuc irjucVar = this.f25393rmqfk;
        if (zIsEmpty) {
            irjucVar.findViewById(R.id.error_container).setVisibility(0);
            return;
        }
        ((TextView) irjucVar.findViewById(R.id.pay_via_text_view)).setText(R.string.pay_via);
        GridView gridView = (GridView) this.f25393rmqfk.findViewById(R.id.gridview);
        gridView.setVisibility(0);
        gridView.setAdapter((ListAdapter) new npzhg.irjuc(this, this.f25390jmbjl, this.f25389irjuc, this.f25393rmqfk));
    }

    @Override // qwsnv.qwsnv
    public final void irjuc(String str, int i2) {
        this.f25392qwsnv.cqqlq(this.f25392qwsnv.irjuc("SDK_NETWORK_ERROR").irjuc("errorMessage", str));
        this.f25393rmqfk.findViewById(R.id.loading_animation).setVisibility(8);
        this.f25393rmqfk.findViewById(R.id.error_container).setVisibility(0);
        ((TextView) this.f25393rmqfk.findViewById(R.id.error_message)).setText(R.string.error_message);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == 1234) {
            setResult(i3, intent);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        irjuc irjucVar = this.f25393rmqfk;
        if (irjucVar != null) {
            irjucVar.dismiss();
        }
        this.f25392qwsnv.cqqlq(this.f25392qwsnv.irjuc("SDK_NETWORK_ERROR").irjuc("errorMessage", "SDK_BACK_BUTTON_CLICKED"));
        Intent intent = new Intent();
        intent.putExtra("key_txn_result", this.f25389irjuc.jmjou("USER_CANCEL").toJsonString());
        setResult(0, intent);
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        onBackPressed();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("UpiAppsSelectionDialogActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "UpiAppsSelectionDialogActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "UpiAppsSelectionDialogActivity#onCreate", null);
        }
        super.onCreate(bundle);
        if (bundle != null) {
            this.f25389irjuc = (jmjou) bundle.getParcelable("data_factory");
            this.f25390jmbjl = (npzhg) bundle.getParcelable("redirect_response");
            this.f25388cqqlq = (TransactionRequest) bundle.getParcelable("request");
            this.f25387chmha = (uauho) bundle.getParcelable("sdk_context");
            this.f25392qwsnv = (cqqlq) this.f25389irjuc.irjuc(cqqlq.class);
            this.f25391jmjou = (qwsnv.irjuc) this.f25389irjuc.irjuc(qwsnv.irjuc.class);
        } else if (getIntent() != null && getIntent().getExtras() != null && this.f25390jmbjl == null) {
            jmjou jmjouVar = (jmjou) getIntent().getParcelableExtra("data_factory");
            this.f25389irjuc = jmjouVar;
            this.f25392qwsnv = (cqqlq) jmjouVar.irjuc(cqqlq.class);
            irjuc irjucVar = new irjuc(this, R.style.phonepeThemeInvisible);
            this.f25393rmqfk = irjucVar;
            irjucVar.setContentView(R.layout.upi_apps_dialog_layout);
            this.f25393rmqfk.setCancelable(true);
            this.f25393rmqfk.setOnCancelListener(this);
            this.f25393rmqfk.setOnKeyListener(this);
            this.f25393rmqfk.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
            ((TextView) this.f25393rmqfk.findViewById(R.id.pay_via_text_view)).setText(R.string.getting_apps);
            irjuc irjucVar2 = this.f25393rmqfk;
            View viewFindViewById = irjucVar2.findViewById(R.id.circle_one);
            View viewFindViewById2 = irjucVar2.findViewById(R.id.circle_two);
            View viewFindViewById3 = irjucVar2.findViewById(R.id.circle_three);
            View viewFindViewById4 = irjucVar2.findViewById(R.id.circle_four);
            viewFindViewById.startAnimation(irjuc(viewFindViewById, 0));
            viewFindViewById2.startAnimation(irjuc(viewFindViewById2, 150));
            viewFindViewById3.startAnimation(irjuc(viewFindViewById3, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE));
            viewFindViewById4.startAnimation(irjuc(viewFindViewById4, 450));
            this.f25393rmqfk.show();
            this.f25391jmjou = (qwsnv.irjuc) this.f25389irjuc.irjuc(qwsnv.irjuc.class);
            this.f25388cqqlq = (TransactionRequest) getIntent().getParcelableExtra("request");
            uauho uauhoVar = (uauho) getIntent().getParcelableExtra("sdk_context");
            this.f25387chmha = uauhoVar;
            this.f25391jmjou.irjuc(this.f25388cqqlq, uauhoVar, this);
            this.f25392qwsnv.cqqlq(this.f25392qwsnv.irjuc("SDK_UPI_APP_SELECTION_ACTIVITY_STARTED").irjuc("sdkFlowType", gvumm.OPEN_INTENT));
        }
        TraceMachine.exitMethod();
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            return false;
        }
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.f25389irjuc = (jmjou) bundle.getParcelable("data_factory");
        this.f25390jmbjl = (npzhg) bundle.getParcelable("redirect_response");
        this.f25388cqqlq = (TransactionRequest) bundle.getParcelable("request");
        this.f25387chmha = (uauho) bundle.getParcelable("sdk_context");
        this.f25392qwsnv = (cqqlq) this.f25389irjuc.irjuc(cqqlq.class);
        this.f25391jmjou = (qwsnv.irjuc) this.f25389irjuc.irjuc(qwsnv.irjuc.class);
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("sdk_context", this.f25387chmha);
        bundle.putParcelable("data_factory", this.f25389irjuc);
        bundle.putParcelable("redirect_response", this.f25390jmbjl);
        bundle.putParcelable("request", this.f25388cqqlq);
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

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public static AlphaAnimation irjuc(@NonNull View view, int i2) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.5f);
        alphaAnimation.setDuration(450L);
        long j2 = i2;
        alphaAnimation.setStartOffset(j2);
        alphaAnimation.setAnimationListener(new zihjx.jmjou(view, alphaAnimation2));
        alphaAnimation2.setDuration(450L);
        alphaAnimation2.setStartOffset(j2);
        alphaAnimation2.setAnimationListener(new rmqfk(view, alphaAnimation));
        return alphaAnimation;
    }
}
