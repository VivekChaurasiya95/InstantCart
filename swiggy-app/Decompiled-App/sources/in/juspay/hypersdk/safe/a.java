package in.juspay.hypersdk.safe;

import android.app.Activity;
import android.view.View;
import androidx.compose.runtime.h1;
import androidx.core.view.o;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import in.juspay.hyperupi.UPIBridge;
import in.swiggy.android.commonapp.databinding.c3;
import in.swiggy.android.commonapp.databinding.q0;
import in.swiggy.android.commonapp.databinding.s0;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.dish.dishviewmodels.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27692a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27696f;

    public /* synthetic */ a(UPIBridge uPIBridge, String str, String str2, JSONObject jSONObject, Function1 function1) {
        this.f27692a = 1;
        this.f27694d = uPIBridge;
        this.b = str;
        this.f27693c = str2;
        this.f27695e = jSONObject;
        this.f27696f = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27692a;
        Object obj = this.f27696f;
        Object obj2 = this.f27693c;
        Object obj3 = this.b;
        Object obj4 = this.f27695e;
        Object obj5 = this.f27694d;
        switch (i2) {
            case 0:
                ((Godel) obj5).lambda$onBrowserReady$0((Activity) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 1:
                UPIBridge.process$lambda$5((UPIBridge) obj5, (String) obj3, (String) obj2, (JSONObject) obj4, (Function1) obj);
                break;
            case 2:
                q qVar = (q) obj4;
                c3 c3Var = ((s0) obj3).H;
                int[] iArr = (int[]) obj2;
                in.swiggy.android.discovery.fragment.b bVar = (in.swiggy.android.discovery.fragment.b) obj;
                if (((in.swiggy.android.splashcommon.b) obj5).f64514f) {
                    View addressIcon = s.O(qVar) ? s.O(qVar) ? c3Var.x.getAddressIcon() : c3Var.w.getSla() : c3Var.w.getIconIvBinding();
                    addressIcon.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    addressIcon.getLocationOnScreen(iArr);
                    bVar.invoke(iArr, s.u(qVar));
                }
                break;
            case 3:
                q qVar2 = (q) obj4;
                c3 c3Var2 = ((q0) obj3).L;
                int[] iArr2 = (int[]) obj2;
                in.swiggy.android.discovery.fragment.b bVar2 = (in.swiggy.android.discovery.fragment.b) obj;
                if (((in.swiggy.android.splashcommon.b) obj5).f64514f) {
                    View addressIcon2 = s.O(qVar2) ? s.O(qVar2) ? c3Var2.x.getAddressIcon() : c3Var2.w.getSla() : c3Var2.w.getIconIvBinding();
                    addressIcon2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    addressIcon2.getLocationOnScreen(iArr2);
                    bVar2.invoke(iArr2, s.u(qVar2));
                }
                break;
            default:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj4;
                View view = (View) obj3;
                h1 h1Var = (h1) obj2;
                o oVar = (o) obj;
                if (!((Ref$BooleanRef) obj5).f87424a && ref$ObjectRef.f87429a == null) {
                    LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(view);
                    Lifecycle lifecycle = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
                    if (lifecycle != null) {
                        ref$ObjectRef.f87429a = lifecycle;
                        lifecycle.addObserver(oVar);
                    } else {
                        h1Var.setValue(Boolean.TRUE);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f27692a = i2;
        this.f27694d = obj;
        this.f27695e = obj2;
        this.b = obj3;
        this.f27693c = obj4;
        this.f27696f = obj5;
    }
}
