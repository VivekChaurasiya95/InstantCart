package in.swiggy.android.feature.chatbubble.v2;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleService;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.g;
import androidx.savedstate.h;
import in.swiggy.android.commonapp.databinding.m1;
import in.swiggy.android.commonapp.l;
import in.swiggy.android.dochatbot.viewmodels.f;
import in.swiggy.android.feature.chatbubble.v2.models.SoundType;
import in.swiggy.android.services.ChatBubbleServiceV2;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/feature/chatbubble/v2/FloatingBubbleServiceV2;", "Landroidx/lifecycle/LifecycleService;", "Landroidx/savedstate/h;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class FloatingBubbleServiceV2 extends LifecycleService implements h {
    public static final /* synthetic */ int o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WindowManager f47872a;
    public LayoutInflater b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m1 f47873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ComposeView f47874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f47875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WindowManager.LayoutParams f47876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WindowManager.LayoutParams f47877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f47878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Point f47879i = new Point();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f47880j = LazyKt.lazy(new f(24));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f47881k = new g(new androidx.savedstate.internal.a(this, new androidx.compose.foundation.relocation.b(this, 19)));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f47882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f47883m;
    public final h1 n;

    public FloatingBubbleServiceV2() {
        q0 q0VarA = i.a(null);
        this.f47882l = q0VarA;
        this.f47883m = i.d(q0VarA);
        this.n = t.p(null);
    }

    public final Context a() {
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        return applicationContext;
    }

    public final void b() {
        ComposeView composeView = this.f47874d;
        if (composeView != null) {
            try {
                k kVar = Result.b;
                if (composeView == null) {
                    Intrinsics.l("bubbleView");
                    throw null;
                }
                if (composeView.getWindowToken() != null) {
                    WindowManager windowManager = this.f47872a;
                    if (windowManager == null) {
                        Intrinsics.l("windowManager");
                        throw null;
                    }
                    ComposeView composeView2 = this.f47874d;
                    if (composeView2 == null) {
                        Intrinsics.l("bubbleView");
                        throw null;
                    }
                    windowManager.removeView(composeView2);
                    in.swiggy.android.feature.chatbubble.v2.manager.b.n = false;
                }
                View view = this.f47875e;
                if (view == null || view.getWindowToken() == null) {
                    return;
                }
                WindowManager windowManager2 = this.f47872a;
                if (windowManager2 == null) {
                    Intrinsics.l("windowManager");
                    throw null;
                }
                View view2 = this.f47875e;
                if (view2 != null) {
                    windowManager2.removeView(view2);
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

    public abstract void c();

    public final void d() {
        e0 e0Var = this.f47883m;
        in.swiggy.android.commonsFeature.floatingbubble.b bVar = (in.swiggy.android.commonsFeature.floatingbubble.b) e0Var.f87960a.getValue();
        if (bVar == null || bVar.f32060a <= 0) {
            return;
        }
        ComposeView composeView = this.f47874d;
        if (composeView == null) {
            Intrinsics.l("bubbleView");
            throw null;
        }
        if (composeView.getWindowToken() == null) {
            WindowManager windowManager = this.f47872a;
            if (windowManager == null) {
                Intrinsics.l("windowManager");
                throw null;
            }
            ComposeView composeView2 = this.f47874d;
            if (composeView2 == null) {
                Intrinsics.l("bubbleView");
                throw null;
            }
            WindowManager.LayoutParams layoutParams = this.f47876f;
            if (layoutParams == null) {
                Intrinsics.l("bubbleParams");
                throw null;
            }
            windowManager.addView(composeView2, layoutParams);
            com.google.android.exoplayer2.text.dvb.h hVar = new com.google.android.exoplayer2.text.dvb.h();
            Point point = this.f47879i;
            hVar.f19078a = point.x;
            hVar.b = point.y;
            hVar.f19082f = new in.swiggy.android.feature.chatbubble.c(this, 1);
            ComposeView composeView3 = this.f47874d;
            if (composeView3 == null) {
                Intrinsics.l("bubbleView");
                throw null;
            }
            hVar.f19079c = composeView3;
            WindowManager windowManager2 = this.f47872a;
            if (windowManager2 == null) {
                Intrinsics.l("windowManager");
                throw null;
            }
            hVar.f19081e = windowManager2;
            View view = this.f47875e;
            if (view == null) {
                Intrinsics.l("removeBubbleView");
                throw null;
            }
            hVar.f19080d = view;
            e0Var.getClass();
            hVar.f19083g = e0Var;
            Context contextA = a();
            contextA.getClass();
            hVar.f19084h = contextA;
            hVar.f19085i = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 14);
            e eVar = new e(hVar);
            this.f47878h = eVar;
            ComposeView composeView4 = this.f47874d;
            if (composeView4 == null) {
                Intrinsics.l("bubbleView");
                throw null;
            }
            composeView4.setOnTouchListener(eVar);
        }
        c();
        in.swiggy.android.feature.chatbubble.v2.manager.b.n = true;
    }

    @Override // androidx.savedstate.h
    public final androidx.savedstate.f getSavedStateRegistry() {
        return this.f47881k.b;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0192  */
    /* JADX WARN: Code duplicated, block: B:50:0x0195  */
    /* JADX WARN: Code duplicated, block: B:53:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:58:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0220 A[Catch: all -> 0x0231, TryCatch #0 {all -> 0x0231, blocks: (B:59:0x021a, B:61:0x0220, B:64:0x0233, B:65:0x0238), top: B:93:0x021a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0233 A[Catch: all -> 0x0231, TryCatch #0 {all -> 0x0231, blocks: (B:59:0x021a, B:61:0x0220, B:64:0x0233, B:65:0x0238), top: B:93:0x021a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x024a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0265  */
    /* JADX WARN: Code duplicated, block: B:75:0x026d  */
    /* JADX WARN: Type inference failed for: r3v11, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        Throwable th;
        int i2;
        WindowManager.LayoutParams layoutParams;
        in.swiggy.android.feature.chatbubble.v2.manager.d dVar;
        int i3;
        Object failure;
        SoundPool soundPool;
        super.onCreate();
        this.f47881k.a(null);
        Object systemService = getSystemService("window");
        systemService.getClass();
        this.f47872a = (WindowManager) systemService;
        in.swiggy.android.feature.chatbubble.v2.manager.b.o = true;
        ChatBubbleServiceV2 chatBubbleServiceV2 = (ChatBubbleServiceV2) this;
        in.swiggy.android.feature.chatbubble.v2.manager.f fVar = chatBubbleServiceV2.q;
        if (fVar == null) {
            Intrinsics.l("chatConversationsManager");
            throw null;
        }
        in.swiggy.android.commonsFeature.floatingbubble.a aVarE = chatBubbleServiceV2.e((List) fVar.f47925f.getValue());
        chatBubbleServiceV2.u = aVarE;
        in.swiggy.android.commonsFeature.floatingbubble.b bVar = new in.swiggy.android.commonsFeature.floatingbubble.b(aVarE);
        Object systemService2 = getSystemService("layout_inflater");
        systemService2.getClass();
        this.b = (LayoutInflater) systemService2;
        WindowManager windowManager = this.f47872a;
        if (windowManager == null) {
            Intrinsics.l("windowManager");
            throw null;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = this.f47879i;
        defaultDisplay.getSize(point);
        ComposeView composeView = new ComposeView(chatBubbleServiceV2, null, 0, 6, null);
        ViewTreeLifecycleOwner.set(composeView, chatBubbleServiceV2);
        composeView.setTag(androidx.savedstate.a.view_tree_saved_state_registry_owner, chatBubbleServiceV2);
        composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.services.a(chatBubbleServiceV2, 0), true, -7328236));
        this.f47874d = composeView;
        LayoutInflater layoutInflater = this.b;
        if (layoutInflater == null) {
            Intrinsics.l("inflater");
            throw null;
        }
        z zVarD = androidx.databinding.h.d(layoutInflater, in.swiggy.android.commonapp.i.floating_remove_bubble_view_v2, null, false, null);
        zVarD.getClass();
        m1 m1Var = (m1) zVarD;
        this.f47873c = m1Var;
        View view = m1Var.f10142e;
        view.getClass();
        this.f47875e = view;
        q0 q0Var = this.f47882l;
        q0Var.getClass();
        q0Var.l(null, bVar);
        m1 m1Var2 = this.f47873c;
        if (m1Var2 == null) {
            Intrinsics.l("removeBubbleBinding");
            throw null;
        }
        m1Var2.w.getClass();
        int i4 = Build.VERSION.SDK_INT;
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-2, -2, i4 >= 26 ? 2038 : 2002, R.string.httpErrorUnsupportedScheme, -3);
        this.f47877g = layoutParams2;
        layoutParams2.gravity = 8388659;
        Lazy lazy = this.f47880j;
        layoutParams2.width = ((Number) lazy.getF87262a()).intValue();
        WindowManager.LayoutParams layoutParams3 = this.f47877g;
        if (layoutParams3 == null) {
            Intrinsics.l("removeBubbleParams");
            throw null;
        }
        layoutParams3.height = -2;
        layoutParams3.x = point.x - layoutParams3.width;
        layoutParams3.y = point.y - (-2);
        View view2 = this.f47875e;
        if (view2 == null) {
            Intrinsics.l("removeBubbleView");
            throw null;
        }
        view2.setVisibility(8);
        View view3 = this.f47875e;
        if (view3 == null) {
            Intrinsics.l("removeBubbleView");
            throw null;
        }
        if (view3.getWindowToken() == null) {
            WindowManager windowManager2 = this.f47872a;
            if (windowManager2 == null) {
                Intrinsics.l("windowManager");
                throw null;
            }
            View view4 = this.f47875e;
            if (view4 == null) {
                Intrinsics.l("removeBubbleView");
                throw null;
            }
            WindowManager.LayoutParams layoutParams4 = this.f47877g;
            if (layoutParams4 == null) {
                Intrinsics.l("removeBubbleParams");
                throw null;
            }
            windowManager2.addView(view4, layoutParams4);
        }
        WindowManager windowManager3 = this.f47872a;
        if (windowManager3 == null) {
            Intrinsics.l("windowManager");
            throw null;
        }
        Display defaultDisplay2 = windowManager3.getDefaultDisplay();
        defaultDisplay2.getClass();
        Point point2 = new Point();
        defaultDisplay2.getSize(point2);
        int i5 = point2.x;
        int i6 = point2.y;
        if (i5 >= in.swiggy.android.feature.logout.a.F(a()).getInt("X_POS_V2", 0)) {
            th = null;
            if (i6 < in.swiggy.android.feature.logout.a.F(a()).getInt("Y_POS_V2", 50) || in.swiggy.android.feature.logout.a.F(a()).getInt("Y_POS_V2", 150) < 0 || in.swiggy.android.feature.logout.a.F(a()).getInt("X_POS_V2", 0) < 0) {
            }
            if (i4 >= 26) {
                i2 = 2038;
            } else {
                i2 = 2002;
            }
            WindowManager.LayoutParams layoutParams5 = new WindowManager.LayoutParams(-2, -2, i2, R.string.httpErrorUnsupportedScheme, -3);
            this.f47876f = layoutParams5;
            layoutParams5.gravity = 8388659;
            layoutParams5.width = -2;
            layoutParams5.height = -2;
            layoutParams5.x = in.swiggy.android.feature.logout.a.F(a()).getInt("X_POS_V2", ((Number) lazy.getF87262a()).intValue());
            layoutParams = this.f47876f;
            if (layoutParams != null) {
                Throwable th2 = th;
                Intrinsics.l("bubbleParams");
                throw th2;
            }
            layoutParams.y = in.swiggy.android.feature.logout.a.F(a()).getInt("Y_POS_V2", 150);
            dVar = chatBubbleServiceV2.s;
            if (dVar != null) {
                Throwable th3 = th;
                Intrinsics.l("chatBubbleSoundManager");
                throw th3;
            }
            i3 = l.decx_new_message_sound;
            SoundType.NEW_MESSAGE_DEFAULT.getClass();
            if (!dVar.b) {
                SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(5).setContentType(4).build()).build();
                soundPoolBuild.getClass();
                dVar.f47917c = soundPoolBuild;
                soundPoolBuild.setOnLoadCompleteListener(new in.swiggy.android.feature.chatbubble.v2.manager.c());
                try {
                    k kVar = Result.b;
                    soundPool = dVar.f47917c;
                    if (soundPool != null) {
                        Intrinsics.l("soundPool");
                        throw th;
                    }
                    failure = Integer.valueOf(soundPool.load((Context) dVar.f47916a.get(), i3, 1));
                    if (failure instanceof Result.Failure) {
                        failure = -1;
                    }
                    dVar.f47918d = ((Number) failure).intValue();
                    dVar.b = true;
                } catch (Throwable th4) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th4);
                }
            }
            ?? r3 = th;
            n.w(LifecycleOwnerKt.getLifecycleScope(this), r3, r3, new FloatingBubbleServiceV2$observeConfigChanges$1(this, r3), 3);
        }
        th = null;
        SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(a());
        sharedPreferencesF.getClass();
        com.facebook.appevents.internal.e.P(sharedPreferencesF, "X_POS_V2", Integer.valueOf(i5));
        SharedPreferences sharedPreferencesF2 = in.swiggy.android.feature.logout.a.F(a());
        sharedPreferencesF2.getClass();
        com.facebook.appevents.internal.e.P(sharedPreferencesF2, "Y_POS_V2", 150);
        if (i4 >= 26) {
            i2 = 2038;
        } else {
            i2 = 2002;
        }
        WindowManager.LayoutParams layoutParams6 = new WindowManager.LayoutParams(-2, -2, i2, R.string.httpErrorUnsupportedScheme, -3);
        this.f47876f = layoutParams6;
        layoutParams6.gravity = 8388659;
        layoutParams6.width = -2;
        layoutParams6.height = -2;
        layoutParams6.x = in.swiggy.android.feature.logout.a.F(a()).getInt("X_POS_V2", ((Number) lazy.getF87262a()).intValue());
        layoutParams = this.f47876f;
        if (layoutParams != null) {
            Throwable th5 = th;
            Intrinsics.l("bubbleParams");
            throw th5;
        }
        layoutParams.y = in.swiggy.android.feature.logout.a.F(a()).getInt("Y_POS_V2", 150);
        dVar = chatBubbleServiceV2.s;
        if (dVar != null) {
            Throwable th6 = th;
            Intrinsics.l("chatBubbleSoundManager");
            throw th6;
        }
        i3 = l.decx_new_message_sound;
        SoundType.NEW_MESSAGE_DEFAULT.getClass();
        if (!dVar.b) {
            SoundPool soundPoolBuild2 = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(5).setContentType(4).build()).build();
            soundPoolBuild2.getClass();
            dVar.f47917c = soundPoolBuild2;
            soundPoolBuild2.setOnLoadCompleteListener(new in.swiggy.android.feature.chatbubble.v2.manager.c());
            k kVar3 = Result.b;
            soundPool = dVar.f47917c;
            if (soundPool != null) {
                Intrinsics.l("soundPool");
                throw th;
            }
            failure = Integer.valueOf(soundPool.load((Context) dVar.f47916a.get(), i3, 1));
            if (failure instanceof Result.Failure) {
                failure = -1;
            }
            dVar.f47918d = ((Number) failure).intValue();
            dVar.b = true;
        }
        ?? r4 = th;
        n.w(LifecycleOwnerKt.getLifecycleScope(this), r4, r4, new FloatingBubbleServiceV2$observeConfigChanges$1(this, r4), 3);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        u1 u1Var;
        e eVar = this.f47878h;
        if (eVar != null && (u1Var = eVar.v) != null) {
            u1Var.e(null);
        }
        b();
        in.swiggy.android.feature.chatbubble.v2.manager.b.o = false;
        super.onDestroy();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        if (!in.swiggy.android.feature.chatbubble.v2.manager.b.n && !in.swiggy.android.feature.chatbubble.v2.manager.b.f47915m) {
            LynxActivity.Companion.getClass();
            if (!LynxActivity.q3) {
                d();
            }
        }
        return super.onStartCommand(intent, i2, i3);
    }
}
