package androidx.activity.compose;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.PhoneNumberUtils;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.a1;
import androidx.compose.runtime.h1;
import com.moengage.pushbase.internal.activity.PermissionActivity;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$PermissionEvent;
import in.swiggy.android.print.PrintDocumentActivity;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.android.tejas.print.data.FileInfo;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.android.track.editreceiverdetails.data.FieldUpdateState;
import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements androidx.activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f131a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f131a = i2;
        this.b = obj;
    }

    @Override // androidx.activity.result.a
    public final void a(Object obj) {
        int i2 = this.f131a;
        String strSubstring = null;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Function1) ((h1) obj2).getValue()).invoke(obj);
                return;
            case 1:
                PermissionActivity permissionActivity = (PermissionActivity) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = PermissionActivity.f24674k;
                try {
                    com.moengage.core.internal.global.b.a().execute(new androidx.camera.camera2.internal.i(zBooleanValue));
                    if (zBooleanValue) {
                        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(0, null, null, new com.moengage.pushbase.internal.activity.a(permissionActivity, 7), 7);
                        Context applicationContext = permissionActivity.getApplicationContext();
                        applicationContext.getClass();
                        com.facebook.appevents.c.K(applicationContext, permissionActivity.getIntent().getExtras());
                    } else {
                        Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(0, null, null, new com.moengage.pushbase.internal.activity.a(permissionActivity, 8), 7);
                        Context applicationContext2 = permissionActivity.getApplicationContext();
                        applicationContext2.getClass();
                        com.facebook.appevents.c.J(applicationContext2, permissionActivity.getIntent().getExtras());
                    }
                    Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.pushbase.internal.activity.a(permissionActivity, 9), 7);
                    permissionActivity.finish();
                    return;
                } catch (Throwable th) {
                    Lazy lazy4 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th, null, new com.moengage.pushbase.internal.activity.a(permissionActivity, 10), 4);
                    return;
                }
            case 2:
                SeoDeeplinkCoordinatorActivity seoDeeplinkCoordinatorActivity = (SeoDeeplinkCoordinatorActivity) obj2;
                Lazy lazy5 = seoDeeplinkCoordinatorActivity.o;
                Lazy lazy6 = seoDeeplinkCoordinatorActivity.p;
                Lazy lazy7 = seoDeeplinkCoordinatorActivity.r;
                ActivityResult activityResult = (ActivityResult) obj;
                int i4 = SeoDeeplinkCoordinatorActivity.t;
                activityResult.getClass();
                if (activityResult.f189a != -1) {
                    seoDeeplinkCoordinatorActivity.finish();
                    return;
                }
                String str = (String) seoDeeplinkCoordinatorActivity.f41436l.getF87262a();
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1110791136) {
                        if (iHashCode != -906336856) {
                            if (iHashCode == 3347807 && str.equals("menu")) {
                                Intent intent = (Intent) seoDeeplinkCoordinatorActivity.q.getF87262a();
                                if (intent != null) {
                                    seoDeeplinkCoordinatorActivity.startActivity(intent);
                                } else {
                                    String str2 = (String) lazy5.getF87262a();
                                    if (str2 == null || str2.length() == 0) {
                                        String str3 = (String) lazy6.getF87262a();
                                        if (str3 != null && str3.length() != 0) {
                                            PostableMenuRequest postableMenuRequest = new PostableMenuRequest((String) lazy6.getF87262a(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554430);
                                            Intent intent2 = new Intent(seoDeeplinkCoordinatorActivity, (Class<?>) MenuV2Activity.class);
                                            intent2.putExtra("postable_data", postableMenuRequest);
                                            intent2.putExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "0010");
                                            intent2.putExtra("resolveMenuRestaurantName", (String) lazy6.getF87262a());
                                            intent2.putExtra("is_seo_flow", true);
                                            String str4 = (String) lazy7.getF87262a();
                                            if (str4 != null) {
                                                intent2.putExtra("launchReferrer", str4);
                                            }
                                            intent2.putExtra("menu_nav_start_uptime_ms", SystemClock.uptimeMillis());
                                            seoDeeplinkCoordinatorActivity.startActivity(intent2);
                                        }
                                    } else {
                                        Intent intent3 = new Intent(seoDeeplinkCoordinatorActivity, (Class<?>) MenuV2Activity.class);
                                        intent3.putExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, (String) lazy5.getF87262a());
                                        intent3.putExtra("is_seo_flow", true);
                                        String str5 = (String) lazy7.getF87262a();
                                        if (str5 != null) {
                                            intent3.putExtra("launchReferrer", str5);
                                        }
                                        intent3.putExtra("menu_nav_start_uptime_ms", SystemClock.uptimeMillis());
                                        seoDeeplinkCoordinatorActivity.startActivity(intent3);
                                    }
                                }
                            }
                        } else if (str.equals("search")) {
                            Bundle bundleG = a1.g("landingActivity", "explore", "screenSource", "food");
                            bundleG.putString("query", (String) seoDeeplinkCoordinatorActivity.n.getF87262a());
                            bundleG.putBoolean("showIntentLocation", true);
                            bundleG.putBoolean("is_seo_flow", true);
                            String str6 = (String) lazy7.getF87262a();
                            if (str6 != null) {
                                bundleG.putString("launchReferrer", str6);
                            }
                            in.swiggy.android.commonapp.navigator.l lVar = new in.swiggy.android.commonapp.navigator.l(bundleG, null, null, 603979776, 22);
                            Optional optional = seoDeeplinkCoordinatorActivity.f41435k;
                            if (optional == null) {
                                Intrinsics.l("searchLaunchIntentProvider");
                                throw null;
                            }
                            seoDeeplinkCoordinatorActivity.startActivity(org.slf4j.helpers.g.q(seoDeeplinkCoordinatorActivity, lVar, (in.swiggy.android.commonapp.navigator.k) in.swiggy.android.instamart_widgets.di.b.R(optional)));
                        }
                    } else if (str.equals("food_home")) {
                        Intent intent4 = new Intent(seoDeeplinkCoordinatorActivity, (Class<?>) HomeActivity.class);
                        intent4.setFlags(603979776);
                        String str7 = (String) lazy7.getF87262a();
                        if (str7 != null) {
                            intent4.setData(Uri.parse(str7));
                            intent4.putExtra("launchReferrer", str7);
                            intent4.putExtra("deeplink", str7);
                        }
                        intent4.putExtra("landingActivity", "restaurantList");
                        intent4.putExtra("showIntentLocation", true);
                        intent4.putExtra("is_seo_flow", true);
                        seoDeeplinkCoordinatorActivity.startActivity(intent4);
                    }
                }
                seoDeeplinkCoordinatorActivity.finish();
                return;
            case 3:
                in.swiggy.android.notificationkit.utils.j jVar = (in.swiggy.android.notificationkit.utils.j) obj2;
                DoDigitalMenuActivity doDigitalMenuActivity = (DoDigitalMenuActivity) jVar.b;
                in.swiggy.android.notificationkit.utils.i iVarA = com.google.android.gms.common.wrappers.b.a(doDigitalMenuActivity);
                LiveUpdateTracker$PermissionEvent liveUpdateTracker$PermissionEvent = ((Boolean) obj).booleanValue() ? LiveUpdateTracker$PermissionEvent.GRANTED : LiveUpdateTracker$PermissionEvent.DENIED;
                Context applicationContext3 = doDigitalMenuActivity.getApplicationContext();
                applicationContext3.getClass();
                com.bumptech.glide.d.H(applicationContext3, new in.swiggy.android.notificationkit.pushnotification.k(liveUpdateTracker$PermissionEvent, iVarA));
                ((in.swiggy.android.dodigitalmenu.liveupdate.c) jVar.f60455c).invoke(iVarA);
                return;
            case 4:
                ((Function1) obj2).invoke(Boolean.valueOf(((ActivityResult) obj).f189a == -1));
                return;
            case 5:
                PrintDocumentActivity printDocumentActivity = (PrintDocumentActivity) obj2;
                ActivityResult activityResult2 = (ActivityResult) obj;
                int i5 = PrintDocumentActivity.E;
                activityResult2.getClass();
                if (activityResult2.f189a != -1) {
                    printDocumentActivity.finish();
                    return;
                }
                Intent intent5 = activityResult2.b;
                if (intent5 != null) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        ClipData clipData = intent5.getClipData();
                        if (clipData != null) {
                            int itemCount = clipData.getItemCount();
                            for (int i6 = 0; i6 < itemCount; i6++) {
                                Uri uri = clipData.getItemAt(i6).getUri();
                                if (uri != null) {
                                    String string = UUID.randomUUID().toString();
                                    string.getClass();
                                    String strW0 = printDocumentActivity.W0(uri);
                                    String type = printDocumentActivity.getContentResolver().getType(uri);
                                    arrayList.add(new FileInfo(string, uri, strW0, type == null ? Constants.Network.ContentType.OCTET_STREAM : type, null, null, null));
                                }
                            }
                        } else {
                            Uri data = intent5.getData();
                            if (data != null) {
                                String string2 = UUID.randomUUID().toString();
                                string2.getClass();
                                String strW1 = printDocumentActivity.W0(data);
                                String type2 = printDocumentActivity.getContentResolver().getType(data);
                                if (type2 == null) {
                                    type2 = Constants.Network.ContentType.OCTET_STREAM;
                                }
                                arrayList.add(new FileInfo(string2, data, strW1, type2, null, null, null));
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        printDocumentActivity.c1(new ArrayList(arrayList));
                        return;
                    } catch (Exception e2) {
                        in.swiggy.android.analytics.newrelic.b bVarY0 = printDocumentActivity.Y0();
                        Pair pair = new Pair("exception_source", "pickFile_result");
                        String message = e2.getMessage();
                        if (message == null) {
                            message = e2.getClass().getSimpleName();
                        }
                        bVarY0.h("print_activity_exception", p0.g(pair, new Pair("error_message", message)));
                        printDocumentActivity.d1("system error", "Sorry! File upload failed", "We failed to upload your file because of system error. Please try uploading again");
                        return;
                    }
                }
                return;
            default:
                EditReceiverDetailsFragment editReceiverDetailsFragment = (EditReceiverDetailsFragment) obj2;
                ActivityResult activityResult3 = (ActivityResult) obj;
                int i7 = EditReceiverDetailsFragment.C1;
                activityResult3.getClass();
                if (activityResult3.f189a == -1) {
                    Pair pairR = in.swiggy.android.commons.utils.c.R(editReceiverDetailsFragment.getActivity(), activityResult3.b);
                    in.swiggy.android.track.editreceiverdetails.viewmodel.b bVar = (in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1();
                    q0 q0Var = bVar.r;
                    q0 q0Var2 = bVar.q;
                    try {
                        String strStripSeparators = PhoneNumberUtils.stripSeparators((String) pairR.b);
                        if (strStripSeparators != null) {
                            strSubstring = strStripSeparators.length() > 10 ? strStripSeparators.substring(strStripSeparators.length() - 10) : strStripSeparators;
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    String str8 = (String) pairR.f87263a;
                    if (str8 != null) {
                        q0Var2.k(((FieldUpdateState) q0Var2.getValue()).copy(in.swiggy.android.composer.common.generictextfield.data.a.a(((FieldUpdateState) q0Var2.getValue()).getFieldState(), str8, in.swiggy.android.track.editreceiverdetails.viewmodel.b.a4(str8), 190), !str8.equals(bVar.f66350g)));
                    }
                    if (strSubstring != null) {
                        q0Var.k(((FieldUpdateState) q0Var.getValue()).copy(in.swiggy.android.composer.common.generictextfield.data.a.a(((FieldUpdateState) q0Var.getValue()).getFieldState(), strSubstring, in.swiggy.android.track.editreceiverdetails.viewmodel.b.b4(strSubstring), 190), !strSubstring.equals(bVar.f66351h)));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
