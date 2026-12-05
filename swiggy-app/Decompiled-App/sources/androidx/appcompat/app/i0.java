package androidx.appcompat.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import com.google.android.exoplayer2.x1;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f266a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i0(Object obj, int i2) {
        this.f266a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i2 = this.f266a;
        int i3 = 4;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((j0) obj).f();
                break;
            case 1:
                x1 x1Var = (x1) obj;
                x1Var.b.post(new com.appsflyer.internal.i(x1Var, i3));
                break;
            case 2:
                com.google.android.exoplayer2.util.r rVar = (com.google.android.exoplayer2.util.r) obj;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    i3 = 0;
                } else {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            i3 = 1;
                        } else {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i3 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        break;
                                    case 13:
                                        i3 = 5;
                                        break;
                                    case 16:
                                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                                    default:
                                        i3 = 6;
                                        break;
                                    case 18:
                                        i3 = 2;
                                        break;
                                    case 20:
                                        if (com.google.android.exoplayer2.util.x.f19759a >= 29) {
                                            i3 = 9;
                                        } else {
                                            i3 = 0;
                                        }
                                        break;
                                }
                            } else if (type == 1) {
                                i3 = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i3 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        break;
                                    case 13:
                                        i3 = 5;
                                        break;
                                    case 16:
                                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                                    default:
                                        i3 = 6;
                                        break;
                                    case 18:
                                        i3 = 2;
                                        break;
                                    case 20:
                                        if (com.google.android.exoplayer2.util.x.f19759a >= 29) {
                                            i3 = 9;
                                        } else {
                                            i3 = 0;
                                        }
                                        break;
                                }
                            } else if (type != 6) {
                                i3 = type != 9 ? 8 : 7;
                            } else {
                                i3 = 5;
                            }
                        }
                    } catch (SecurityException unused) {
                    }
                }
                int i4 = com.google.android.exoplayer2.util.x.f19759a;
                if (i4 >= 29 && i3 == 5) {
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                        telephonyManager.getClass();
                        com.google.android.exoplayer2.util.q qVar = new com.google.android.exoplayer2.util.q(rVar);
                        if (i4 < 31) {
                            telephonyManager.listen(qVar, 1);
                        } else {
                            telephonyManager.listen(qVar, 1048576);
                        }
                        telephonyManager.listen(qVar, 0);
                        break;
                    } catch (RuntimeException unused2) {
                    }
                }
                com.google.android.exoplayer2.util.r.a(rVar, i3);
                break;
            default:
                JSONObject jSONObject = new JSONObject();
                Bundle bundleExtra = intent.getBundleExtra("event_args");
                if (bundleExtra != null) {
                    for (String str : bundleExtra.keySet()) {
                        try {
                            jSONObject.put(str, bundleExtra.get(str));
                        } catch (JSONException e2) {
                            coil3.svg.internal.a.x("MixpanelAPI.AL", "failed to add key \"" + str + "\" to properties for tracking bolts event", e2);
                        }
                    }
                }
                com.mixpanel.android.mpmetrics.t tVar = (com.mixpanel.android.mpmetrics.t) obj;
                String str2 = "$" + intent.getStringExtra("event_name");
                if (!tVar.h()) {
                    tVar.m(str2, jSONObject, false);
                    break;
                }
                break;
        }
    }
}
