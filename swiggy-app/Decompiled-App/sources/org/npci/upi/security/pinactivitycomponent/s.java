package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.payu.threedsui.constants.UIConstant;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import org.npci.upi.security.pinactivitycomponent.widget.FormItemView;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public abstract class s extends Fragment implements FormItemView.a, TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected PopupWindow f90718f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected Timer f90720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Handler f90721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected Runnable f90722j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected Context f90724l;
    private g q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Timer f90714a = null;
    protected CountDownTimer b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f90715c = 60000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ArrayList<org.npci.upi.security.pinactivitycomponent.widget.a> f90716d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f90717e = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Timer f90719g = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected long f90723k = 3000;
    private boolean p = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected boolean f90725m = false;
    protected int n = 2;
    protected boolean o = false;

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public abstract void a();

    public void a(t tVar) {
        try {
            if (this.f90717e != -1) {
                FormItemView formItemView = (FormItemView) this.f90716d.get(((FormItemView) this.f90716d.get(d())).isShown() ? d() : this.f90717e);
                if (!this.f90725m) {
                    String strA = this.q.a(CLConstants.SHARED_PREFERENCE_BANK_OTP, "");
                    if (strA.isEmpty()) {
                        return;
                    }
                    this.p = true;
                    this.f90716d.get(d()).setText(strA);
                    formItemView.setText(strA);
                } else {
                    if (formItemView.getSubType().equals(CLConstants.CREDTYPE_AADHAAR) && tVar.a().contains(CLConstants.CREDTYPE_AADHAAR)) {
                        String strA2 = this.q.a(CLConstants.SHARED_PREFERENCE_AADHAAR_OTP, "");
                        if (strA2.isEmpty()) {
                            return;
                        }
                        this.p = true;
                        formItemView.setText(strA2);
                        this.q.b(CLConstants.SHARED_PREFERENCE_AADHAAR_OTP, "");
                        return;
                    }
                    if (!formItemView.getSubType().equals(CLConstants.CREDTYPE_SMS) || this.p) {
                        return;
                    }
                    String strA3 = this.q.a(CLConstants.SHARED_PREFERENCE_BANK_OTP, "");
                    if (strA3.isEmpty()) {
                        return;
                    }
                    this.p = true;
                    formItemView.setText(strA3);
                }
                this.q.b(CLConstants.SHARED_PREFERENCE_BANK_OTP, "");
            }
        } catch (Exception unused) {
        }
    }

    public abstract void b();

    public void b(final FormItemView formItemView) {
        formItemView.a("", null, null, 0, false, false);
        formItemView.a((Drawable) null, false);
        this.b = new CountDownTimer(this.f90715c, 1000L) { // from class: org.npci.upi.security.pinactivitycomponent.s.5
            @Override // android.os.CountDownTimer
            public void onFinish() {
                s.this.a(Boolean.TRUE);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                String string;
                long j3 = j2 / 1000;
                long j4 = j3 - 15;
                FormItemView formItemView2 = formItemView;
                if (j3 > 15) {
                    string = Long.toString(j4) + "s";
                } else {
                    string = s.this.getString(R.string.waiting_for_otp);
                }
                formItemView2.a(string, null, true, false);
            }
        }.start();
        formItemView.a(false);
    }

    public Boolean c() {
        return Boolean.valueOf(((GetCredential) this.f90724l).getCredBlockBuilder().k());
    }

    public int d() {
        boolean z = this.f90725m;
        int i2 = this.f90717e;
        return z ? i2 - 1 : i2;
    }

    public void e() {
        this.p = false;
        this.n = ((GetCredential) this.f90724l).getCredBlockBuilder().m();
        this.o = ((GetCredential) this.f90724l).getCredBlockBuilder().l();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f90724l = context;
        this.q = new g(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Runnable runnable;
        super.onDestroy();
        a(this.f90714a);
        a(this.f90719g);
        a(this.b);
        a(this.f90720h);
        Handler handler = this.f90721i;
        if (handler != null && (runnable = this.f90722j) != null) {
            handler.removeCallbacks(runnable);
        }
        PopupWindow popupWindow = this.f90718f;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getActivity() instanceof GetCredential) {
            ((GetCredential) getActivity()).setCurrentFragment(this);
            this.n = ((GetCredential) getActivity()).getCredBlockBuilder().m();
            this.o = ((GetCredential) getActivity()).getCredBlockBuilder().l();
        }
    }

    public FormItemView a(String str, int i2, int i3, String str2, Boolean bool, String str3) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        FormItemView formItemView = new FormItemView(getActivity(), this.f90724l);
        formItemView.setActionBarPositionTop(true);
        layoutParams.width = -2;
        formItemView.getFormInputView().setCharSize(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        formItemView.getFormInputView().setSpace(a(15.0f));
        formItemView.getFormInputView().setFontSize(a(24.0f));
        formItemView.getFormInputView().setMargin(new int[]{80, a(25.0f), 80, 0});
        formItemView.getFormInputView().setLineStrokeCentered(true);
        formItemView.getFormInputView().setLineStrokeSelected(a(2.0f));
        formItemView.getFormInputView().setColorStates(androidx.compose.ui.graphics.b.b(getActivity(), R.color.form_item_input_colors_transparent));
        formItemView.setLayoutParams(layoutParams);
        formItemView.setInputLength(i3);
        formItemView.setFormItemListener(this);
        formItemView.setTitle(str);
        formItemView.setFormItemTag(i2);
        formItemView.setSubtype(str3);
        formItemView.setEducationalText(str2);
        if (((GetCredential) this.f90724l).getCredBlockBuilder().j()) {
            formItemView.setForgotUpi(bool);
            return formItemView;
        }
        formItemView.setForgotUpi(Boolean.FALSE);
        return formItemView;
    }

    public void b(t tVar) {
        a(tVar);
    }

    public void a(final int i2) {
        if (getActivity() != null && (getActivity() instanceof GetCredential)) {
            ((GetCredential) getActivity()).setNumDigitsOfOTP(i2);
        }
        final u uVar = new u(getActivity());
        Timer timer = new Timer();
        this.f90714a = timer;
        timer.scheduleAtFixedRate(new TimerTask() { // from class: org.npci.upi.security.pinactivitycomponent.s.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f90726a = System.currentTimeMillis() - 45000;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() throws Throwable {
                final t tVarA = uVar.a(i2, this.f90726a - 10000);
                if (tVarA != null) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.npci.upi.security.pinactivitycomponent.s.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            s.this.a(tVarA);
                        }
                    });
                }
                this.f90726a = System.currentTimeMillis();
            }
        }, 100L, UIConstant.DOUBLE_CLICK_TIME_INTERVAL);
    }

    public boolean b(org.npci.upi.security.pinactivitycomponent.widget.a aVar) {
        if (aVar instanceof FormItemView) {
            return ((FormItemView) aVar).getSubtype().equals(CLConstants.CREDTYPE_AADHAAR);
        }
        return false;
    }

    public void a(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            try {
                countDownTimer.cancel();
            } catch (Exception e2) {
                q.a("NPCIFragment", e2);
            }
        }
    }

    public void a(View view, String str) {
        PopupWindow popupWindow = this.f90718f;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        final View viewFindViewById = getActivity().findViewById(R.id.popupView);
        viewFindViewById.setVisibility(0);
        viewFindViewById.setAnimation(AnimationUtils.loadAnimation(getF30397e(), R.anim.npci_slide_in_top));
        ((TextView) viewFindViewById.findViewById(R.id.popup_text)).setText(str);
        viewFindViewById.findViewById(R.id.popup_button).setOnClickListener(new View.OnClickListener() { // from class: org.npci.upi.security.pinactivitycomponent.s.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                viewFindViewById.setVisibility(8);
            }
        });
        this.f90720h = new Timer();
        this.f90721i = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() { // from class: org.npci.upi.security.pinactivitycomponent.s.3
            @Override // java.lang.Runnable
            public void run() {
                viewFindViewById.setVisibility(8);
            }
        };
        this.f90722j = runnable;
        this.f90721i.postDelayed(runnable, this.f90723k);
    }

    public void a(Boolean bool) {
        if ((!((GetCredential) this.f90724l).getCredBlockBuilder().l() || this.p) && !bool.booleanValue()) {
            a((FormItemView) this.f90716d.get(d()));
        } else {
            getActivity().runOnUiThread(new Runnable() { // from class: org.npci.upi.security.pinactivitycomponent.s.4
                private void a(final FormItemView formItemView) {
                    formItemView.a(false);
                    s sVar = s.this;
                    if (sVar.n <= 0) {
                        sVar.a(formItemView);
                    } else {
                        formItemView.a(s.this.getString(formItemView.getSubtype().equals(CLConstants.CREDTYPE_AADHAAR) ? R.string.action_resend_aadhaar_otp : R.string.action_resend_bank_otp), s.this.getActivity().getDrawable(R.drawable.ic_action_reload), new View.OnClickListener() { // from class: org.npci.upi.security.pinactivitycomponent.s.4.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                formItemView.getFormInputView().setText("");
                                s sVar2 = s.this;
                                sVar2.n--;
                                sVar2.b(formItemView);
                                Bundle bundle = new Bundle();
                                bundle.putString("action", CLConstants.OUTPUT_ACTION_TRIGGEROTP);
                                ((GetCredential) s.this.f90724l).getCredBlockBuilder().g().c().send(formItemView.getSubtype().equals(CLConstants.CREDTYPE_AADHAAR) ? 4 : 2, bundle);
                            }
                        }, 0, true, true);
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    ArrayList<org.npci.upi.security.pinactivitycomponent.widget.a> arrayList;
                    int iD;
                    s sVar = s.this;
                    if (sVar.f90717e == -1 || !(sVar.f90716d.get(sVar.d()) instanceof FormItemView)) {
                        return;
                    }
                    s sVar2 = s.this;
                    boolean zIsShown = ((FormItemView) sVar2.f90716d.get(sVar2.d())).isShown();
                    s sVar3 = s.this;
                    if (zIsShown) {
                        arrayList = sVar3.f90716d;
                        iD = sVar3.d();
                    } else {
                        arrayList = sVar3.f90716d;
                        iD = sVar3.f90717e;
                    }
                    FormItemView formItemView = (FormItemView) arrayList.get(iD);
                    if (((GetCredential) s.this.f90724l).getCredBlockBuilder().l()) {
                        a(formItemView);
                    } else {
                        s.this.a(formItemView);
                    }
                }
            });
        }
    }

    public void a(Timer timer) {
        if (timer != null) {
            try {
                timer.cancel();
            } catch (Exception e2) {
                q.a("NPCIFragment", e2);
            }
        }
    }

    public int a(float f2) {
        return (int) (f2 * (getResources().getDisplayMetrics().densityDpi / 160));
    }

    public void a(FormItemView formItemView) {
        formItemView.a(getString(formItemView.getSubtype().equals(CLConstants.CREDTYPE_AADHAAR) ? R.string.aadhaar_otp_limit_info : R.string.bank_otp_limit_info), null, true, false);
    }

    public boolean a(org.npci.upi.security.pinactivitycomponent.widget.a aVar) {
        if (aVar instanceof FormItemView) {
            return ((FormItemView) aVar).getSubtype().equals(CLConstants.CREDTYPE_SMS);
        }
        return false;
    }
}
