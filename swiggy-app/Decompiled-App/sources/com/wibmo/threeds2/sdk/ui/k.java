package com.wibmo.threeds2.sdk.ui;

import android.os.CountDownTimer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.expirytimer.ui.ExpiryTimerView;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.scenes.CountDownTimerComponent;
import in.swiggy.dls.componentkit.scenes.DLSTextSwitcher;
import in.swiggy.dls.do_component_kit.databinding.y0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27255a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27256c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, ChallengeNativeActivity challengeNativeActivity) {
        super(10000L, 1000L);
        this.f27255a = 0;
        this.f27256c = mVar;
        this.b = challengeNativeActivity;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() throws Exception {
        int i2 = this.f27255a;
        int i3 = 0;
        Object obj = this.b;
        Object obj2 = this.f27256c;
        switch (i2) {
            case 0:
                m mVar = (m) obj2;
                mVar.n.setEnabled(true);
                mVar.c((ChallengeNativeActivity) obj);
                mVar.f27268l.setText("Submit OTP");
                mVar.f27267k.setVisibility(0);
                mVar.p.setVisibility(8);
                mVar.f27263g.setVisibility(8);
                return;
            case 1:
                Function0 function0 = ((ExpiryTimerDataModel) obj2).f79609g;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 2:
                CountDownTimerComponent countDownTimerComponent = (CountDownTimerComponent) obj;
                countDownTimerComponent.f81942f = false;
                countDownTimerComponent.setTimerToZero((in.swiggy.dls.componentkit.scenes.datamodel.f) obj2);
                return;
            default:
                in.swiggy.dls.do_component_kit.utils.f fVar = (in.swiggy.dls.do_component_kit.utils.f) obj;
                y0 y0Var = fVar.u;
                in.swiggy.dls.common_component_kit.model.t tVar = ((in.swiggy.dls.do_component_kit.offerwidget.model.l) obj2).f83032a;
                in.swiggy.android.web.intentChooser.a aVar = (in.swiggy.android.web.intentChooser.a) fVar.y.f51434e;
                int size = ((List) aVar.b).size();
                List list = (List) aVar.b;
                if (size > 2) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            a0.p();
                            throw null;
                        }
                        if (i3 != 2) {
                            arrayList.add(obj3);
                        }
                        i3 = i4;
                    }
                    list = arrayList;
                }
                aVar.b = list;
                ((in.swiggy.dls.componentkit.orderitemcard.ui.c) aVar.f68555c).invoke(list);
                in.swiggy.dls.do_component_kit.offerwidget.model.a aVarQ = in.swiggy.android.web.intentChooser.a.q(tVar);
                fVar.Q(aVarQ.f82951d);
                String str = aVarQ.f82949a;
                if (str != null) {
                    DlsTextView dlsTextView = y0Var.x;
                    dlsTextView.setText(str);
                    TextColor textColor = aVarQ.b;
                    if (textColor != null) {
                        dlsTextView.setTextColor(textColor);
                    }
                    TextStyleV2 textStyleV2 = aVarQ.f82950c;
                    if (textStyleV2 != null) {
                        dlsTextView.setTextStyleV2(textStyleV2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j2) {
        String strN;
        int i2 = this.f27255a;
        Object obj = this.f27256c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                mVar.f27268l.setText("Auto - Reading OTP");
                long j3 = j2 / 1000;
                mVar.z = Long.valueOf(j3);
                mVar.f27269m.setText("Waiting(" + j3 + "S) - Tap to enter otp");
                break;
            case 1:
                long j4 = j2 / 1000;
                long j5 = j4 / 86400;
                long j6 = (j4 % 86400) / 3600;
                long j7 = (j4 % 3600) / 60;
                long j8 = j4 % 60;
                DlsTextView dlsTextView = ((ExpiryTimerView) obj2).b.x;
                if (j5 >= 2) {
                    strN = j5 + " days";
                } else {
                    strN = j5 == 1 ? "1 day" : com.airbnb.lottie.compose.a.n(DoCkViewUtilsKt.sanitizeValue(j6), ":", DoCkViewUtilsKt.sanitizeValue(j7), ":", DoCkViewUtilsKt.sanitizeValue(j8));
                }
                dlsTextView.setText(strN);
                break;
            case 2:
                in.swiggy.dls.componentkit.scenes.datamodel.c cVar = ((in.swiggy.dls.componentkit.scenes.datamodel.f) obj).f81966d;
                long j9 = j2 / 1000;
                long j10 = j9 / 86400;
                long j11 = (j9 % 86400) / 3600;
                long j12 = (j9 % 3600) / 60;
                long j13 = j9 % 60;
                CountDownTimerComponent countDownTimerComponent = (CountDownTimerComponent) obj2;
                in.swiggy.android.food.databinding.t tVar = countDownTimerComponent.f81938a;
                CountDownTimerComponent.d(tVar != null ? (DLSTextSwitcher) ((in.swiggy.android.dls.databinding.h) tVar.f50788e).f44996e : null, (int) (j10 / 10), cVar.b.f81961a.f81951a);
                in.swiggy.android.food.databinding.t tVar2 = countDownTimerComponent.f81938a;
                CountDownTimerComponent.d(tVar2 != null ? (DLSTextSwitcher) ((in.swiggy.android.dls.databinding.h) tVar2.f50788e).f44994c : null, (int) (j10 % 10), cVar.b.f81961a.f81951a);
                in.swiggy.android.food.databinding.t tVar3 = countDownTimerComponent.f81938a;
                CountDownTimerComponent.d(tVar3 != null ? (DLSTextSwitcher) ((in.swiggy.android.dls.databinding.h) tVar3.f50789f).f44996e : null, (int) (j11 / 10), cVar.b.b.f81951a);
                in.swiggy.android.food.databinding.t tVar4 = countDownTimerComponent.f81938a;
                CountDownTimerComponent.d(tVar4 != null ? (DLSTextSwitcher) ((in.swiggy.android.dls.databinding.h) tVar4.f50789f).f44994c : null, (int) (j11 % 10), cVar.b.b.f81951a);
                in.swiggy.android.food.databinding.t tVar5 = countDownTimerComponent.f81938a;
                CountDownTimerComponent.d(tVar5 != null ? (DLSTextSwitcher) ((in.swiggy.android.dls.databinding.h) tVar5.f50790g).f44996e : null, (int) (j12 / 10), cVar.b.f81962c.f81951a);
                in.swiggy.android.food.databinding.t tVar6 = countDownTimerComponent.f81938a;
                CountDownTimerComponent.d(tVar6 != null ? (DLSTextSwitcher) ((in.swiggy.android.dls.databinding.h) tVar6.f50790g).f44994c : null, (int) (j12 % 10), cVar.b.f81962c.f81951a);
                in.swiggy.android.food.databinding.t tVar7 = countDownTimerComponent.f81938a;
                CountDownTimerComponent.d(tVar7 != null ? (DLSTextSwitcher) ((in.swiggy.android.dls.databinding.h) tVar7.f50791h).f44996e : null, (int) (j13 / 10), cVar.b.f81963d.f81951a);
                in.swiggy.android.food.databinding.t tVar8 = countDownTimerComponent.f81938a;
                CountDownTimerComponent.d(tVar8 != null ? (DLSTextSwitcher) ((in.swiggy.android.dls.databinding.h) tVar8.f50791h).f44994c : null, (int) (j13 % 10), cVar.b.f81963d.f81951a);
                break;
            default:
                in.swiggy.dls.do_component_kit.utils.f fVar = (in.swiggy.dls.do_component_kit.utils.f) obj2;
                in.swiggy.dls.do_component_kit.offerwidget.model.l lVar = (in.swiggy.dls.do_component_kit.offerwidget.model.l) obj;
                y0 y0Var = fVar.u;
                in.swiggy.dls.common_component_kit.model.t tVar9 = lVar.f83032a;
                fVar.Q(lVar.f83035e.b);
                in.swiggy.dls.common_component_kit.model.s sVar = tVar9.f79686d;
                TextColor textColor = sVar.f79683a.b;
                if (textColor != null) {
                    y0Var.x.setTextColor(textColor);
                }
                TextStyleV2 textStyleV2 = sVar.f79683a.f79602c;
                if (textStyleV2 != null) {
                    y0Var.x.setTextStyleV2(textStyleV2);
                }
                DlsTextView dlsTextView2 = y0Var.x;
                ((in.swiggy.android.web.intentChooser.a) fVar.y.f51434e).getClass();
                long j14 = j2 / 1000;
                dlsTextView2.setText(in.swiggy.android.menupage.fragment.g.m(j14 / 3600, (j14 % 3600) / 60, j14 % 60, tVar9.f79685c));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(long j2, Object obj, Object obj2, int i2) {
        super(j2, 1000L);
        this.f27255a = i2;
        this.b = obj;
        this.f27256c = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j2, ExpiryTimerView expiryTimerView, ExpiryTimerDataModel expiryTimerDataModel) {
        super(j2, 1000L);
        this.f27255a = 1;
        this.b = expiryTimerView;
        this.f27256c = expiryTimerDataModel;
    }
}
