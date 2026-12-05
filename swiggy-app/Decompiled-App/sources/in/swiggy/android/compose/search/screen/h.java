package in.swiggy.android.compose.search.screen;

import android.content.Context;
import android.view.View;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.d1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37345a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f37346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37348e;

    public /* synthetic */ h(View view, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z, boolean z2) {
        this.f37347d = view;
        this.f37348e = cVar;
        this.b = z;
        this.f37346c = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iQ;
        int iQ2;
        int i2 = this.f37345a;
        boolean z = this.f37346c;
        boolean z2 = this.b;
        Object obj = this.f37348e;
        Object obj2 = this.f37347d;
        switch (i2) {
            case 0:
                e1 e1Var = (e1) obj2;
                boolean zA = ((androidx.compose.foundation.lazy.d0) obj).f3764j.a();
                e1Var.getClass();
                c1 c1Var = c1.f36085a;
                if (e1Var.equals(c1Var) && z) {
                    return "error";
                }
                if (e1Var.equals(c1Var) && z2) {
                    return "loading";
                }
                if (e1Var.equals(c1Var) && zA) {
                    return "scrolling";
                }
                if (e1Var.equals(c1Var)) {
                    return "results";
                }
                if (e1Var.equals(d1.f36088a)) {
                    return "suggestions";
                }
                return e1Var.equals(b1.f36082a) ? "presearch" : "launch";
            default:
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj;
                in.swiggy.android.commonsui.model.e eVarQ = in.swiggy.android.dovoucher.di.a.q((View) obj2);
                int iQ3 = eVarQ.f32302a - com.google.android.play.core.appupdate.b.Q(5.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
                int i3 = eVarQ.b;
                if (z2) {
                    iQ = z ? com.google.android.play.core.appupdate.b.Q(8.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a) : com.google.android.play.core.appupdate.b.Q(7.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
                } else {
                    iQ = com.google.android.play.core.appupdate.b.Q(1.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
                }
                int i4 = i3 - iQ;
                int i5 = eVarQ.f32303c;
                Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
                int iQ4 = com.google.android.play.core.appupdate.b.Q(16.0f, context) + i5;
                int i6 = eVarQ.f32304d;
                if (z2) {
                    iQ2 = z ? com.google.android.play.core.appupdate.b.Q(13.0f, context) : com.google.android.play.core.appupdate.b.Q(16.0f, context);
                } else {
                    iQ2 = z ? com.google.android.play.core.appupdate.b.Q(18.5f, context) : com.google.android.play.core.appupdate.b.Q(6.0f, context);
                }
                return new LabelViewAttributes(iQ3, i4, iQ4, i6 + iQ2);
        }
    }

    public /* synthetic */ h(e1 e1Var, boolean z, boolean z2, androidx.compose.foundation.lazy.d0 d0Var) {
        this.f37347d = e1Var;
        this.b = z;
        this.f37346c = z2;
        this.f37348e = d0Var;
    }
}
