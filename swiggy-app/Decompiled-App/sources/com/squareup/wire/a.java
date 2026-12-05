package com.squareup.wire;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.VibratorManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.x;
import androidx.work.n;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.r;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.e;
import com.google.mlkit.genai.common.GenAiException;
import in.juspay.hyperqr.QRCodeAnalyzer;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.tejas.oldapi.d;
import io.reactivex.functions.b;
import io.reactivex.functions.c;
import java.io.IOException;
import java.util.HashMap;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements e, d, in.swiggy.android.commonsui.exoplayerpool.a, b, c, com.google.android.gms.maps.e, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25436a;

    public /* synthetic */ a(int i2) {
        this.f25436a = i2;
    }

    public static /* bridge */ /* synthetic */ VibratorManager c(Object obj) {
        return (VibratorManager) obj;
    }

    public static /* synthetic */ void e(String str, long j2, Object obj, long j3) throws IOException {
        throw new IOException(str + j2 + obj + j3);
    }

    public static /* bridge */ /* synthetic */ boolean f(Object obj) {
        return obj instanceof VibratorManager;
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.a
    public r a(Context context) {
        context.getClass();
        return new q(context).a();
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        switch (this.f25436a) {
            case 9:
                break;
            case 10:
                break;
            case 11:
            case 12:
            default:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        ((Throwable) obj).getClass();
        return new n();
    }

    @Override // com.google.android.gms.maps.e
    public void b(LatLng latLng) {
        latLng.getClass();
    }

    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        HashMap map = m.C3;
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        int i2;
        int i3;
        int iMax;
        switch (this.f25436a) {
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                String str = SingleStepCustomizationFragment.i2;
                view.getClass();
                Context context = view.getContext();
                if (context != null && (i2 = k2Var.f9964a.g(2).f9753d) > 0 && view.findViewWithTag("nav_bar_scrim") == null) {
                    View view2 = new View(context);
                    view2.setTag("nav_bar_scrim");
                    view2.setBackgroundColor(-16777216);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, i2);
                    layoutParams.gravity = 80;
                    view2.setLayoutParams(layoutParams);
                    ((ViewGroup) view).addView(view2);
                }
                break;
            case 28:
                String str2 = V2CustomizationHalfFragment.i2;
                view.getClass();
                Context context2 = view.getContext();
                if (context2 != null && (i3 = k2Var.f9964a.g(2).f9753d) > 0 && view.findViewWithTag("nav_bar_scrim") == null) {
                    View view3 = new View(context2);
                    view3.setTag("nav_bar_scrim");
                    view3.setBackgroundColor(-16777216);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, i3);
                    layoutParams2.gravity = 80;
                    view3.setLayoutParams(layoutParams2);
                    ((ViewGroup) view).addView(view3);
                }
                break;
            default:
                view.getClass();
                h2 h2Var = k2Var.f9964a;
                CardView cardView = (CardView) view;
                if (Build.VERSION.SDK_INT <= 29) {
                    Context context3 = cardView.getContext();
                    context3.getClass();
                    Resources resources = context3.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    iMax = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                } else {
                    androidx.core.graphics.c cVarG = h2Var.g(519);
                    iMax = Math.max(cVarG.f9753d, com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128).f9753d);
                }
                cardView.b(cardView.getContentPaddingLeft(), cardView.getContentPaddingTop(), cardView.getContentPaddingRight(), iMax);
                break;
        }
        return k2Var;
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        switch (this.f25436a) {
            case 3:
                QRCodeAnalyzer.analyze$lambda$1(exc);
                break;
            default:
                w.e("SwiggyAppUpdateManagerV2", "completeUpdate() failed\n" + exc);
                break;
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f25436a = i2;
    }
}
