package in.swiggy.android.feature.chatbubble;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.internal.e;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.activities.MultiChatActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f47860a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f47861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f47862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowManager f47863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f47864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f47865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f47866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f47867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f47868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f47869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final WindowManager.LayoutParams f47870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final WindowManager.LayoutParams f47871m;
    public final SharedPreferences n;
    public float o;
    public float p;

    public d(b bVar) {
        this.f47867i = "";
        this.f47868j = "";
        if (bVar.f47854f == null) {
            Intrinsics.l(PaymentConstants.Category.CONFIG);
            throw null;
        }
        c cVar = bVar.f47853e;
        if (cVar == null) {
            Intrinsics.l("listener");
            throw null;
        }
        this.f47864f = cVar;
        WindowManager windowManager = bVar.f47852d;
        if (windowManager == null) {
            Intrinsics.l("windowManager");
            throw null;
        }
        this.f47863e = windowManager;
        Context context = bVar.f47855g;
        if (context == null) {
            Intrinsics.l(LogCategory.CONTEXT);
            throw null;
        }
        this.f47865g = context;
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f47856h;
        if (aVar == null) {
            Intrinsics.l("mEventHandler");
            throw null;
        }
        this.f47866h = aVar;
        this.f47867i = bVar.f47857i;
        this.f47868j = bVar.f47858j;
        this.f47869k = bVar.f47850a;
        View view = bVar.f47851c;
        if (view == null) {
            Intrinsics.l("removeBubbleView");
            throw null;
        }
        this.f47862d = view;
        View view2 = bVar.b;
        if (view2 == null) {
            Intrinsics.l("bubbleView");
            throw null;
        }
        this.f47861c = view2;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        layoutParams.getClass();
        this.f47870l = (WindowManager.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        layoutParams2.getClass();
        this.f47871m = (WindowManager.LayoutParams) layoutParams2;
        SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(context);
        sharedPreferencesF.getClass();
        this.n = sharedPreferencesF;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0070  */
    /* JADX WARN: Code duplicated, block: B:16:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:17:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:23:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:35:0x0150  */
    /* JADX WARN: Code duplicated, block: B:36:0x0152  */
    /* JADX WARN: Code duplicated, block: B:44:0x018a  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX;
        int i2;
        int i3;
        int i4;
        boolean z;
        int width;
        int i5;
        int width2;
        c cVar;
        view.getClass();
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        WindowManager.LayoutParams layoutParams = this.f47870l;
        if (actionMasked == 0) {
            this.f47860a = System.currentTimeMillis();
            int i6 = layoutParams.x;
            this.o = motionEvent.getRawX();
            this.p = motionEvent.getRawY();
            in.swiggy.android.feature.chatbubble.v2.manager.b.f47912j = false;
            return true;
        }
        WindowManager.LayoutParams layoutParams2 = this.f47871m;
        View view2 = this.f47862d;
        WindowManager windowManager = this.f47863e;
        SharedPreferences sharedPreferences = this.n;
        View view3 = this.f47861c;
        if (actionMasked == 1) {
            view2.setVisibility(8);
            Display defaultDisplay = windowManager.getDefaultDisplay();
            defaultDisplay.getClass();
            Point point = new Point();
            defaultDisplay.getSize(point);
            this.b = System.currentTimeMillis();
            in.swiggy.android.feature.chatbubble.v2.manager.b.f47912j = false;
            rawX = (int) (motionEvent.getRawX() - this.o);
            int rawY = (int) (motionEvent.getRawY() - this.p);
            i2 = point.x;
            i3 = i2 / 2;
            i4 = layoutParams.x;
            if (i4 >= i3) {
                layoutParams.x = i2 - view3.getWidth();
            } else if (i4 < i3) {
                layoutParams.x = 0;
            }
            windowManager.updateViewLayout(view3, layoutParams);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("X_POS", layoutParams.x);
            editorEdit.putInt("Y_POS", layoutParams.y);
            editorEdit.apply();
            if (rawX < 5 || rawY >= 5) {
                z = false;
            } else {
                z = true;
            }
            if (this.b - this.f47860a >= 150 && z) {
                int i7 = this.f47869k;
                Context context = this.f47865g;
                if (i7 > 1) {
                    int i8 = MultiChatActivity.D;
                    context.getClass();
                    Intent intent = new Intent(context, (Class<?>) MultiChatActivity.class);
                    intent.addFlags(268435456);
                    context.startActivity(intent);
                    return true;
                }
                in.swiggy.android.analytics.interfaces.a aVar = this.f47866h;
                String str = this.f47868j;
                aVar.d(aVar.t("floating-chat", "floating-chat-conversation", str, 9999));
                LynxData lynxData = new LynxData(this.f47867i, false, 0, null, null, null, false, null, 254, null);
                Intent intent2 = new Intent(context, (Class<?>) LynxActivity.class);
                intent2.putExtras(new n(lynxData, false, null, null, null, null, null, 126).b());
                intent2.addFlags(268435456);
                context.startActivity(intent2, null);
                MutableLiveData mutableLiveData = a.f47849a;
                a.f(System.currentTimeMillis(), str, true);
                WindowManager windowManager2 = FloatingBubbleService.f47837l;
                e.D();
                return true;
            }
            if (view2.getWidth() == 0) {
                width = 0;
            } else {
                width = view2.getWidth();
            }
            int i9 = layoutParams2.y;
            i5 = layoutParams2.x;
            int i10 = i5 + width;
            int i11 = width + i9;
            width2 = (view3.getWidth() / 2) + layoutParams.x;
            int width3 = (view3.getWidth() / 2) + layoutParams.y;
            if (width2 > i5 && width2 < i10 && width3 > i9 && width3 < i11) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.putInt("X_POS", 0);
                editorEdit2.putInt("Y_POS", 50);
                editorEdit2.apply();
                cVar = this.f47864f;
                if (cVar != null) {
                    cVar.l0();
                }
            }
        } else if (actionMasked == 2) {
            this.b = System.currentTimeMillis();
            float width4 = view3.getWidth() / 2.0f;
            float rawX2 = motionEvent.getRawX() - width4;
            float rawY2 = motionEvent.getRawY() - width4;
            layoutParams.x = (int) rawX2;
            layoutParams.y = (int) rawY2;
            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
            editorEdit3.putInt("X_POS", layoutParams.x);
            editorEdit3.putInt("Y_POS", layoutParams.y);
            editorEdit3.apply();
            windowManager.updateViewLayout(view3, layoutParams);
            windowManager.updateViewLayout(view2, layoutParams2);
            if (this.b - this.f47860a > 150) {
                view2.setVisibility(0);
                in.swiggy.android.feature.chatbubble.v2.manager.b.f47912j = true;
                return true;
            }
        } else if (actionMasked == 3) {
            view2.setVisibility(8);
            Display defaultDisplay2 = windowManager.getDefaultDisplay();
            defaultDisplay2.getClass();
            Point point2 = new Point();
            defaultDisplay2.getSize(point2);
            this.b = System.currentTimeMillis();
            in.swiggy.android.feature.chatbubble.v2.manager.b.f47912j = false;
            rawX = (int) (motionEvent.getRawX() - this.o);
            int rawY3 = (int) (motionEvent.getRawY() - this.p);
            i2 = point2.x;
            i3 = i2 / 2;
            i4 = layoutParams.x;
            if (i4 >= i3) {
                layoutParams.x = i2 - view3.getWidth();
            } else if (i4 < i3) {
                layoutParams.x = 0;
            }
            windowManager.updateViewLayout(view3, layoutParams);
            SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
            editorEdit4.putInt("X_POS", layoutParams.x);
            editorEdit4.putInt("Y_POS", layoutParams.y);
            editorEdit4.apply();
            if (rawX < 5) {
                z = false;
            } else {
                z = false;
            }
            if (this.b - this.f47860a >= 150) {
            }
            if (view2.getWidth() == 0) {
                width = 0;
            } else {
                width = view2.getWidth();
            }
            int i12 = layoutParams2.y;
            i5 = layoutParams2.x;
            int i13 = i5 + width;
            int i14 = width + i12;
            width2 = (view3.getWidth() / 2) + layoutParams.x;
            int width5 = (view3.getWidth() / 2) + layoutParams.y;
            if (width2 > i5) {
                SharedPreferences.Editor editorEdit5 = sharedPreferences.edit();
                editorEdit5.putInt("X_POS", 0);
                editorEdit5.putInt("Y_POS", 50);
                editorEdit5.apply();
                cVar = this.f47864f;
                if (cVar != null) {
                    cVar.l0();
                }
            }
        }
        return true;
    }
}
