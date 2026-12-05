package com.google.android.gms.measurement.internal;

import android.app.Service;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.gms.internal.measurement.zzqn;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.filterchip.inline.MoreFilterChip;
import in.swiggy.android.view.filtergroup.FilterGroup;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21546a;
    public /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f21547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f21548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f21549e;

    public /* synthetic */ o2(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f21546a = i3;
        this.f21547c = obj;
        this.f21548d = obj2;
        this.f21549e = obj3;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FilterGroup filterGroupE;
        switch (this.f21546a) {
            case 0:
                androidx.core.provider.j jVar = (androidx.core.provider.j) this.f21547c;
                int i2 = this.b;
                Exception exc = (Exception) this.f21548d;
                byte[] bArr = (byte[]) this.f21549e;
                f1 f1Var = ((u0) jVar.f9835c).b;
                f fVar = f1Var.f21416g;
                a4 a4Var = f1Var.f21421l;
                h0 h0Var = f1Var.f21418i;
                if ((i2 == 200 || i2 == 204 || i2 == 304) && exc == null) {
                    q0 q0Var = f1Var.f21417h;
                    f1.b(q0Var);
                    q0Var.v.a(true);
                    if (bArr == null || bArr.length == 0) {
                        f1.d(h0Var);
                        h0Var.n.b("Deferred Deep Link response empty.");
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject(new String(bArr));
                            String strOptString = jSONObject.optString("deeplink", "");
                            if (!TextUtils.isEmpty(strOptString)) {
                                String strOptString2 = jSONObject.optString("gclid", "");
                                String strOptString3 = jSONObject.optString("gbraid", "");
                                String strOptString4 = jSONObject.optString("gad_source", "");
                                double dOptDouble = jSONObject.optDouble("timestamp", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                Bundle bundle = new Bundle();
                                if (zzqn.zza() && fVar.I(null, t.R0)) {
                                    f1.b(a4Var);
                                    if (!a4Var.E0(strOptString)) {
                                        f1.d(h0Var);
                                        h0Var.f21446j.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                                    } else {
                                        if (!TextUtils.isEmpty(strOptString3)) {
                                            bundle.putString("gbraid", strOptString3);
                                        }
                                        if (!TextUtils.isEmpty(strOptString4)) {
                                            bundle.putString("gad_source", strOptString4);
                                        }
                                    }
                                } else {
                                    f1.b(a4Var);
                                    if (!a4Var.E0(strOptString)) {
                                        f1.d(h0Var);
                                        h0Var.f21446j.a(strOptString2, "Deferred Deep Link validation failed. gclid, deep link", strOptString);
                                    }
                                }
                                if (zzqn.zza()) {
                                    fVar.I(null, t.R0);
                                }
                                bundle.putString("gclid", strOptString2);
                                bundle.putString("_cis", "ddp");
                                f1Var.p.b0(ComposeSessionReplayConstants.CSS.AUTO, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundle);
                                f1.b(a4Var);
                                if (!TextUtils.isEmpty(strOptString) && a4Var.g0(strOptString, dOptDouble)) {
                                    ((f1) a4Var.b).f21411a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                    break;
                                }
                            } else {
                                f1.d(h0Var);
                                h0Var.n.b("Deferred Deep Link is empty.");
                            }
                        } catch (JSONException e2) {
                            f1.d(h0Var);
                            h0Var.f21443g.c("Failed to parse the Deferred Deep Link response. exception", e2);
                            return;
                        }
                    }
                } else {
                    f1.d(h0Var);
                    h0Var.f21446j.a(Integer.valueOf(i2), "Network Request for Deferred Deep Link failed. response, exception", exc);
                }
                break;
            case 1:
                g gVar = (g) this.f21547c;
                int i3 = this.b;
                h0 h0Var2 = (h0) this.f21548d;
                Intent intent = (Intent) this.f21549e;
                g3 g3Var = (g3) ((Service) gVar.b);
                if (g3Var.zza(i3)) {
                    h0Var2.o.c("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i3));
                    gVar.h().o.b("Completed wakeful intent.");
                    g3Var.a(intent);
                }
                break;
            case 2:
                in.swiggy.android.food.utils.k kVar = (in.swiggy.android.food.utils.k) this.f21548d;
                View view = (View) this.f21549e;
                int i4 = this.b;
                if (kVar.f51100h == i4 && (filterGroupE = in.swiggy.android.food.utils.k.e(view)) != null) {
                    SwiggyCommonRecyclerView recyclerView = filterGroupE.getRecyclerView();
                    androidx.recyclerview.widget.w1 w1VarL = recyclerView.L(i4);
                    View view2 = w1VarL != null ? w1VarL.f11577a : null;
                    MoreFilterChip moreFilterChip = view2 instanceof MoreFilterChip ? (MoreFilterChip) view2 : null;
                    if (moreFilterChip == null) {
                        recyclerView.u0(i4);
                        androidx.core.view.z.a(recyclerView, new androidx.appcompat.widget.s0(recyclerView, recyclerView, i4, kVar));
                    } else {
                        kVar.f51100h = -1;
                        moreFilterChip.x();
                    }
                }
                break;
            default:
                ImageView imageView = (ImageView) this.f21548d;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                } else {
                    androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
                    ((ViewGroup.MarginLayoutParams) eVar).width = this.b;
                    imageView.setLayoutParams(eVar);
                    imageView.setImageDrawable((Drawable) this.f21549e);
                }
                break;
        }
    }

    public /* synthetic */ o2(int i2) {
        this.f21546a = i2;
    }
}
