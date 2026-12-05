package in.swiggy.android.widget.discovery.facets.compose;

import android.view.View;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.h1;
import androidx.lifecycle.Lifecycle;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70716a = 0;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f70717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f70718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f70719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f70720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f70721g;

    public o(s sVar, d0 d0Var, DiscoveryFacetsRowType discoveryFacetsRowType, h1 h1Var, h1 h1Var2, h1 h1Var3) {
        this.f70717c = sVar;
        this.f70718d = d0Var;
        this.f70719e = discoveryFacetsRowType;
        this.b = h1Var;
        this.f70720f = h1Var2;
        this.f70721g = h1Var3;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f70716a;
        h1 h1Var = this.b;
        Object obj = this.f70721g;
        Object obj2 = this.f70720f;
        Object obj3 = this.f70719e;
        Object obj4 = this.f70718d;
        Object obj5 = this.f70717c;
        switch (i2) {
            case 0:
                d0 d0Var = (d0) obj4;
                if (!((Boolean) h1Var.getValue()).booleanValue()) {
                    if (((s) obj5).f70724a || d0Var.f3764j.a()) {
                        ((Function2) ((h1) obj2).getValue()).invoke((DiscoveryFacetsRowType) obj3, q.k(d0Var, (List) ((h1) obj).getValue()));
                    }
                }
                break;
            default:
                ((Ref$BooleanRef) obj5).f87424a = true;
                ((View) obj4).removeCallbacks((in.juspay.hypersdk.safe.a) obj3);
                Lifecycle lifecycle = (Lifecycle) ((Ref$ObjectRef) obj2).f87429a;
                if (lifecycle != null) {
                    lifecycle.removeObserver((androidx.core.view.o) obj);
                }
                h1Var.setValue(Boolean.FALSE);
                break;
        }
    }

    public o(Ref$BooleanRef ref$BooleanRef, View view, in.juspay.hypersdk.safe.a aVar, Ref$ObjectRef ref$ObjectRef, androidx.core.view.o oVar, h1 h1Var) {
        this.f70717c = ref$BooleanRef;
        this.f70718d = view;
        this.f70719e = aVar;
        this.f70720f = ref$ObjectRef;
        this.f70721g = oVar;
        this.b = h1Var;
    }
}
