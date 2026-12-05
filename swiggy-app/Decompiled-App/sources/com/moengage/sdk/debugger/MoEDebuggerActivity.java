package com.moengage.sdk.debugger;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.work.impl.model.p;
import com.moengage.core.internal.model.t;
import com.moengage.core.model.environment.MoEngageEnvironment;
import com.moengage.sdk.debugger.internal.model.DebuggerStatus;
import com.moengage.sdk.debugger.internal.model.MessageType;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moengage/sdk/debugger/MoEDebuggerActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "sdk-debugger_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class MoEDebuggerActivity extends AppCompatActivity implements TraceFieldInterface {
    public static final /* synthetic */ int z = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ProgressBar f24853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f24854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayout f24855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f24856m;
    public TextView n;
    public TextView o;
    public AppCompatButton p;
    public AppCompatButton q;
    public AppCompatButton r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public t x;
    public com.moengage.sdk.debugger.internal.viewmodel.d y;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f24852i = "SDKDebugger_2.2.0_MoEDebuggerActivity";
    public int w = 5;

    public final void C0() {
        t tVar = this.x;
        if (tVar == null) {
            Intrinsics.l("sdkInstance");
            throw null;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new a(this, 6), 7);
        TextView textView = this.s;
        if (textView == null) {
            Intrinsics.l("workspaceIdView");
            throw null;
        }
        t tVar2 = this.x;
        if (tVar2 == null) {
            Intrinsics.l("sdkInstance");
            throw null;
        }
        textView.setText(tVar2.f24462a.f24344a);
        TextView textView2 = this.t;
        if (textView2 == null) {
            Intrinsics.l("environmentView");
            throw null;
        }
        boolean zP = com.moengage.core.internal.utils.d.p(this);
        t tVar3 = this.x;
        if (tVar3 == null) {
            Intrinsics.l("sdkInstance");
            throw null;
        }
        MoEngageEnvironment moEngageEnvironment = tVar3.b.b().f23978a;
        moEngageEnvironment.getClass();
        if (com.moengage.sdk.debugger.internal.b.f24863a[moEngageEnvironment.ordinal()] == 1) {
            moEngageEnvironment = zP ? MoEngageEnvironment.TEST : MoEngageEnvironment.LIVE;
        }
        textView2.setText(moEngageEnvironment.toString());
    }

    public final void D0() {
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        final int i2 = 1;
        final int i3 = 0;
        com.moengage.firebase.a.q(0, null, null, new a(this, 1), 7);
        setSupportActionBar((Toolbar) findViewById(f.toolbar));
        this.f24853j = (ProgressBar) findViewById(f.progressIndicatorView);
        this.f24854k = (TextView) findViewById(f.errorMessageTextView);
        this.f24855l = (LinearLayout) findViewById(f.infoSectionView);
        this.f24856m = (TextView) findViewById(f.logLevelTextView);
        this.n = (TextView) findViewById(f.startTimeTextView);
        this.o = (TextView) findViewById(f.endTimeTextView);
        this.q = (AppCompatButton) findViewById(f.stopButtonView);
        this.r = (AppCompatButton) findViewById(f.startButtonView);
        this.p = (AppCompatButton) findViewById(f.extendButtonView);
        this.s = (TextView) findViewById(f.workspaceIdTextView);
        this.t = (TextView) findViewById(f.environmentTextView);
        this.u = (TextView) findViewById(f.deviceIdTextView);
        this.v = (TextView) findViewById(f.uniqueIdTextView);
        AppCompatButton appCompatButton = this.r;
        if (appCompatButton == null) {
            Intrinsics.l("startDebuggerView");
            throw null;
        }
        appCompatButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.moengage.sdk.debugger.b
            public final /* synthetic */ MoEDebuggerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                int i5 = 1;
                MoEDebuggerActivity moEDebuggerActivity = this.b;
                switch (i4) {
                    case 0:
                        com.moengage.sdk.debugger.internal.viewmodel.d dVar = moEDebuggerActivity.y;
                        if (dVar == null) {
                            Intrinsics.l("viewModel");
                            throw null;
                        }
                        dVar.b.c().f(new com.moengage.sdk.debugger.internal.viewmodel.a(dVar, moEDebuggerActivity.w, 0));
                        String string = moEDebuggerActivity.getResources().getString(i.moe_debugger_enable_log_update_message);
                        string.getClass();
                        moEDebuggerActivity.H0(string, MessageType.TOAST);
                        return;
                    case 1:
                        com.moengage.sdk.debugger.internal.viewmodel.d dVar2 = moEDebuggerActivity.y;
                        if (dVar2 == null) {
                            Intrinsics.l("viewModel");
                            throw null;
                        }
                        dVar2.b.c().f(new com.moengage.sdk.debugger.internal.viewmodel.c(dVar2, i5));
                        String string2 = moEDebuggerActivity.getResources().getString(i.moe_debugger_disable_log_update_message);
                        string2.getClass();
                        moEDebuggerActivity.H0(string2, MessageType.TOAST);
                        return;
                    default:
                        com.moengage.sdk.debugger.internal.viewmodel.d dVar3 = moEDebuggerActivity.y;
                        if (dVar3 == null) {
                            Intrinsics.l("viewModel");
                            throw null;
                        }
                        dVar3.b.c().f(new com.moengage.sdk.debugger.internal.viewmodel.a(dVar3, moEDebuggerActivity.w, i5));
                        String string3 = moEDebuggerActivity.getResources().getString(i.moe_debugger_timing_update_message);
                        string3.getClass();
                        moEDebuggerActivity.H0(string3, MessageType.TOAST);
                        return;
                }
            }
        });
        AppCompatButton appCompatButton2 = this.q;
        if (appCompatButton2 == null) {
            Intrinsics.l("stopDebuggerView");
            throw null;
        }
        appCompatButton2.setOnClickListener(new View.OnClickListener(this) { // from class: com.moengage.sdk.debugger.b
            public final /* synthetic */ MoEDebuggerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                int i5 = 1;
                MoEDebuggerActivity moEDebuggerActivity = this.b;
                switch (i4) {
                    case 0:
                        com.moengage.sdk.debugger.internal.viewmodel.d dVar = moEDebuggerActivity.y;
                        if (dVar == null) {
                            Intrinsics.l("viewModel");
                            throw null;
                        }
                        dVar.b.c().f(new com.moengage.sdk.debugger.internal.viewmodel.a(dVar, moEDebuggerActivity.w, 0));
                        String string = moEDebuggerActivity.getResources().getString(i.moe_debugger_enable_log_update_message);
                        string.getClass();
                        moEDebuggerActivity.H0(string, MessageType.TOAST);
                        return;
                    case 1:
                        com.moengage.sdk.debugger.internal.viewmodel.d dVar2 = moEDebuggerActivity.y;
                        if (dVar2 == null) {
                            Intrinsics.l("viewModel");
                            throw null;
                        }
                        dVar2.b.c().f(new com.moengage.sdk.debugger.internal.viewmodel.c(dVar2, i5));
                        String string2 = moEDebuggerActivity.getResources().getString(i.moe_debugger_disable_log_update_message);
                        string2.getClass();
                        moEDebuggerActivity.H0(string2, MessageType.TOAST);
                        return;
                    default:
                        com.moengage.sdk.debugger.internal.viewmodel.d dVar3 = moEDebuggerActivity.y;
                        if (dVar3 == null) {
                            Intrinsics.l("viewModel");
                            throw null;
                        }
                        dVar3.b.c().f(new com.moengage.sdk.debugger.internal.viewmodel.a(dVar3, moEDebuggerActivity.w, i5));
                        String string3 = moEDebuggerActivity.getResources().getString(i.moe_debugger_timing_update_message);
                        string3.getClass();
                        moEDebuggerActivity.H0(string3, MessageType.TOAST);
                        return;
                }
            }
        });
        AppCompatButton appCompatButton3 = this.p;
        if (appCompatButton3 == null) {
            Intrinsics.l("extendDebuggerTimeView");
            throw null;
        }
        final int i4 = 2;
        appCompatButton3.setOnClickListener(new View.OnClickListener(this) { // from class: com.moengage.sdk.debugger.b
            public final /* synthetic */ MoEDebuggerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                int i6 = 1;
                MoEDebuggerActivity moEDebuggerActivity = this.b;
                switch (i5) {
                    case 0:
                        com.moengage.sdk.debugger.internal.viewmodel.d dVar = moEDebuggerActivity.y;
                        if (dVar == null) {
                            Intrinsics.l("viewModel");
                            throw null;
                        }
                        dVar.b.c().f(new com.moengage.sdk.debugger.internal.viewmodel.a(dVar, moEDebuggerActivity.w, 0));
                        String string = moEDebuggerActivity.getResources().getString(i.moe_debugger_enable_log_update_message);
                        string.getClass();
                        moEDebuggerActivity.H0(string, MessageType.TOAST);
                        return;
                    case 1:
                        com.moengage.sdk.debugger.internal.viewmodel.d dVar2 = moEDebuggerActivity.y;
                        if (dVar2 == null) {
                            Intrinsics.l("viewModel");
                            throw null;
                        }
                        dVar2.b.c().f(new com.moengage.sdk.debugger.internal.viewmodel.c(dVar2, i6));
                        String string2 = moEDebuggerActivity.getResources().getString(i.moe_debugger_disable_log_update_message);
                        string2.getClass();
                        moEDebuggerActivity.H0(string2, MessageType.TOAST);
                        return;
                    default:
                        com.moengage.sdk.debugger.internal.viewmodel.d dVar3 = moEDebuggerActivity.y;
                        if (dVar3 == null) {
                            Intrinsics.l("viewModel");
                            throw null;
                        }
                        dVar3.b.c().f(new com.moengage.sdk.debugger.internal.viewmodel.a(dVar3, moEDebuggerActivity.w, i6));
                        String string3 = moEDebuggerActivity.getResources().getString(i.moe_debugger_timing_update_message);
                        string3.getClass();
                        moEDebuggerActivity.H0(string3, MessageType.TOAST);
                        return;
                }
            }
        });
    }

    public final void E0() {
        t tVar = this.x;
        if (tVar == null) {
            Intrinsics.l("sdkInstance");
            throw null;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new a(this, 5), 7);
        int i2 = this.w;
        t tVar2 = this.x;
        if (tVar2 == null) {
            Intrinsics.l("sdkInstance");
            throw null;
        }
        com.moengage.sdk.debugger.internal.viewmodel.d dVar = (com.moengage.sdk.debugger.internal.viewmodel.d) new ViewModelProvider(this, new com.moengage.sdk.debugger.internal.viewmodel.e(i2, tVar2, this)).get(com.moengage.sdk.debugger.internal.viewmodel.d.class);
        this.y = dVar;
        if (dVar == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        final int i3 = 0;
        dVar.f24884e.observe(this, new e(0, new Function1(this) { // from class: com.moengage.sdk.debugger.c
            public final /* synthetic */ MoEDebuggerActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                MoEDebuggerActivity moEDebuggerActivity = this.b;
                switch (i4) {
                    case 0:
                        DebuggerStatus debuggerStatus = (DebuggerStatus) obj;
                        int i5 = MoEDebuggerActivity.z;
                        debuggerStatus.getClass();
                        int i6 = d.f24860a[debuggerStatus.ordinal()];
                        ProgressBar progressBar = moEDebuggerActivity.f24853j;
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (progressBar == null) {
                                    Intrinsics.l("progressBarView");
                                    throw null;
                                }
                                progressBar.setVisibility(8);
                                TextView textView = moEDebuggerActivity.f24854k;
                                if (textView == null) {
                                    Intrinsics.l("errorMessageView");
                                    throw null;
                                }
                                textView.setVisibility(8);
                                LinearLayout linearLayout = moEDebuggerActivity.f24855l;
                                if (linearLayout == null) {
                                    Intrinsics.l("infoSectionView");
                                    throw null;
                                }
                                linearLayout.setVisibility(0);
                                DebuggerStatus debuggerStatus2 = DebuggerStatus.ENABLED;
                                AppCompatButton appCompatButton = moEDebuggerActivity.r;
                                if (debuggerStatus == debuggerStatus2) {
                                    if (appCompatButton == null) {
                                        Intrinsics.l("startDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton.setVisibility(8);
                                    AppCompatButton appCompatButton2 = moEDebuggerActivity.q;
                                    if (appCompatButton2 == null) {
                                        Intrinsics.l("stopDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton2.setVisibility(0);
                                    AppCompatButton appCompatButton3 = moEDebuggerActivity.p;
                                    if (appCompatButton3 == null) {
                                        Intrinsics.l("extendDebuggerTimeView");
                                        throw null;
                                    }
                                    appCompatButton3.setVisibility(0);
                                } else {
                                    if (appCompatButton == null) {
                                        Intrinsics.l("startDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton.setVisibility(0);
                                    AppCompatButton appCompatButton4 = moEDebuggerActivity.q;
                                    if (appCompatButton4 == null) {
                                        Intrinsics.l("stopDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton4.setVisibility(8);
                                    AppCompatButton appCompatButton5 = moEDebuggerActivity.p;
                                    if (appCompatButton5 == null) {
                                        Intrinsics.l("extendDebuggerTimeView");
                                        throw null;
                                    }
                                    appCompatButton5.setVisibility(8);
                                }
                            } else {
                                if (progressBar == null) {
                                    Intrinsics.l("progressBarView");
                                    throw null;
                                }
                                progressBar.setVisibility(8);
                                TextView textView2 = moEDebuggerActivity.f24854k;
                                if (textView2 == null) {
                                    Intrinsics.l("errorMessageView");
                                    throw null;
                                }
                                textView2.setVisibility(0);
                                LinearLayout linearLayout2 = moEDebuggerActivity.f24855l;
                                if (linearLayout2 == null) {
                                    Intrinsics.l("infoSectionView");
                                    throw null;
                                }
                                linearLayout2.setVisibility(8);
                            }
                        } else {
                            if (progressBar == null) {
                                Intrinsics.l("progressBarView");
                                throw null;
                            }
                            progressBar.setVisibility(0);
                            TextView textView3 = moEDebuggerActivity.f24854k;
                            if (textView3 == null) {
                                Intrinsics.l("errorMessageView");
                                throw null;
                            }
                            textView3.setVisibility(8);
                            LinearLayout linearLayout3 = moEDebuggerActivity.f24855l;
                            if (linearLayout3 == null) {
                                Intrinsics.l("infoSectionView");
                                throw null;
                            }
                            linearLayout3.setVisibility(8);
                        }
                        return Unit.f87273a;
                    case 1:
                        String str = (String) obj;
                        TextView textView4 = moEDebuggerActivity.u;
                        if (textView4 != null) {
                            textView4.setText(str);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("deviceIdView");
                        throw null;
                    case 2:
                        String string = (String) obj;
                        TextView textView5 = moEDebuggerActivity.v;
                        if (textView5 == null) {
                            Intrinsics.l("uniqueIdView");
                            throw null;
                        }
                        if (string == null) {
                            string = moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text);
                            string.getClass();
                        }
                        textView5.setText(string);
                        return Unit.f87273a;
                    default:
                        com.moengage.core.internal.model.logging.c cVar = (com.moengage.core.internal.model.logging.c) obj;
                        int i7 = MoEDebuggerActivity.z;
                        boolean z2 = cVar.b;
                        long j2 = cVar.f24348c;
                        TextView textView6 = moEDebuggerActivity.f24856m;
                        if (z2) {
                            if (textView6 == null) {
                                Intrinsics.l("logLevelView");
                                throw null;
                            }
                            textView6.setText((CharSequence) com.moengage.core.internal.logger.h.b.get(Integer.valueOf(cVar.f24347a)));
                            TextView textView7 = moEDebuggerActivity.n;
                            if (textView7 == null) {
                                Intrinsics.l("startTimeView");
                                throw null;
                            }
                            Locale locale = Locale.ENGLISH;
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", locale);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTimeInMillis(j2 - 7200000);
                            String str2 = simpleDateFormat.format(calendar.getTime());
                            str2.getClass();
                            textView7.setText(str2);
                            TextView textView8 = moEDebuggerActivity.o;
                            if (textView8 == null) {
                                Intrinsics.l("endTimeView");
                                throw null;
                            }
                            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", locale);
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.setTimeInMillis(j2);
                            String str3 = simpleDateFormat2.format(calendar2.getTime());
                            str3.getClass();
                            textView8.setText(str3);
                        } else {
                            if (textView6 == null) {
                                Intrinsics.l("logLevelView");
                                throw null;
                            }
                            textView6.setText((CharSequence) com.moengage.core.internal.logger.h.b.get(Integer.valueOf(moEDebuggerActivity.w)));
                            TextView textView9 = moEDebuggerActivity.n;
                            if (textView9 == null) {
                                Intrinsics.l("startTimeView");
                                throw null;
                            }
                            textView9.setText(moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text));
                            TextView textView10 = moEDebuggerActivity.o;
                            if (textView10 == null) {
                                Intrinsics.l("endTimeView");
                                throw null;
                            }
                            textView10.setText(moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text));
                        }
                        return Unit.f87273a;
                }
            }
        }));
        com.moengage.sdk.debugger.internal.viewmodel.d dVar2 = this.y;
        if (dVar2 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        final int i4 = 1;
        dVar2.f24886g.observe(this, new e(0, new Function1(this) { // from class: com.moengage.sdk.debugger.c
            public final /* synthetic */ MoEDebuggerActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                MoEDebuggerActivity moEDebuggerActivity = this.b;
                switch (i5) {
                    case 0:
                        DebuggerStatus debuggerStatus = (DebuggerStatus) obj;
                        int i6 = MoEDebuggerActivity.z;
                        debuggerStatus.getClass();
                        int i7 = d.f24860a[debuggerStatus.ordinal()];
                        ProgressBar progressBar = moEDebuggerActivity.f24853j;
                        if (i7 != 1) {
                            if (i7 != 2) {
                                if (progressBar == null) {
                                    Intrinsics.l("progressBarView");
                                    throw null;
                                }
                                progressBar.setVisibility(8);
                                TextView textView = moEDebuggerActivity.f24854k;
                                if (textView == null) {
                                    Intrinsics.l("errorMessageView");
                                    throw null;
                                }
                                textView.setVisibility(8);
                                LinearLayout linearLayout = moEDebuggerActivity.f24855l;
                                if (linearLayout == null) {
                                    Intrinsics.l("infoSectionView");
                                    throw null;
                                }
                                linearLayout.setVisibility(0);
                                DebuggerStatus debuggerStatus2 = DebuggerStatus.ENABLED;
                                AppCompatButton appCompatButton = moEDebuggerActivity.r;
                                if (debuggerStatus == debuggerStatus2) {
                                    if (appCompatButton == null) {
                                        Intrinsics.l("startDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton.setVisibility(8);
                                    AppCompatButton appCompatButton2 = moEDebuggerActivity.q;
                                    if (appCompatButton2 == null) {
                                        Intrinsics.l("stopDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton2.setVisibility(0);
                                    AppCompatButton appCompatButton3 = moEDebuggerActivity.p;
                                    if (appCompatButton3 == null) {
                                        Intrinsics.l("extendDebuggerTimeView");
                                        throw null;
                                    }
                                    appCompatButton3.setVisibility(0);
                                } else {
                                    if (appCompatButton == null) {
                                        Intrinsics.l("startDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton.setVisibility(0);
                                    AppCompatButton appCompatButton4 = moEDebuggerActivity.q;
                                    if (appCompatButton4 == null) {
                                        Intrinsics.l("stopDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton4.setVisibility(8);
                                    AppCompatButton appCompatButton5 = moEDebuggerActivity.p;
                                    if (appCompatButton5 == null) {
                                        Intrinsics.l("extendDebuggerTimeView");
                                        throw null;
                                    }
                                    appCompatButton5.setVisibility(8);
                                }
                            } else {
                                if (progressBar == null) {
                                    Intrinsics.l("progressBarView");
                                    throw null;
                                }
                                progressBar.setVisibility(8);
                                TextView textView2 = moEDebuggerActivity.f24854k;
                                if (textView2 == null) {
                                    Intrinsics.l("errorMessageView");
                                    throw null;
                                }
                                textView2.setVisibility(0);
                                LinearLayout linearLayout2 = moEDebuggerActivity.f24855l;
                                if (linearLayout2 == null) {
                                    Intrinsics.l("infoSectionView");
                                    throw null;
                                }
                                linearLayout2.setVisibility(8);
                            }
                        } else {
                            if (progressBar == null) {
                                Intrinsics.l("progressBarView");
                                throw null;
                            }
                            progressBar.setVisibility(0);
                            TextView textView3 = moEDebuggerActivity.f24854k;
                            if (textView3 == null) {
                                Intrinsics.l("errorMessageView");
                                throw null;
                            }
                            textView3.setVisibility(8);
                            LinearLayout linearLayout3 = moEDebuggerActivity.f24855l;
                            if (linearLayout3 == null) {
                                Intrinsics.l("infoSectionView");
                                throw null;
                            }
                            linearLayout3.setVisibility(8);
                        }
                        return Unit.f87273a;
                    case 1:
                        String str = (String) obj;
                        TextView textView4 = moEDebuggerActivity.u;
                        if (textView4 != null) {
                            textView4.setText(str);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("deviceIdView");
                        throw null;
                    case 2:
                        String string = (String) obj;
                        TextView textView5 = moEDebuggerActivity.v;
                        if (textView5 == null) {
                            Intrinsics.l("uniqueIdView");
                            throw null;
                        }
                        if (string == null) {
                            string = moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text);
                            string.getClass();
                        }
                        textView5.setText(string);
                        return Unit.f87273a;
                    default:
                        com.moengage.core.internal.model.logging.c cVar = (com.moengage.core.internal.model.logging.c) obj;
                        int i8 = MoEDebuggerActivity.z;
                        boolean z2 = cVar.b;
                        long j2 = cVar.f24348c;
                        TextView textView6 = moEDebuggerActivity.f24856m;
                        if (z2) {
                            if (textView6 == null) {
                                Intrinsics.l("logLevelView");
                                throw null;
                            }
                            textView6.setText((CharSequence) com.moengage.core.internal.logger.h.b.get(Integer.valueOf(cVar.f24347a)));
                            TextView textView7 = moEDebuggerActivity.n;
                            if (textView7 == null) {
                                Intrinsics.l("startTimeView");
                                throw null;
                            }
                            Locale locale = Locale.ENGLISH;
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", locale);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTimeInMillis(j2 - 7200000);
                            String str2 = simpleDateFormat.format(calendar.getTime());
                            str2.getClass();
                            textView7.setText(str2);
                            TextView textView8 = moEDebuggerActivity.o;
                            if (textView8 == null) {
                                Intrinsics.l("endTimeView");
                                throw null;
                            }
                            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", locale);
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.setTimeInMillis(j2);
                            String str3 = simpleDateFormat2.format(calendar2.getTime());
                            str3.getClass();
                            textView8.setText(str3);
                        } else {
                            if (textView6 == null) {
                                Intrinsics.l("logLevelView");
                                throw null;
                            }
                            textView6.setText((CharSequence) com.moengage.core.internal.logger.h.b.get(Integer.valueOf(moEDebuggerActivity.w)));
                            TextView textView9 = moEDebuggerActivity.n;
                            if (textView9 == null) {
                                Intrinsics.l("startTimeView");
                                throw null;
                            }
                            textView9.setText(moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text));
                            TextView textView10 = moEDebuggerActivity.o;
                            if (textView10 == null) {
                                Intrinsics.l("endTimeView");
                                throw null;
                            }
                            textView10.setText(moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text));
                        }
                        return Unit.f87273a;
                }
            }
        }));
        com.moengage.sdk.debugger.internal.viewmodel.d dVar3 = this.y;
        if (dVar3 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        final int i5 = 2;
        dVar3.f24887h.observe(this, new e(0, new Function1(this) { // from class: com.moengage.sdk.debugger.c
            public final /* synthetic */ MoEDebuggerActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i5;
                MoEDebuggerActivity moEDebuggerActivity = this.b;
                switch (i6) {
                    case 0:
                        DebuggerStatus debuggerStatus = (DebuggerStatus) obj;
                        int i7 = MoEDebuggerActivity.z;
                        debuggerStatus.getClass();
                        int i8 = d.f24860a[debuggerStatus.ordinal()];
                        ProgressBar progressBar = moEDebuggerActivity.f24853j;
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (progressBar == null) {
                                    Intrinsics.l("progressBarView");
                                    throw null;
                                }
                                progressBar.setVisibility(8);
                                TextView textView = moEDebuggerActivity.f24854k;
                                if (textView == null) {
                                    Intrinsics.l("errorMessageView");
                                    throw null;
                                }
                                textView.setVisibility(8);
                                LinearLayout linearLayout = moEDebuggerActivity.f24855l;
                                if (linearLayout == null) {
                                    Intrinsics.l("infoSectionView");
                                    throw null;
                                }
                                linearLayout.setVisibility(0);
                                DebuggerStatus debuggerStatus2 = DebuggerStatus.ENABLED;
                                AppCompatButton appCompatButton = moEDebuggerActivity.r;
                                if (debuggerStatus == debuggerStatus2) {
                                    if (appCompatButton == null) {
                                        Intrinsics.l("startDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton.setVisibility(8);
                                    AppCompatButton appCompatButton2 = moEDebuggerActivity.q;
                                    if (appCompatButton2 == null) {
                                        Intrinsics.l("stopDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton2.setVisibility(0);
                                    AppCompatButton appCompatButton3 = moEDebuggerActivity.p;
                                    if (appCompatButton3 == null) {
                                        Intrinsics.l("extendDebuggerTimeView");
                                        throw null;
                                    }
                                    appCompatButton3.setVisibility(0);
                                } else {
                                    if (appCompatButton == null) {
                                        Intrinsics.l("startDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton.setVisibility(0);
                                    AppCompatButton appCompatButton4 = moEDebuggerActivity.q;
                                    if (appCompatButton4 == null) {
                                        Intrinsics.l("stopDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton4.setVisibility(8);
                                    AppCompatButton appCompatButton5 = moEDebuggerActivity.p;
                                    if (appCompatButton5 == null) {
                                        Intrinsics.l("extendDebuggerTimeView");
                                        throw null;
                                    }
                                    appCompatButton5.setVisibility(8);
                                }
                            } else {
                                if (progressBar == null) {
                                    Intrinsics.l("progressBarView");
                                    throw null;
                                }
                                progressBar.setVisibility(8);
                                TextView textView2 = moEDebuggerActivity.f24854k;
                                if (textView2 == null) {
                                    Intrinsics.l("errorMessageView");
                                    throw null;
                                }
                                textView2.setVisibility(0);
                                LinearLayout linearLayout2 = moEDebuggerActivity.f24855l;
                                if (linearLayout2 == null) {
                                    Intrinsics.l("infoSectionView");
                                    throw null;
                                }
                                linearLayout2.setVisibility(8);
                            }
                        } else {
                            if (progressBar == null) {
                                Intrinsics.l("progressBarView");
                                throw null;
                            }
                            progressBar.setVisibility(0);
                            TextView textView3 = moEDebuggerActivity.f24854k;
                            if (textView3 == null) {
                                Intrinsics.l("errorMessageView");
                                throw null;
                            }
                            textView3.setVisibility(8);
                            LinearLayout linearLayout3 = moEDebuggerActivity.f24855l;
                            if (linearLayout3 == null) {
                                Intrinsics.l("infoSectionView");
                                throw null;
                            }
                            linearLayout3.setVisibility(8);
                        }
                        return Unit.f87273a;
                    case 1:
                        String str = (String) obj;
                        TextView textView4 = moEDebuggerActivity.u;
                        if (textView4 != null) {
                            textView4.setText(str);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("deviceIdView");
                        throw null;
                    case 2:
                        String string = (String) obj;
                        TextView textView5 = moEDebuggerActivity.v;
                        if (textView5 == null) {
                            Intrinsics.l("uniqueIdView");
                            throw null;
                        }
                        if (string == null) {
                            string = moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text);
                            string.getClass();
                        }
                        textView5.setText(string);
                        return Unit.f87273a;
                    default:
                        com.moengage.core.internal.model.logging.c cVar = (com.moengage.core.internal.model.logging.c) obj;
                        int i9 = MoEDebuggerActivity.z;
                        boolean z2 = cVar.b;
                        long j2 = cVar.f24348c;
                        TextView textView6 = moEDebuggerActivity.f24856m;
                        if (z2) {
                            if (textView6 == null) {
                                Intrinsics.l("logLevelView");
                                throw null;
                            }
                            textView6.setText((CharSequence) com.moengage.core.internal.logger.h.b.get(Integer.valueOf(cVar.f24347a)));
                            TextView textView7 = moEDebuggerActivity.n;
                            if (textView7 == null) {
                                Intrinsics.l("startTimeView");
                                throw null;
                            }
                            Locale locale = Locale.ENGLISH;
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", locale);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTimeInMillis(j2 - 7200000);
                            String str2 = simpleDateFormat.format(calendar.getTime());
                            str2.getClass();
                            textView7.setText(str2);
                            TextView textView8 = moEDebuggerActivity.o;
                            if (textView8 == null) {
                                Intrinsics.l("endTimeView");
                                throw null;
                            }
                            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", locale);
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.setTimeInMillis(j2);
                            String str3 = simpleDateFormat2.format(calendar2.getTime());
                            str3.getClass();
                            textView8.setText(str3);
                        } else {
                            if (textView6 == null) {
                                Intrinsics.l("logLevelView");
                                throw null;
                            }
                            textView6.setText((CharSequence) com.moengage.core.internal.logger.h.b.get(Integer.valueOf(moEDebuggerActivity.w)));
                            TextView textView9 = moEDebuggerActivity.n;
                            if (textView9 == null) {
                                Intrinsics.l("startTimeView");
                                throw null;
                            }
                            textView9.setText(moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text));
                            TextView textView10 = moEDebuggerActivity.o;
                            if (textView10 == null) {
                                Intrinsics.l("endTimeView");
                                throw null;
                            }
                            textView10.setText(moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text));
                        }
                        return Unit.f87273a;
                }
            }
        }));
        com.moengage.sdk.debugger.internal.viewmodel.d dVar4 = this.y;
        if (dVar4 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        final int i6 = 3;
        dVar4.f24885f.observe(this, new e(0, new Function1(this) { // from class: com.moengage.sdk.debugger.c
            public final /* synthetic */ MoEDebuggerActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = i6;
                MoEDebuggerActivity moEDebuggerActivity = this.b;
                switch (i7) {
                    case 0:
                        DebuggerStatus debuggerStatus = (DebuggerStatus) obj;
                        int i8 = MoEDebuggerActivity.z;
                        debuggerStatus.getClass();
                        int i9 = d.f24860a[debuggerStatus.ordinal()];
                        ProgressBar progressBar = moEDebuggerActivity.f24853j;
                        if (i9 != 1) {
                            if (i9 != 2) {
                                if (progressBar == null) {
                                    Intrinsics.l("progressBarView");
                                    throw null;
                                }
                                progressBar.setVisibility(8);
                                TextView textView = moEDebuggerActivity.f24854k;
                                if (textView == null) {
                                    Intrinsics.l("errorMessageView");
                                    throw null;
                                }
                                textView.setVisibility(8);
                                LinearLayout linearLayout = moEDebuggerActivity.f24855l;
                                if (linearLayout == null) {
                                    Intrinsics.l("infoSectionView");
                                    throw null;
                                }
                                linearLayout.setVisibility(0);
                                DebuggerStatus debuggerStatus2 = DebuggerStatus.ENABLED;
                                AppCompatButton appCompatButton = moEDebuggerActivity.r;
                                if (debuggerStatus == debuggerStatus2) {
                                    if (appCompatButton == null) {
                                        Intrinsics.l("startDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton.setVisibility(8);
                                    AppCompatButton appCompatButton2 = moEDebuggerActivity.q;
                                    if (appCompatButton2 == null) {
                                        Intrinsics.l("stopDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton2.setVisibility(0);
                                    AppCompatButton appCompatButton3 = moEDebuggerActivity.p;
                                    if (appCompatButton3 == null) {
                                        Intrinsics.l("extendDebuggerTimeView");
                                        throw null;
                                    }
                                    appCompatButton3.setVisibility(0);
                                } else {
                                    if (appCompatButton == null) {
                                        Intrinsics.l("startDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton.setVisibility(0);
                                    AppCompatButton appCompatButton4 = moEDebuggerActivity.q;
                                    if (appCompatButton4 == null) {
                                        Intrinsics.l("stopDebuggerView");
                                        throw null;
                                    }
                                    appCompatButton4.setVisibility(8);
                                    AppCompatButton appCompatButton5 = moEDebuggerActivity.p;
                                    if (appCompatButton5 == null) {
                                        Intrinsics.l("extendDebuggerTimeView");
                                        throw null;
                                    }
                                    appCompatButton5.setVisibility(8);
                                }
                            } else {
                                if (progressBar == null) {
                                    Intrinsics.l("progressBarView");
                                    throw null;
                                }
                                progressBar.setVisibility(8);
                                TextView textView2 = moEDebuggerActivity.f24854k;
                                if (textView2 == null) {
                                    Intrinsics.l("errorMessageView");
                                    throw null;
                                }
                                textView2.setVisibility(0);
                                LinearLayout linearLayout2 = moEDebuggerActivity.f24855l;
                                if (linearLayout2 == null) {
                                    Intrinsics.l("infoSectionView");
                                    throw null;
                                }
                                linearLayout2.setVisibility(8);
                            }
                        } else {
                            if (progressBar == null) {
                                Intrinsics.l("progressBarView");
                                throw null;
                            }
                            progressBar.setVisibility(0);
                            TextView textView3 = moEDebuggerActivity.f24854k;
                            if (textView3 == null) {
                                Intrinsics.l("errorMessageView");
                                throw null;
                            }
                            textView3.setVisibility(8);
                            LinearLayout linearLayout3 = moEDebuggerActivity.f24855l;
                            if (linearLayout3 == null) {
                                Intrinsics.l("infoSectionView");
                                throw null;
                            }
                            linearLayout3.setVisibility(8);
                        }
                        return Unit.f87273a;
                    case 1:
                        String str = (String) obj;
                        TextView textView4 = moEDebuggerActivity.u;
                        if (textView4 != null) {
                            textView4.setText(str);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("deviceIdView");
                        throw null;
                    case 2:
                        String string = (String) obj;
                        TextView textView5 = moEDebuggerActivity.v;
                        if (textView5 == null) {
                            Intrinsics.l("uniqueIdView");
                            throw null;
                        }
                        if (string == null) {
                            string = moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text);
                            string.getClass();
                        }
                        textView5.setText(string);
                        return Unit.f87273a;
                    default:
                        com.moengage.core.internal.model.logging.c cVar = (com.moengage.core.internal.model.logging.c) obj;
                        int i10 = MoEDebuggerActivity.z;
                        boolean z2 = cVar.b;
                        long j2 = cVar.f24348c;
                        TextView textView6 = moEDebuggerActivity.f24856m;
                        if (z2) {
                            if (textView6 == null) {
                                Intrinsics.l("logLevelView");
                                throw null;
                            }
                            textView6.setText((CharSequence) com.moengage.core.internal.logger.h.b.get(Integer.valueOf(cVar.f24347a)));
                            TextView textView7 = moEDebuggerActivity.n;
                            if (textView7 == null) {
                                Intrinsics.l("startTimeView");
                                throw null;
                            }
                            Locale locale = Locale.ENGLISH;
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", locale);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTimeInMillis(j2 - 7200000);
                            String str2 = simpleDateFormat.format(calendar.getTime());
                            str2.getClass();
                            textView7.setText(str2);
                            TextView textView8 = moEDebuggerActivity.o;
                            if (textView8 == null) {
                                Intrinsics.l("endTimeView");
                                throw null;
                            }
                            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", locale);
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.setTimeInMillis(j2);
                            String str3 = simpleDateFormat2.format(calendar2.getTime());
                            str3.getClass();
                            textView8.setText(str3);
                        } else {
                            if (textView6 == null) {
                                Intrinsics.l("logLevelView");
                                throw null;
                            }
                            textView6.setText((CharSequence) com.moengage.core.internal.logger.h.b.get(Integer.valueOf(moEDebuggerActivity.w)));
                            TextView textView9 = moEDebuggerActivity.n;
                            if (textView9 == null) {
                                Intrinsics.l("startTimeView");
                                throw null;
                            }
                            textView9.setText(moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text));
                            TextView textView10 = moEDebuggerActivity.o;
                            if (textView10 == null) {
                                Intrinsics.l("endTimeView");
                                throw null;
                            }
                            textView10.setText(moEDebuggerActivity.getResources().getString(i.moe_debugger_na_text));
                        }
                        return Unit.f87273a;
                }
            }
        }));
    }

    public final void H0(String str, MessageType messageType) {
        int i2 = d.b[messageType.ordinal()];
        if (i2 == 1) {
            Toast.makeText(this, str, 1).show();
            return;
        }
        if (i2 != 2) {
            p.j();
            return;
        }
        TextView textView = this.f24854k;
        if (textView == null) {
            Intrinsics.l("errorMessageView");
            throw null;
        }
        textView.setText(str);
        TextView textView2 = this.f24854k;
        if (textView2 == null) {
            Intrinsics.l("errorMessageView");
            throw null;
        }
        textView2.setVisibility(0);
        ProgressBar progressBar = this.f24853j;
        if (progressBar == null) {
            Intrinsics.l("progressBarView");
            throw null;
        }
        progressBar.setVisibility(8);
        LinearLayout linearLayout = this.f24855l;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        } else {
            Intrinsics.l("infoSectionView");
            throw null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("MoEDebuggerActivity");
        try {
            TraceMachine.enterMethod(null, "MoEDebuggerActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "MoEDebuggerActivity#onCreate", null);
        }
        super.onCreate(bundle);
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new a(this, 2), 7);
            setContentView(g.activity_moe_debugger);
            D0();
            t tVarT = in.swiggy.android.widgetlist.menufooter.di.a.t(getIntent().getExtras());
            if (tVarT == null) {
                com.moengage.firebase.a.q(0, null, null, new a(this, 3), 7);
                String string = getResources().getString(i.moe_debugger_wrong_workspace_id_message);
                string.getClass();
                H0(string, MessageType.EMBEDDED);
                TraceMachine.exitMethod();
                return;
            }
            this.x = tVarT;
            HashMap map = com.moengage.core.internal.logger.h.f24179a;
            Bundle extras = getIntent().getExtras();
            Integer num = (Integer) map.get(extras != null ? extras.getString("logLevel") : null);
            this.w = num != null ? num.intValue() : 5;
            C0();
            E0();
            TraceMachine.exitMethod();
        } catch (Throwable th) {
            if (th instanceof UnsupportedOperationException) {
                String string2 = getResources().getString(i.moe_debugger_wrong_environment);
                string2.getClass();
                H0(string2, MessageType.EMBEDDED);
            }
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new a(this, 4), 4);
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.getClass();
        getMenuInflater().inflate(h.moe_debugger_share_menu, menu);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        try {
            if (menuItem.getItemId() != f.action_share) {
                return super.onOptionsItemSelected(menuItem);
            }
            if (this.x == null) {
                String string = getResources().getString(i.moe_debugger_share_error_text);
                string.getClass();
                H0(string, MessageType.TOAST);
                return true;
            }
            String string2 = getResources().getString(i.moe_debugger_share_subject);
            string2.getClass();
            com.moengage.sdk.debugger.internal.viewmodel.d dVar = this.y;
            if (dVar == null) {
                Intrinsics.l("viewModel");
                throw null;
            }
            DebuggerStatus debuggerStatus = (DebuggerStatus) dVar.f24884e.getValue();
            if (debuggerStatus == null) {
                debuggerStatus = DebuggerStatus.LOADING;
            }
            DebuggerStatus debuggerStatus2 = debuggerStatus;
            TextView textView = this.f24856m;
            if (textView == null) {
                Intrinsics.l("logLevelView");
                throw null;
            }
            String string3 = textView.getText().toString();
            TextView textView2 = this.n;
            if (textView2 == null) {
                Intrinsics.l("startTimeView");
                throw null;
            }
            String string4 = textView2.getText().toString();
            TextView textView3 = this.o;
            if (textView3 == null) {
                Intrinsics.l("endTimeView");
                throw null;
            }
            String string5 = textView3.getText().toString();
            TextView textView4 = this.s;
            if (textView4 == null) {
                Intrinsics.l("workspaceIdView");
                throw null;
            }
            String string6 = textView4.getText().toString();
            TextView textView5 = this.t;
            if (textView5 == null) {
                Intrinsics.l("environmentView");
                throw null;
            }
            String string7 = textView5.getText().toString();
            TextView textView6 = this.u;
            if (textView6 == null) {
                Intrinsics.l("deviceIdView");
                throw null;
            }
            String string8 = textView6.getText().toString();
            TextView textView7 = this.v;
            if (textView7 == null) {
                Intrinsics.l("uniqueIdView");
                throw null;
            }
            String string9 = textView7.getText().toString();
            TimeZone timeZone = TimeZone.getDefault();
            timeZone.getClass();
            in.swiggy.android.widgetlist.menufooter.di.a.R(this, new com.moengage.sdk.debugger.internal.model.a(string2, debuggerStatus2, string3, string4, string5, string6, string7, string8, string9, in.swiggy.android.widgetlist.menufooter.di.a.z(timeZone, System.currentTimeMillis())));
            return true;
        } catch (Throwable th) {
            t tVar = this.x;
            if (tVar != null) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new a(this, 0), 4);
                return super.onOptionsItemSelected(menuItem);
            }
            Intrinsics.l("sdkInstance");
            throw null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
