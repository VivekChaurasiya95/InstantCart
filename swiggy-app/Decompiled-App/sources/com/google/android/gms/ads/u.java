package com.google.android.gms.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.q1;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.client.zzv;
import com.google.android.gms.internal.ads.zzaym;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s1 f20267a;
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f20268c;

    public u(s1 s1Var) {
        this.f20267a = s1Var;
        if (s1Var != null) {
            try {
                q1 q1Var = (q1) s1Var;
                Parcel parcelZzda = q1Var.zzda(3, q1Var.zza());
                ArrayList<zzv> arrayListCreateTypedArrayList = parcelZzda.createTypedArrayList(zzv.CREATOR);
                parcelZzda.recycle();
                if (arrayListCreateTypedArrayList != null) {
                    for (zzv zzvVar : arrayListCreateTypedArrayList) {
                        i iVar = zzvVar != null ? new i(zzvVar) : null;
                        if (iVar != null) {
                            this.b.add(iVar);
                        }
                    }
                }
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.d("Could not forward getAdapterResponseInfo to ResponseInfo.", e2);
            }
        }
        s1 s1Var2 = this.f20267a;
        if (s1Var2 == null) {
            return;
        }
        try {
            q1 q1Var2 = (q1) s1Var2;
            Parcel parcelZzda2 = q1Var2.zzda(4, q1Var2.zza());
            zzv zzvVar2 = (zzv) zzaym.zza(parcelZzda2, zzv.CREATOR);
            parcelZzda2.recycle();
            if (zzvVar2 != null) {
                this.f20268c = new i(zzvVar2);
            }
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.e.d("Could not forward getLoadedAdapterResponse to ResponseInfo.", e3);
        }
    }

    public final JSONObject a() throws JSONException {
        String string;
        Bundle bundle;
        JSONObject jSONObject = new JSONObject();
        String str = null;
        s1 s1Var = this.f20267a;
        if (s1Var != null) {
            try {
                q1 q1Var = (q1) s1Var;
                Parcel parcelZzda = q1Var.zzda(2, q1Var.zza());
                string = parcelZzda.readString();
                parcelZzda.recycle();
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.d("Could not forward getResponseId to ResponseInfo.", e2);
                string = null;
            }
        } else {
            string = null;
        }
        if (string == null) {
            jSONObject.put("Response ID", "null");
        } else {
            jSONObject.put("Response ID", string);
        }
        if (s1Var != null) {
            try {
                q1 q1Var2 = (q1) s1Var;
                Parcel parcelZzda2 = q1Var2.zzda(1, q1Var2.zza());
                String string2 = parcelZzda2.readString();
                parcelZzda2.recycle();
                str = string2;
            } catch (RemoteException e3) {
                com.google.android.gms.ads.internal.util.client.e.d("Could not forward getMediationAdapterClassName to ResponseInfo.", e3);
            }
        }
        if (str == null) {
            jSONObject.put("Mediation Adapter Class Name", "null");
        } else {
            jSONObject.put("Mediation Adapter Class Name", str);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            jSONArray.put(((i) it.next()).a());
        }
        jSONObject.put("Adapter Responses", jSONArray);
        i iVar = this.f20268c;
        if (iVar != null) {
            jSONObject.put("Loaded Adapter Response", iVar.a());
        }
        if (s1Var != null) {
            try {
                q1 q1Var3 = (q1) s1Var;
                Parcel parcelZzda3 = q1Var3.zzda(5, q1Var3.zza());
                bundle = (Bundle) zzaym.zza(parcelZzda3, Bundle.CREATOR);
                parcelZzda3.recycle();
            } catch (RemoteException e4) {
                com.google.android.gms.ads.internal.util.client.e.d("Could not forward getResponseExtras to ResponseInfo.", e4);
                bundle = new Bundle();
            }
        } else {
            bundle = new Bundle();
        }
        if (bundle != null) {
            jSONObject.put("Response Extras", com.google.android.gms.ads.internal.client.u.f20132e.f20133a.f(bundle));
        }
        return jSONObject;
    }

    public final String toString() {
        try {
            return JSONObjectInstrumentation.toString(a(), 2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
