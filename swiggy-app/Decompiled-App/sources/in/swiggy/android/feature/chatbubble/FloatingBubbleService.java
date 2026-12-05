package in.swiggy.android.feature.chatbubble;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.IBinder;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.appevents.internal.e;
import com.google.android.play.core.splitinstall.l;
import dagger.android.DaggerService;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commonapp.databinding.l1;
import in.swiggy.android.commonapp.databinding.r;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.services.ChatBubbleService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/feature/chatbubble/FloatingBubbleService;", "Ldagger/android/DaggerService;", "com/facebook/appevents/internal/e", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class FloatingBubbleService extends DaggerService {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static WindowManager f47837l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static View f47838m;
    public static r n;
    public static int o;
    public static final int p = Resources.getSystem().getDisplayMetrics().widthPixels;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f47839a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LayoutInflater f47841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Point f47842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l1 f47843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f47844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f47845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WindowManager.LayoutParams f47846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WindowManager.LayoutParams f47847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commonsFeature.floatingbubble.b f47848k;

    public final Context a() {
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        return applicationContext;
    }

    public final void b() {
        if (f47838m != null) {
            try {
                k kVar = Result.b;
                View view = f47838m;
                if (view == null) {
                    Intrinsics.l("bubbleView");
                    throw null;
                }
                if (view.getWindowToken() != null) {
                    WindowManager windowManager = f47837l;
                    if (windowManager == null) {
                        Intrinsics.l("windowManager");
                        throw null;
                    }
                    View view2 = f47838m;
                    if (view2 == null) {
                        Intrinsics.l("bubbleView");
                        throw null;
                    }
                    windowManager.removeView(view2);
                }
                View view3 = this.f47844g;
                if (view3 == null || view3.getWindowToken() == null) {
                    return;
                }
                WindowManager windowManager2 = f47837l;
                if (windowManager2 == null) {
                    Intrinsics.l("windowManager");
                    throw null;
                }
                View view4 = this.f47844g;
                if (view4 != null) {
                    windowManager2.removeView(view4);
                } else {
                    Intrinsics.l("removeBubbleView");
                    throw null;
                }
            } catch (Throwable th) {
                k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
    }

    public final void c() {
        Point point = this.f47842e;
        in.swiggy.android.commonsFeature.floatingbubble.b bVar = this.f47848k;
        if (bVar == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        if (bVar.d() == 0 || in.swiggy.android.feature.chatbubble.v2.manager.b.f47915m) {
            return;
        }
        b bVar2 = new b();
        int i2 = point.x;
        bVar2.g(new c(this, 0));
        View view = f47838m;
        if (view == null) {
            Intrinsics.l("bubbleView");
            throw null;
        }
        bVar2.a(view);
        WindowManager windowManager = f47837l;
        if (windowManager == null) {
            Intrinsics.l("windowManager");
            throw null;
        }
        bVar2.k(windowManager);
        View view2 = this.f47844g;
        if (view2 == null) {
            Intrinsics.l("removeBubbleView");
            throw null;
        }
        bVar2.h(view2);
        in.swiggy.android.commonsFeature.floatingbubble.b bVar3 = this.f47848k;
        if (bVar3 == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        bVar2.d(bVar3);
        bVar2.e(a());
        in.swiggy.android.analytics.interfaces.a aVar = this.f47839a;
        if (aVar == null) {
            Intrinsics.l("mEventHandler");
            throw null;
        }
        bVar2.f(aVar);
        String str = this.b;
        if (str == null) {
            Intrinsics.l("redirectionUrl");
            throw null;
        }
        bVar2.j(str);
        String str2 = this.f47840c;
        if (str2 == null) {
            Intrinsics.l("chatId");
            throw null;
        }
        bVar2.c(str2);
        bVar2.i(o);
        d dVarB = bVar2.b();
        View view3 = f47838m;
        if (view3 != null) {
            view3.setOnTouchListener(dVarB);
        } else {
            Intrinsics.l("bubbleView");
            throw null;
        }
    }

    public final void d() {
        ChatBubbleService chatBubbleService = (ChatBubbleService) this;
        in.swiggy.android.commonsFeature.floatingbubble.a aVar = new in.swiggy.android.commonsFeature.floatingbubble.a();
        aVar.e(chatBubbleService.r);
        aVar.d(chatBubbleService.q);
        aVar.b(chatBubbleService.t);
        aVar.c(chatBubbleService.s);
        Context applicationContext = chatBubbleService.getApplicationContext();
        applicationContext.getClass();
        aVar.f(applicationContext);
        in.swiggy.android.analytics.interfaces.a aVar2 = chatBubbleService.x;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        aVar.g(aVar2);
        aVar.h(chatBubbleService.v);
        in.swiggy.android.commonsFeature.floatingbubble.b bVarA = aVar.a();
        this.f47848k = bVarA;
        if (bVarA.d() == 0 || in.swiggy.android.feature.chatbubble.v2.manager.b.f47915m) {
            return;
        }
        l1 l1Var = this.f47843f;
        if (l1Var == null) {
            Intrinsics.l("removeBubbleBinding");
            throw null;
        }
        l1Var.w.getClass();
        r rVar = n;
        if (rVar == null) {
            Intrinsics.l("bubbleViewBinding");
            throw null;
        }
        ImageView imageView = rVar.y;
        imageView.getClass();
        this.f47845h = imageView;
        r rVar2 = n;
        if (rVar2 == null) {
            Intrinsics.l("bubbleViewBinding");
            throw null;
        }
        DlsTextView dlsTextView = rVar2.w;
        in.swiggy.android.commonsFeature.floatingbubble.b bVar = this.f47848k;
        if (bVar == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        dlsTextView.setText(String.valueOf(bVar.c()));
        r rVar3 = n;
        if (rVar3 == null) {
            Intrinsics.l("bubbleViewBinding");
            throw null;
        }
        ConstraintLayout constraintLayout = rVar3.x;
        constraintLayout.getClass();
        in.swiggy.android.commonsFeature.floatingbubble.b bVar2 = this.f47848k;
        if (bVar2 == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        if (bVar2.c() > 0) {
            constraintLayout.setVisibility(0);
        }
        int i2 = Build.VERSION.SDK_INT;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i2 >= 26 ? 2038 : 2002, 262664, -3);
        this.f47847j = layoutParams;
        layoutParams.gravity = 8388659;
        layoutParams.width = p;
        layoutParams.height = Math.round(160.0f * (getResources().getDisplayMetrics().densityDpi / 160));
        WindowManager.LayoutParams layoutParams2 = this.f47847j;
        if (layoutParams2 == null) {
            Intrinsics.l("removeBubbleParams");
            throw null;
        }
        Point point = this.f47842e;
        layoutParams2.x = point.x - layoutParams2.width;
        layoutParams2.y = point.y - layoutParams2.height;
        View view = this.f47844g;
        if (view == null) {
            Intrinsics.l("removeBubbleView");
            throw null;
        }
        view.setVisibility(8);
        View view2 = this.f47844g;
        if (view2 == null) {
            Intrinsics.l("removeBubbleView");
            throw null;
        }
        if (view2.getWindowToken() == null) {
            WindowManager windowManager = f47837l;
            if (windowManager == null) {
                Intrinsics.l("windowManager");
                throw null;
            }
            View view3 = this.f47844g;
            if (view3 == null) {
                Intrinsics.l("removeBubbleView");
                throw null;
            }
            WindowManager.LayoutParams layoutParams3 = this.f47847j;
            if (layoutParams3 == null) {
                Intrinsics.l("removeBubbleParams");
                throw null;
            }
            windowManager.addView(view3, layoutParams3);
        }
        WindowManager windowManager2 = f47837l;
        if (windowManager2 == null) {
            Intrinsics.l("windowManager");
            throw null;
        }
        Display defaultDisplay = windowManager2.getDefaultDisplay();
        defaultDisplay.getClass();
        Point point2 = new Point();
        defaultDisplay.getSize(point2);
        int i3 = point2.x;
        int i4 = point2.y;
        if (i3 < in.swiggy.android.feature.logout.a.F(a()).getInt("X_POS", 0) || i4 < in.swiggy.android.feature.logout.a.F(a()).getInt("Y_POS", 50) || in.swiggy.android.feature.logout.a.F(a()).getInt("Y_POS", 50) < 0 || in.swiggy.android.feature.logout.a.F(a()).getInt("X_POS", 0) < 0) {
            SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(a());
            sharedPreferencesF.getClass();
            e.P(sharedPreferencesF, "X_POS", 0);
            SharedPreferences sharedPreferencesF2 = in.swiggy.android.feature.logout.a.F(a());
            sharedPreferencesF2.getClass();
            e.P(sharedPreferencesF2, "Y_POS", 50);
        }
        WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(-2, -2, i2 >= 26 ? 2038 : 2002, 262664, -3);
        this.f47846i = layoutParams4;
        layoutParams4.gravity = 8388659;
        layoutParams4.width = -2;
        layoutParams4.height = -2;
        layoutParams4.x = in.swiggy.android.feature.logout.a.F(a()).getInt("X_POS", 0);
        WindowManager.LayoutParams layoutParams5 = this.f47846i;
        if (layoutParams5 == null) {
            Intrinsics.l("bubbleParams");
            throw null;
        }
        layoutParams5.y = in.swiggy.android.feature.logout.a.F(a()).getInt("Y_POS", 50);
        View view4 = f47838m;
        if (view4 == null) {
            Intrinsics.l("bubbleView");
            throw null;
        }
        if (view4.getWindowToken() == null) {
            WindowManager windowManager3 = f47837l;
            if (windowManager3 == null) {
                Intrinsics.l("windowManager");
                throw null;
            }
            View view5 = f47838m;
            if (view5 == null) {
                Intrinsics.l("bubbleView");
                throw null;
            }
            WindowManager.LayoutParams layoutParams6 = this.f47846i;
            if (layoutParams6 == null) {
                Intrinsics.l("bubbleParams");
                throw null;
            }
            windowManager3.addView(view5, layoutParams6);
        }
        in.swiggy.android.commonsFeature.floatingbubble.b bVar3 = this.f47848k;
        if (bVar3 == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        this.f47839a = bVar3.e();
        in.swiggy.android.commonsFeature.floatingbubble.b bVar4 = this.f47848k;
        if (bVar4 == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        this.b = bVar4.f();
        in.swiggy.android.commonsFeature.floatingbubble.b bVar5 = this.f47848k;
        if (bVar5 == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        this.f47840c = String.valueOf(bVar5.a());
        in.swiggy.android.commonsFeature.floatingbubble.b bVar6 = this.f47848k;
        if (bVar6 == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        o = bVar6.d();
        ImageView imageView2 = this.f47845h;
        if (imageView2 == null) {
            Intrinsics.l("imageDP");
            throw null;
        }
        in.swiggy.android.commonsFeature.floatingbubble.b bVar7 = this.f47848k;
        if (bVar7 != null) {
            l.H(imageView2, bVar7.b(), h.delivery_boy_placeholder, BucketKey$BucketKeyValue.AGGRESSIVE);
        } else {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
    }

    public final void e() {
        Object systemService = getSystemService("layout_inflater");
        systemService.getClass();
        this.f47841d = (LayoutInflater) systemService;
        WindowManager windowManager = f47837l;
        if (windowManager == null) {
            Intrinsics.l("windowManager");
            throw null;
        }
        windowManager.getDefaultDisplay().getSize(this.f47842e);
        LayoutInflater layoutInflater = this.f47841d;
        if (layoutInflater == null) {
            Intrinsics.l("inflater");
            throw null;
        }
        z zVarD = androidx.databinding.h.d(layoutInflater, i.bubble_chat_layout, null, false, null);
        zVarD.getClass();
        r rVar = (r) zVarD;
        n = rVar;
        if (rVar == null) {
            Intrinsics.l("bubbleViewBinding");
            throw null;
        }
        View view = rVar.f10142e;
        view.getClass();
        f47838m = view;
        LayoutInflater layoutInflater2 = this.f47841d;
        if (layoutInflater2 == null) {
            Intrinsics.l("inflater");
            throw null;
        }
        z zVarD2 = androidx.databinding.h.d(layoutInflater2, i.floating_remove_bubble_view, null, false, null);
        zVarD2.getClass();
        l1 l1Var = (l1) zVarD2;
        this.f47843f = l1Var;
        if (l1Var == null) {
            Intrinsics.l("removeBubbleBinding");
            throw null;
        }
        View view2 = l1Var.f10142e;
        view2.getClass();
        this.f47844g = view2;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        return null;
    }

    @Override // dagger.android.DaggerService, android.app.Service
    public void onCreate() {
        super.onCreate();
        Object systemService = getSystemService("window");
        systemService.getClass();
        f47837l = (WindowManager) systemService;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        b();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        try {
            b();
            e();
            d();
            c();
        } catch (Exception e2) {
            w.l("FloatingBubbleService", e2);
        }
        return super.onStartCommand(intent, i2, 1);
    }
}
