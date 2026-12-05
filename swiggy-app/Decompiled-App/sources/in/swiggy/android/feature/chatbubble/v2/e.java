package in.swiggy.android.feature.chatbubble.v2;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.platform.ComposeView;
import androidx.concurrent.futures.q;
import com.google.android.exoplayer2.text.dvb.h;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.activities.MultiChatActivity;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f47889a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ComposeView f47891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f47892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WindowManager f47893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.feature.chatbubble.c f47894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f47895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f47896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.ui.bottomsheet.b f47897j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f47898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f47899l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f47900m = "";
    public int n;
    public int o;
    public final WindowManager.LayoutParams p;
    public final SharedPreferences q;
    public int r;
    public int s;
    public float t;
    public float u;
    public final u1 v;
    public float w;
    public final float x;
    public boolean y;

    public e(h hVar) {
        q qVarA = n.a(o0.f88175a);
        this.x = 50.0f;
        in.swiggy.android.feature.chatbubble.c cVar = (in.swiggy.android.feature.chatbubble.c) hVar.f19082f;
        if (cVar == null) {
            Intrinsics.l("listener");
            throw null;
        }
        this.f47894g = cVar;
        WindowManager windowManager = (WindowManager) hVar.f19081e;
        if (windowManager == null) {
            Intrinsics.l("windowManager");
            throw null;
        }
        this.f47893f = windowManager;
        Context context = (Context) hVar.f19084h;
        if (context == null) {
            Intrinsics.l(LogCategory.CONTEXT);
            throw null;
        }
        this.f47896i = context;
        e0 e0Var = (e0) hVar.f19083g;
        if (e0Var == null) {
            Intrinsics.l("configStateFlow");
            throw null;
        }
        this.f47895h = e0Var;
        View view = (View) hVar.f19080d;
        if (view == null) {
            Intrinsics.l("removeBubbleView");
            throw null;
        }
        this.f47892e = view;
        ComposeView composeView = (ComposeView) hVar.f19079c;
        if (composeView == null) {
            Intrinsics.l("bubbleView");
            throw null;
        }
        this.f47891d = composeView;
        this.f47890c = hVar.b;
        this.b = hVar.f19078a;
        this.f47897j = (in.swiggy.android.dodigitalmenu.ui.bottomsheet.b) hVar.f19085i;
        ViewGroup.LayoutParams layoutParams = composeView.getLayoutParams();
        layoutParams.getClass();
        this.p = (WindowManager.LayoutParams) layoutParams;
        SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(context);
        sharedPreferencesF.getClass();
        this.q = sharedPreferencesF;
        u1 u1Var = this.v;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.v = n.w(qVarA, null, null, new FloatingBubbleTouchV2$startObservingConfigChanges$1(this, null), 3);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) throws JSONException {
        view.getClass();
        motionEvent.getClass();
        int action = motionEvent.getAction();
        WindowManager.LayoutParams layoutParams = this.p;
        if (action == 0) {
            this.f47889a = System.currentTimeMillis();
            this.r = layoutParams.x;
            this.s = layoutParams.y;
            this.t = motionEvent.getRawX();
            this.u = motionEvent.getRawY();
            System.currentTimeMillis();
            in.swiggy.android.feature.chatbubble.v2.manager.b.f47912j = false;
            this.w = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.y = false;
            return true;
        }
        View view2 = this.f47892e;
        WindowManager windowManager = this.f47893f;
        ComposeView composeView = this.f47891d;
        SharedPreferences sharedPreferences = this.q;
        in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar = this.f47897j;
        if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX() - this.t;
                float rawY = motionEvent.getRawY() - this.u;
                if (Math.abs(rawX) > Math.abs(rawY) && Math.abs(rawX) > 10.0f) {
                    this.y = true;
                    this.w = rawX;
                }
                layoutParams.x = this.r + ((int) rawX);
                layoutParams.y = this.s + ((int) rawY);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt("X_POS_V2", layoutParams.x);
                editorEdit.putInt("Y_POS_V2", layoutParams.y);
                editorEdit.apply();
                windowManager.updateViewLayout(composeView, layoutParams);
                view2.setVisibility(0);
                in.swiggy.android.feature.chatbubble.v2.manager.b.f47912j = true;
                return true;
            }
            if (action != 3) {
                if (action == 4 && in.swiggy.android.feature.chatbubble.v2.manager.b.f47914l && bVar != null) {
                    bVar.invoke();
                }
                return false;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f47889a;
        in.swiggy.android.feature.chatbubble.v2.manager.b bVar2 = in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a;
        in.swiggy.android.feature.chatbubble.v2.manager.b.f47912j = false;
        int i2 = this.f47890c;
        int i3 = this.b;
        int i4 = new Point(i3, i2).x;
        int i5 = i4 / 2;
        int i6 = layoutParams.x;
        boolean z = i6 >= i5;
        if (i6 >= i5) {
            layoutParams.x = i4;
        } else if (i6 < i5) {
            layoutParams.x = 0;
        }
        windowManager.updateViewLayout(composeView, layoutParams);
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putInt("X_POS_V2", layoutParams.x);
        editorEdit2.putInt("Y_POS_V2", layoutParams.y);
        editorEdit2.apply();
        if (this.y) {
            float f2 = this.w;
            float f3 = this.x;
            if (f2 > f3) {
                if (z && bVar != null) {
                    bVar.invoke();
                }
            } else if (f2 < (-f3) && !z && bVar != null) {
                bVar.invoke();
            }
            this.w = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if (jCurrentTimeMillis < 150) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
            String str = this.f47900m;
            int i7 = this.o;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ConversationID", str);
            jSONObject.put("unread_message_count", i7);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            in.swiggy.android.analytics.interfaces.a aVar = this.f47898k;
            in.swiggy.android.analytics.gtm.c cVarF = aVar != null ? aVar.f(9999, "floating-chat", "click-floating-chat", "-", string) : null;
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f47898k;
            if (aVar2 != null) {
                aVar2.d(cVarF);
            }
            if (!in.swiggy.android.feature.chatbubble.v2.manager.b.f47912j) {
                int i8 = this.n;
                Context context = this.f47896i;
                if (i8 > 1) {
                    int i9 = MultiChatActivity.D;
                    context.getClass();
                    Intent intent = new Intent(context, (Class<?>) MultiChatActivity.class);
                    intent.addFlags(268435456);
                    context.startActivity(intent);
                } else {
                    String queryParameter = Uri.parse(this.f47899l).getQueryParameter("webview_url");
                    Uri uri = queryParameter != null ? Uri.parse(queryParameter) : null;
                    if (uri != null) {
                        String string2 = uri.toString();
                        string2.getClass();
                        LynxData lynxData = new LynxData(string2, false, 0, null, null, null, false, null, 254, null);
                        Intent intent2 = new Intent(context, (Class<?>) LynxActivity.class);
                        intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                        intent2.addFlags(268435456);
                        context.startActivity(intent2, null);
                    }
                }
                in.swiggy.android.feature.chatbubble.v2.manager.b.d(bVar2);
            }
        } else {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            view2.getLocationOnScreen(iArr);
            composeView.getLocationOnScreen(iArr2);
            int i10 = iArr[0];
            Rect rect = new Rect(i10, iArr[1], view2.getWidth() + i10, view2.getHeight() + iArr[1]);
            int i11 = iArr2[0];
            if (rect.intersect(new Rect(i11, iArr2[1], composeView.getWidth() + i11, composeView.getHeight() + iArr2[1]))) {
                SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                editorEdit3.putInt("X_POS_V2", i3);
                editorEdit3.putInt("Y_POS_V2", 150);
                editorEdit3.apply();
                in.swiggy.android.feature.chatbubble.c cVar = this.f47894g;
                if (cVar != null) {
                    cVar.l0();
                }
            }
        }
        view2.setVisibility(8);
        return true;
    }
}
