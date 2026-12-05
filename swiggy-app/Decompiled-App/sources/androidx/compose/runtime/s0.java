package androidx.compose.runtime;

import android.animation.AnimatorSet;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.compose.screen.host.yf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements Function1, Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6662a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6663c;

    public /* synthetic */ s0(int i2, Object obj, Object obj2) {
        this.f6662a = i2;
        this.f6663c = obj;
        this.b = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f6662a) {
            case 0:
                t0 t0Var = (t0) this.f6663c;
                Object obj2 = t0Var.b;
                kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.b;
                synchronized (obj2) {
                    ((ArrayList) t0Var.f6799c).remove(mVar);
                }
                return Unit.f87273a;
            case 1:
                try {
                    ((Call) this.f6663c).cancel();
                    break;
                } catch (Throwable unused) {
                }
                return Unit.f87273a;
            case 2:
                MotionEvent motionEvent = (MotionEvent) obj;
                motionEvent.getClass();
                Iterator it = (Iterator) this.b;
                if (it.hasNext()) {
                    return ((curtains.f) it.next()).intercept(motionEvent, this);
                }
                return ((curtains.internal.f) this.f6663c).f27341c.dispatchTouchEvent(motionEvent) ? curtains.b.b : curtains.d.f27327a;
            case 3:
                return ((com.mixpanel.android.sessionreplay.models.a) this.f6663c).invoke(((List) this.b).get(((Number) obj).intValue()));
            case 4:
                return ((com.mixpanel.android.sessionreplay.models.a) this.f6663c).invoke(((List) this.b).get(((Number) obj).intValue()));
            case 5:
                return ((com.mixpanel.android.sessionreplay.models.a) this.f6663c).invoke(((List) this.b).get(((Number) obj).intValue()));
            case 6:
                return ((com.mixpanel.android.sessionreplay.models.a) this.f6663c).invoke(((List) this.b).get(((Number) obj).intValue()));
            case 7:
                return ((com.mixpanel.android.sessionreplay.models.a) this.f6663c).invoke(((List) this.b).get(((Number) obj).intValue()));
            case 8:
                return ((com.mixpanel.android.sessionreplay.models.a) this.f6663c).invoke(((List) this.b).get(((Number) obj).intValue()));
            case 9:
                return ((com.mixpanel.android.sessionreplay.models.a) this.f6663c).invoke(((List) this.b).get(((Number) obj).intValue()));
            case 10:
                com.bumptech.glide.c.d(((in.swiggy.android.commonsui.utils.coil.b) this.f6663c).f32560c).n((in.swiggy.android.commonsui.utils.coil.a) this.b);
                return Unit.f87273a;
            case 11:
                return ((in.swiggy.android.commonsui.ui.arch.b) this.f6663c).invoke(((ArrayList) this.b).get(((Number) obj).intValue()));
            case 12:
                int iIntValue = ((Number) obj).intValue();
                return ((yf) this.f6663c).invoke(Integer.valueOf(iIntValue), ((List) this.b).get(iIntValue));
            case 13:
                AnimatorSet animatorSet = (AnimatorSet) this.f6663c;
                animatorSet.removeListener((in.swiggy.android.dochatbot.viewmodels.p) this.b);
                animatorSet.cancel();
                return Unit.f87273a;
            case 14:
                Canvas canvas = (Canvas) obj;
                in.swiggy.android.commonapp.databinding.h hVar = (in.swiggy.android.commonapp.databinding.h) ((androidx.camera.core.imagecapture.k) this.b).f1365c;
                canvas.getClass();
                in.swiggy.android.dls.tilt.c cVar = (in.swiggy.android.dls.tilt.c) ((Ref$ObjectRef) this.f6663c).f87429a;
                if (cVar != null) {
                    cVar.a(canvas, hVar.H.getWidth(), hVar.H.getHeight());
                }
                return Unit.f87273a;
            case 15:
                View view = (View) obj;
                kotlinx.coroutines.m mVar2 = (kotlinx.coroutines.m) this.b;
                if (mVar2.x()) {
                    ((in.swiggy.android.feature.search.facets.f) this.f6663c).N = null;
                    kotlin.k kVar = Result.b;
                    mVar2.resumeWith(view);
                }
                return Unit.f87273a;
            case 16:
                int iIntValue2 = ((Number) obj).intValue();
                return ((in.swiggy.android.dosplitbill.presentation.ui.c) this.f6663c).invoke(Integer.valueOf(iIntValue2), ((ArrayList) this.b).get(iIntValue2));
            case 17:
                View view2 = (View) obj;
                kotlinx.coroutines.m mVar3 = (kotlinx.coroutines.m) this.b;
                if (mVar3.x()) {
                    ((in.swiggy.android.menupage.widgetviewmodel.r) this.f6663c).f57081j = null;
                    kotlin.k kVar2 = Result.b;
                    mVar3.resumeWith(view2);
                }
                return Unit.f87273a;
            case 18:
                ((androidx.databinding.n) this.f6663c).y3((in.swiggy.android.commons.utils.o) this.b);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int iIntValue3 = ((Number) obj).intValue();
                return ((in.swiggy.android.dosplitbill.presentation.ui.c) this.f6663c).invoke(Integer.valueOf(iIntValue3), ((List) this.b).get(iIntValue3));
            case 20:
                kotlinx.coroutines.m mVar4 = (kotlinx.coroutines.m) this.b;
                if (mVar4.x()) {
                    kotlin.k kVar3 = Result.b;
                    mVar4.resumeWith(Boolean.TRUE);
                }
                ((in.swiggy.android.swiggylynx.plugin.addressplugin.d) this.f6663c).f64982l = null;
                return Unit.f87273a;
            case 21:
                ((in.swiggy.android.swiggylynx.plugin.addressplugin.d) this.f6663c).f64977g.f62156f.removeObserver((androidx.databinding.w) this.b);
                return Unit.f87273a;
            case 22:
                ((in.swiggy.android.swiggylynx.plugin.contactsplugin.d) this.f6663c).f65141d.f62156f.removeObserver((in.swiggy.android.swiggylynx.plugin.contactsplugin.c) this.b);
                return Unit.f87273a;
            case 23:
                int iIntValue4 = ((Number) obj).intValue();
                return ((in.swiggy.android.dosplitbill.presentation.ui.c) this.f6663c).invoke(Integer.valueOf(iIntValue4), ((ArrayList) this.b).get(iIntValue4));
            case 24:
                return ((in.swiggy.android.widget.didyoumean.v3.compose.factory.a) this.f6663c).invoke(((List) this.b).get(((Number) obj).intValue()));
            case 25:
                int iIntValue5 = ((Number) obj).intValue();
                return ((in.swiggy.android.widget.grid.open.item.v4.compose.a) this.f6663c).invoke(Integer.valueOf(iIntValue5), ((List) this.b).get(iIntValue5));
            case 26:
                int iIntValue6 = ((Number) obj).intValue();
                return ((in.swiggy.android.widget.grid.open.item.v4.compose.a) this.f6663c).invoke(Integer.valueOf(iIntValue6), ((List) this.b).get(iIntValue6));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return ((in.swiggy.android.widget.page.section.navigator.compose.factory.a) this.f6663c).invoke(((List) this.b).get(((Number) obj).intValue()));
            case 28:
                int iIntValue7 = ((Number) obj).intValue();
                return ((in.swiggy.android.widget.grid.open.item.v4.compose.a) this.f6663c).invoke(Integer.valueOf(iIntValue7), ((List) this.b).get(iIntValue7));
            default:
                int iIntValue8 = ((Number) obj).intValue();
                return ((in.swiggy.android.widget.grid.open.item.v4.compose.a) this.f6663c).invoke(Integer.valueOf(iIntValue8), ((List) this.b).get(iIntValue8));
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        if (call.getCanceled()) {
            return;
        }
        kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.b;
        kotlin.k kVar = Result.b;
        mVar.resumeWith(kotlin.l.a(iOException));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.b;
        kotlin.k kVar = Result.b;
        mVar.resumeWith(response);
    }

    public /* synthetic */ s0(kotlinx.coroutines.m mVar, Object obj, int i2) {
        this.f6662a = i2;
        this.b = mVar;
        this.f6663c = obj;
    }
}
