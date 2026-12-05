package com.afollestad.materialdialogs.internal.button;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.b;
import com.afollestad.materialdialogs.internal.list.DialogRecyclerView;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import com.wibmo.threeds2.sdk.ui.k;
import com.wibmo.threeds2.sdk.ui.m;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13916a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13917c;

    public a(m mVar, ChallengeNativeActivity challengeNativeActivity) {
        this.f13916a = 2;
        this.f13917c = mVar;
        this.b = challengeNativeActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f13916a;
        Object obj = this.b;
        Object obj2 = this.f13917c;
        switch (i2) {
            case 0:
                b dialog = ((DialogActionButtonLayout) obj).getDialog();
                WhichButton whichButton = (WhichButton) obj2;
                dialog.getClass();
                whichButton.getClass();
                int i3 = com.afollestad.materialdialogs.a.f13892a[whichButton.ordinal()];
                if (i3 == 1) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.O(dialog.f13899h, dialog);
                    DialogRecyclerView recyclerView = dialog.f13897f.getContentLayout().getRecyclerView();
                    if (recyclerView != null) {
                        recyclerView.getAdapter();
                    }
                } else if (i3 == 2) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.O(dialog.f13900i, dialog);
                } else if (i3 == 3) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.O(dialog.f13901j, dialog);
                }
                if (dialog.b) {
                    dialog.dismiss();
                }
                break;
            case 1:
                try {
                    ((Context) obj).startActivity((Intent) obj2);
                } catch (ActivityNotFoundException e2) {
                    LogInstrumentation.e("DeferredLifecycleHelper", "Failed to start resolution intent", e2);
                    return;
                }
                break;
            default:
                m mVar = (m) obj2;
                k kVar = mVar.y;
                if (kVar != null) {
                    kVar.cancel();
                }
                mVar.n.setEnabled(true);
                mVar.c((ChallengeNativeActivity) obj);
                mVar.f27260d.setVisibility(8);
                mVar.f27267k.setVisibility(0);
                mVar.p.setVisibility(8);
                mVar.f27268l.setText("Submit OTP");
                break;
        }
    }

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f13916a = i2;
        this.b = obj;
        this.f13917c = obj2;
    }
}
