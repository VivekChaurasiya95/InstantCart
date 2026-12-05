package in.swiggy.android.track.v4.deeplink.impl;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Parcelable;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.squareup.wire.AnyMessage;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.track.v4.deeplink.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66793a;
    public Object b;

    public a(TrackOrderActivity trackOrderActivity) {
        this.f66793a = 4;
        trackOrderActivity.getClass();
        this.b = trackOrderActivity;
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final void a(g0 g0Var, AnyMessage anyMessage, Parcelable parcelable) {
        Activity activity;
        String str;
        String strD;
        String string;
        boolean z = false;
        String strQueryParameter = null;
        switch (this.f66793a) {
            case 0:
                HttpUrl httpUrl = g0Var.b;
                strQueryParameter = httpUrl != null ? httpUrl.queryParameter("phoneNumber") : null;
                in.swiggy.android.track.v4.service.d dVar = (in.swiggy.android.track.v4.service.d) this.b;
                boolean zO = com.facebook.appevents.j.O(dVar.f67144e.getValue("use_dial_intent_android"), true);
                TrackOrderActivity trackOrderActivity = dVar.f67141a;
                in.swiggy.android.permission.b bVar = trackOrderActivity.M;
                bVar.getClass();
                try {
                    if (zO) {
                        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + strQueryParameter));
                        if (intent.resolveActivity(trackOrderActivity.getPackageManager()) != null) {
                            trackOrderActivity.startActivity(intent);
                        } else {
                            in.swiggy.android.listingkit.e.S(trackOrderActivity, strQueryParameter, bVar);
                        }
                    } else {
                        in.swiggy.android.listingkit.e.S(trackOrderActivity, strQueryParameter, bVar);
                    }
                    return;
                } catch (Exception e2) {
                    w.l("TrackGeneralServiceExtension", e2);
                    return;
                }
            case 1:
                HttpUrl httpUrl2 = g0Var.b;
                String strQueryParameter2 = httpUrl2 != null ? httpUrl2.queryParameter("share-text") : null;
                if (strQueryParameter2 != null) {
                    in.swiggy.android.track.v4.service.d dVar2 = (in.swiggy.android.track.v4.service.d) this.b;
                    if (dVar2 == null) {
                        Intrinsics.l("trackActivityService");
                        throw null;
                    }
                    TrackOrderActivity trackOrderActivity2 = dVar2.f67141a;
                    trackOrderActivity2.getClass();
                    Intent action = new Intent().setAction("android.intent.action.SEND");
                    action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", trackOrderActivity2.getPackageName());
                    action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", trackOrderActivity2.getPackageName());
                    action.addFlags(524288);
                    Context baseContext = trackOrderActivity2;
                    while (true) {
                        if (!(baseContext instanceof ContextWrapper)) {
                            activity = null;
                        } else if (baseContext instanceof Activity) {
                            activity = (Activity) baseContext;
                        } else {
                            baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        }
                    }
                    if (activity != null) {
                        ComponentName componentName = activity.getComponentName();
                        action.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
                        action.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
                    }
                    action.setType("text/plain");
                    action.putExtra("android.intent.extra.TEXT", (CharSequence) strQueryParameter2);
                    action.setAction("android.intent.action.SEND");
                    action.removeExtra("android.intent.extra.STREAM");
                    action.setClipData(null);
                    action.setFlags(action.getFlags() & (-2));
                    trackOrderActivity2.startActivity(Intent.createChooser(action, null));
                    return;
                }
                return;
            case 2:
                HttpUrl httpUrl3 = g0Var.b;
                String strQueryParameter3 = httpUrl3 != null ? httpUrl3.queryParameter("issueId") : null;
                String strQueryParameter4 = httpUrl3 != null ? httpUrl3.queryParameter("transactionId") : null;
                String strQueryParameter5 = httpUrl3 != null ? httpUrl3.queryParameter("orderId") : null;
                in.swiggy.android.track.v4.service.d dVar3 = (in.swiggy.android.track.v4.service.d) this.b;
                if (dVar3 == null) {
                    Intrinsics.l("trackActivityService");
                    throw null;
                }
                str = strQueryParameter4 != null ? strQueryParameter4 : "";
                in.swiggy.android.track.v4.repository.e eVar = dVar3.f67145f;
                TrackOrderActivity trackOrderActivity3 = dVar3.f67141a;
                String strF = p.f(strQueryParameter3);
                if (strF == null) {
                    dVar3.init(trackOrderActivity3);
                    SharedPreferences sharedPreferences = dVar3.f67142c;
                    if (strQueryParameter5 == null) {
                        strQueryParameter5 = eVar.f66964a;
                    }
                    LynxData lynxDataA = in.swiggy.android.track.payOnDelivery.a.a(sharedPreferences, strQueryParameter5, 9104, str, eVar.b == TrackOrderType.INSTAMART);
                    int requestCode = lynxDataA.getRequestCode();
                    Intent intent2 = new Intent(trackOrderActivity3, (Class<?>) LynxActivity.class);
                    intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxDataA, false, null, null, null, null, null, 126).b());
                    if (requestCode == -9) {
                        trackOrderActivity3.startActivity(intent2, null);
                        return;
                    } else {
                        trackOrderActivity3.startActivityForResult(intent2, requestCode, null);
                        return;
                    }
                }
                in.swiggy.android.navigation.a aVar = dVar3.b;
                String str2 = eVar.f66964a;
                aVar.getClass();
                trackOrderActivity3.getClass();
                str2.getClass();
                LynxData lynxData = new LynxData(com.airbnb.lottie.compose.a.n(aVar.f60181a.o, "&issueId=", strF, "&orderId=", str2), false, 0, null, null, null, false, null, 254, null);
                int requestCode2 = lynxData.getRequestCode();
                Intent intent3 = new Intent(trackOrderActivity3, (Class<?>) LynxActivity.class);
                intent3.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                if (requestCode2 == -9) {
                    trackOrderActivity3.startActivity(intent3, null);
                    return;
                } else {
                    trackOrderActivity3.startActivityForResult(intent3, requestCode2, null);
                    return;
                }
            case 3:
                HttpUrl httpUrl4 = g0Var.b;
                String strQueryParameter6 = httpUrl4 != null ? httpUrl4.queryParameter("recipientName") : null;
                if (strQueryParameter6 == null) {
                    strQueryParameter6 = "";
                }
                String strQueryParameter7 = httpUrl4 != null ? httpUrl4.queryParameter(EntityTileTextContainer.RX_NAME) : null;
                if (strQueryParameter7 == null) {
                    strQueryParameter7 = "";
                }
                String strQueryParameter8 = httpUrl4 != null ? httpUrl4.queryParameter("sharingLink") : null;
                str = strQueryParameter8 != null ? strQueryParameter8 : "";
                boolean z2 = Boolean.parseBoolean(httpUrl4 != null ? httpUrl4.queryParameter("isOFO") : null);
                in.swiggy.android.track.v4.service.d dVar4 = (in.swiggy.android.track.v4.service.d) this.b;
                if (dVar4 == null) {
                    Intrinsics.l("trackActivityService");
                    throw null;
                }
                TrackOrderActivity trackOrderActivity4 = dVar4.f67141a;
                in.swiggy.android.mvvm.services.k kVar = dVar4.f67143d;
                if (z2) {
                    strD = kVar.d(in.swiggy.android.track.n.ofo_share_message_format_s_s_s, strQueryParameter6, strQueryParameter7, str);
                    string = kVar.getString(in.swiggy.android.payment.f.something_went_wrong_try_again);
                } else {
                    strD = kVar.d(in.swiggy.android.track.n.gifting_share_message_format, str);
                    string = kVar.getString(in.swiggy.android.track.n.gifting_share_fallback_msg);
                    strQueryParameter = "com.whatsapp";
                }
                String string2 = string;
                String str3 = strD;
                in.swiggy.android.track.utils.b bVar2 = in.swiggy.android.track.utils.b.f66413a;
                trackOrderActivity4.getClass();
                str3.getClass();
                Intent intent4 = new Intent("android.intent.action.SEND");
                intent4.setType("text/plain");
                if (strQueryParameter != null) {
                    intent4.setPackage(strQueryParameter);
                }
                intent4.putExtra("android.intent.extra.TEXT", str3);
                try {
                    trackOrderActivity4.startActivity(intent4);
                    z = true;
                } catch (Exception e3) {
                    w.l(in.swiggy.android.track.utils.b.b, e3);
                }
                if (com.facebook.appevents.j.C(Boolean.valueOf(z))) {
                    try {
                        Object systemService = trackOrderActivity4.getSystemService("clipboard");
                        systemService.getClass();
                        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str3, str3));
                        string2 = kVar.getString(in.swiggy.android.track.n.gifting_share_copied_to_clipboard_msg);
                        break;
                    } catch (Exception e4) {
                        w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, e4);
                    }
                    trackOrderActivity4.T0(string2);
                    return;
                }
                return;
            default:
                ((TrackOrderActivity) this.b).onBackPressed();
                return;
        }
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final boolean b(g0 g0Var) {
        switch (this.f66793a) {
            case 0:
                ArrayList arrayList = g0Var.f31973d;
                return in.swiggy.android.feature.egregiouscart.d.s0(arrayList) && Intrinsics.e(arrayList.get(1), "call-intent");
            case 1:
                ArrayList arrayList2 = g0Var.f31973d;
                return in.swiggy.android.feature.egregiouscart.d.s0(arrayList2) && Intrinsics.e(arrayList2.get(1), "open-share-sheet");
            case 2:
                ArrayList arrayList3 = g0Var.f31973d;
                return in.swiggy.android.feature.egregiouscart.d.s0(arrayList3) && Intrinsics.e(arrayList3.get(1), "pay-now");
            case 3:
                ArrayList arrayList4 = g0Var.f31973d;
                return in.swiggy.android.feature.egregiouscart.d.s0(arrayList4) && Intrinsics.e(arrayList4.get(1), "share-gift");
            default:
                ArrayList arrayList5 = g0Var.f31973d;
                return in.swiggy.android.feature.egregiouscart.d.s0(arrayList5) && Intrinsics.e(arrayList5.get(1), "close");
        }
    }

    public /* synthetic */ a(int i2) {
        this.f66793a = i2;
    }

    public a(in.swiggy.android.track.v4.service.d dVar) {
        this.f66793a = 0;
        dVar.getClass();
        this.b = dVar;
    }
}
