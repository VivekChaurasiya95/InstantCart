package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.gms.internal.ads.zzazi;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbet;
import com.google.android.gms.internal.ads.zzbph;
import in.swiggy.android.commonapp_kit.feature.home.recordpermission.RecordPermissionDialog;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f20060a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f20061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f20062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f20063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f20064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f20065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f20066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f20067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f20068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f20069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f20070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f20071m;

    public /* synthetic */ b2(AppCompatActivity appCompatActivity, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str, SharedPreferences sharedPreferences, AppType appType, Function2 function2, BusinessLine businessLine, Function0 function0, boolean z, j9 j9Var, int i2) {
        this(appCompatActivity, kVar, aVar, str, sharedPreferences, appType, function2, (i2 & 128) != 0 ? BusinessLine.Food : businessLine, (i2 & 256) != 0 ? null : function0, (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? null : j9Var, new defpackage.h(23));
    }

    public static zzr e(Context context, com.google.android.gms.ads.g[] gVarArr) {
        for (com.google.android.gms.ads.g gVar : gVarArr) {
            if (gVar.equals(com.google.android.gms.ads.g.f20035i)) {
                return new zzr("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false);
            }
        }
        zzr zzrVar = new zzr(context, gVarArr);
        zzrVar.f20193j = false;
        return zzrVar;
    }

    public LinkedHashMap a() {
        if (((BusinessLine) this.f20068j) != BusinessLine.Instamart) {
            return new LinkedHashMap();
        }
        Pair pair = new Pair("bl", "IM");
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        Function0 function0 = (Function0) this.f20069k;
        ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
        aVar.getClass();
        return kotlin.collections.p0.i(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)));
    }

    public void b(com.airbnb.lottie.network.f fVar) {
        ThemeType themeType;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) this.f20063e;
        if (((Boolean) ((Function0) this.f20071m).invoke()).booleanValue()) {
            LinkedHashMap linkedHashMapA = a();
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.f20064f;
            String str = this.f20060a;
            ((in.swiggy.android.mxn.feature.floatingwidget.view.a) this.f20061c).getClass();
            ((in.swiggy.android.analytics.interfaces.a) this.f20064f).a(aVar.s(str, "impression-microphone-permission-card", "-", 9999, in.swiggy.android.searchutils.c.k(null, null), linkedHashMapA));
            String string = kVar.getString(in.swiggy.android.foodcommons.i.allow_access_to_mic_desc);
            String string2 = kVar.getString(in.swiggy.android.foodcommons.i.allow_access_to_mic_title);
            String string3 = kVar.getString(in.swiggy.android.foodcommons.i.allow);
            String string4 = kVar.getString(in.swiggy.android.foodcommons.i.deny);
            BusinessLine businessLine = (BusinessLine) this.f20068j;
            AppType appType = (AppType) this.f20066h;
            businessLine.getClass();
            appType.getClass();
            if (com.bumptech.glide.d.c0(appType) || businessLine == BusinessLine.Instamart) {
                themeType = ThemeType.INSTAMART_LIGHT;
            } else {
                themeType = com.bumptech.glide.d.h0(appType) ? ThemeType.TOING : ThemeType.DEFAULT;
            }
            CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string2, string, string3, string4, themeType, 768);
            try {
                in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, ((AppCompatActivity) this.f20062d).getSupportFragmentManager(), "dialog", false);
                customDialogV4N.Q = new in.swiggy.android.mndutils.n(this, fVar, false, 19);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("RecordAudioPermissionDelegate", e2);
            }
        }
    }

    public void c(com.airbnb.lottie.network.f fVar) {
        ThemeType themeType;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) this.f20063e;
        if (((Boolean) ((Function0) this.f20071m).invoke()).booleanValue()) {
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.f20064f;
            String str = this.f20060a;
            ((in.swiggy.android.mxn.feature.floatingwidget.view.a) this.f20061c).getClass();
            ((in.swiggy.android.analytics.interfaces.a) this.f20064f).a(aVar.s(str, "impression-microphone-permission-card-settings", "-", 9999, in.swiggy.android.searchutils.c.k(null, null), a()));
            String string = kVar.getString(in.swiggy.android.foodcommons.i.turn_on_mic);
            String string2 = kVar.getString(in.swiggy.android.foodcommons.i.turn_on_mic_description);
            String string3 = kVar.getString(in.swiggy.android.foodcommons.i.go_to_settings);
            String string4 = kVar.getString(in.swiggy.android.foodcommons.i.cancel);
            BusinessLine businessLine = (BusinessLine) this.f20068j;
            AppType appType = (AppType) this.f20066h;
            businessLine.getClass();
            appType.getClass();
            if (com.bumptech.glide.d.c0(appType) || businessLine == BusinessLine.Instamart) {
                themeType = ThemeType.INSTAMART_LIGHT;
            } else {
                themeType = com.bumptech.glide.d.h0(appType) ? ThemeType.TOING : ThemeType.DEFAULT;
            }
            themeType.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("mode", 2);
            bundle.putString("dialogTitleString", string);
            bundle.putInt("dialogMessageRid", -1);
            bundle.putString("dialogMessageString", string2);
            bundle.putString("positiveTextString", string3);
            bundle.putString("negativeTextString", string4);
            bundle.putString("neutralTextString", null);
            bundle.putBoolean("hideNegativeButton", false);
            bundle.putSerializable("themeType", themeType);
            RecordPermissionDialog recordPermissionDialog = new RecordPermissionDialog();
            recordPermissionDialog.setArguments(bundle);
            try {
                in.swiggy.android.dodineoutwidgets.di.a.M(recordPermissionDialog, ((AppCompatActivity) this.f20062d).getSupportFragmentManager(), "dialog", false);
                recordPermissionDialog.Q = new in.swiggy.android.web.intentChooser.a(19, this, fVar);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("RecordAudioPermissionDelegate", e2);
            }
        }
    }

    public void d() {
        IBinder windowToken;
        Function2 function2 = (Function2) this.f20067i;
        j9 j9Var = (j9) this.f20070l;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f20062d;
        if (((Boolean) ((Function0) this.f20071m).invoke()).booleanValue()) {
            Fragment fragmentFindFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag("VoiceSearchHalfCardFragment");
            VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = fragmentFindFragmentByTag instanceof VoiceSearchHalfCardFragment ? (VoiceSearchHalfCardFragment) fragmentFindFragmentByTag : null;
            if (voiceSearchHalfCardFragment != null) {
                if (j9Var == null || voiceSearchHalfCardFragment.y1 != j9Var || voiceSearchHalfCardFragment.isRemoving() || voiceSearchHalfCardFragment.isDetached()) {
                    return;
                }
                function2.getClass();
                voiceSearchHalfCardFragment.d2 = function2;
                return;
            }
            View rootView = appCompatActivity.getWindow().getDecorView().getRootView();
            if (rootView != null && rootView.getWindowToken() != null && (windowToken = rootView.getWindowToken()) != null) {
                Object systemService = appCompatActivity.getSystemService("input_method");
                systemService.getClass();
                ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
            }
            in.swiggy.android.commonapp.navigator.e eVar = VoiceSearchHalfCardFragment.m2;
            String str = this.f20060a;
            ((in.swiggy.android.mxn.feature.floatingwidget.view.a) this.f20061c).getClass();
            boolean z = ((BusinessLine) this.f20068j) == BusinessLine.Instamart;
            Function0 function0 = (Function0) this.f20069k;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            boolean z2 = this.b;
            eVar.getClass();
            str.getClass();
            function2.getClass();
            VoiceSearchHalfCardFragment voiceSearchHalfCardFragment2 = new VoiceSearchHalfCardFragment();
            voiceSearchHalfCardFragment2.H1(false, false, true, true);
            kotlin.reflect.k[] kVarArr = VoiceSearchHalfCardFragment.n2;
            voiceSearchHalfCardFragment2.a2.O(voiceSearchHalfCardFragment2, kVarArr[0], str);
            voiceSearchHalfCardFragment2.d2 = function2;
            voiceSearchHalfCardFragment2.b2.O(voiceSearchHalfCardFragment2, kVarArr[1], Boolean.valueOf(z));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            voiceSearchHalfCardFragment2.c2.O(voiceSearchHalfCardFragment2, kVarArr[2], arrayList);
            voiceSearchHalfCardFragment2.e2.O(voiceSearchHalfCardFragment2, kVarArr[3], Boolean.valueOf(z2));
            voiceSearchHalfCardFragment2.Z1.getClass();
            voiceSearchHalfCardFragment2.y1 = j9Var;
            androidx.fragment.app.q1 q1VarBeginTransaction = appCompatActivity.getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.g(0, voiceSearchHalfCardFragment2, "VoiceSearchHalfCardFragment", 1);
            q1VarBeginTransaction.f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f2 A[Catch: RemoteException -> 0x00f0, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x00f0, blocks: (B:27:0x00be, B:29:0x00c4, B:31:0x00d2, B:33:0x00e4, B:36:0x00f2), top: B:50:0x00be, outer: #1 }] */
    public void f(z1 z1Var) {
        com.google.android.gms.ads.j jVar = (com.google.android.gms.ads.j) this.f20071m;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (((j0) this.f20069k) == null) {
                if (((com.google.android.gms.ads.g[]) this.f20067i) == null || this.f20060a == null) {
                    throw new IllegalStateException("The ad size and ad unit ID must be set before loadAd is called.");
                }
                Context context = jVar.getContext();
                zzr zzrVarE = e(context, (com.google.android.gms.ads.g[]) this.f20067i);
                j0 j0Var = "search_v2".equals(zzrVarE.f20185a) ? (j0) new i(u.f20132e.b, context, zzrVarE, this.f20060a).d(context, false) : (j0) new g(u.f20132e.b, context, zzrVarE, this.f20060a, (zzbph) this.f20061c).d(context, false);
                this.f20069k = j0Var;
                j0Var.j(new o2((a2) this.f20064f));
                com.google.ads.mediation.b bVar = (com.google.ads.mediation.b) this.f20065g;
                if (bVar != null) {
                    ((j0) this.f20069k).j0(new s(bVar));
                }
                com.google.android.gms.ads.admanager.e eVar = (com.google.android.gms.ads.admanager.e) this.f20068j;
                if (eVar != null) {
                    ((j0) this.f20069k).s(new zzazi(eVar));
                }
                com.google.android.gms.ads.x xVar = (com.google.android.gms.ads.x) this.f20070l;
                if (xVar != null) {
                    ((j0) this.f20069k).e0(new zzfw(xVar));
                }
                ((j0) this.f20069k).w(new n2());
                ((j0) this.f20069k).A0(this.b);
                j0 j0Var2 = (j0) this.f20069k;
                if (j0Var2 != null) {
                    try {
                        com.google.android.gms.dynamic.a aVarZzn = j0Var2.zzn();
                        if (aVarZzn != null) {
                            if (((Boolean) zzbet.zzf.zze()).booleanValue()) {
                                if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzlw)).booleanValue()) {
                                    com.google.android.gms.ads.internal.util.client.c.f20218a.post(new androidx.camera.core.impl.utils.futures.j(6, this, aVarZzn));
                                } else {
                                    jVar.addView((View) com.google.android.gms.dynamic.b.k(aVarZzn));
                                }
                            } else {
                                jVar.addView((View) com.google.android.gms.dynamic.b.k(aVarZzn));
                            }
                        }
                    } catch (RemoteException e2) {
                        com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
                    }
                }
            }
            z1Var.f20157j = jCurrentTimeMillis;
            j0 j0Var3 = (j0) this.f20069k;
            if (j0Var3 == null) {
                throw null;
            }
            r2 r2Var = (r2) this.f20062d;
            Context context2 = jVar.getContext();
            r2Var.getClass();
            j0Var3.t(r2.a(context2, z1Var));
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e3);
        }
    }

    public void g(com.google.ads.mediation.b bVar) {
        try {
            this.f20065g = bVar;
            j0 j0Var = (j0) this.f20069k;
            if (j0Var != null) {
                j0Var.j0(bVar != null ? new s(bVar) : null);
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    public void h(com.google.android.gms.ads.g... gVarArr) {
        com.google.android.gms.ads.j jVar = (com.google.android.gms.ads.j) this.f20071m;
        this.f20067i = gVarArr;
        try {
            j0 j0Var = (j0) this.f20069k;
            if (j0Var != null) {
                j0Var.l(e(jVar.getContext(), (com.google.android.gms.ads.g[]) this.f20067i));
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
        jVar.requestLayout();
    }

    public void i(com.google.android.gms.ads.admanager.e eVar) {
        try {
            this.f20068j = eVar;
            j0 j0Var = (j0) this.f20069k;
            if (j0Var != null) {
                j0Var.s(eVar != null ? new zzazi(eVar) : null);
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    public b2(AppCompatActivity appCompatActivity, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str, SharedPreferences sharedPreferences, AppType appType, Function2 function2, BusinessLine businessLine, Function0 function0, boolean z, j9 j9Var, Function0 function1) {
        appCompatActivity.getClass();
        kVar.getClass();
        aVar.getClass();
        str.getClass();
        sharedPreferences.getClass();
        appType.getClass();
        function2.getClass();
        businessLine.getClass();
        this.f20061c = new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 5);
        this.f20062d = appCompatActivity;
        this.f20063e = kVar;
        this.f20064f = aVar;
        this.f20060a = str;
        this.f20065g = sharedPreferences;
        this.f20066h = appType;
        this.f20067i = function2;
        this.f20068j = businessLine;
        this.f20069k = function0;
        this.b = z;
        this.f20070l = j9Var;
        this.f20071m = function1;
    }
}
