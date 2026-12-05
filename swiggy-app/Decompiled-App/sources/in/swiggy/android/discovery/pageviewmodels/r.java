package in.swiggy.android.discovery.pageviewmodels;

import androidx.databinding.ObservableBoolean;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.feature.appUpdate.AppUpdatePopupState;
import in.swiggy.android.mvvm.home.d1;
import in.swiggy.android.overlay.data.OverlayType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final void a(final in.swiggy.android.mvvm.home.viewmodel.w wVar, final boolean z, final boolean z2) {
        if (!wVar.g5().e()) {
            wVar.R4().a(new in.swiggy.android.mvvm.home.u(z2, z));
            if (z) {
                wVar.e1.postValue(AppUpdatePopupState.VISIBLE);
                return;
            }
            return;
        }
        in.swiggy.android.overlay.handler.b bVarG5 = wVar.g5();
        in.swiggy.android.overlay.handler.b bVarG6 = wVar.g5();
        OverlayType overlayType = OverlayType.IN_APP_UPDATE_FORCE_OVERLAY;
        int iC = bVarG6.c(overlayType);
        wVar.g5();
        wVar.g5();
        bVarG5.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, kotlin.collections.a0.j(0, 1), overlayType, new Function0() { // from class: in.swiggy.android.discovery.pageviewmodels.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.mvvm.home.viewmodel.w wVar2 = wVar;
                d1 d1VarR4 = wVar2.R4();
                boolean z3 = z2;
                boolean z4 = z;
                d1VarR4.a(new in.swiggy.android.mvvm.home.u(z3, z4));
                if (z4) {
                    wVar2.e1.postValue(AppUpdatePopupState.VISIBLE);
                }
                return Unit.f87273a;
            }
        }, (Function0) new androidx.compose.foundation.contextmenu.j(wVar, z, 8), true, (String) null, 192)), false);
    }

    /* JADX WARN: Code duplicated, block: B:141:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:146:0x0207  */
    /* JADX WARN: Code duplicated, block: B:148:0x0210  */
    /* JADX WARN: Code duplicated, block: B:151:0x021f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x0221  */
    /* JADX WARN: Code duplicated, block: B:159:0x0240  */
    /* JADX WARN: Code duplicated, block: B:160:0x0242  */
    /* JADX WARN: Code duplicated, block: B:170:0x0260  */
    /* JADX WARN: Code duplicated, block: B:179:0x0282  */
    /* JADX WARN: Code duplicated, block: B:183:0x0288  */
    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:213:0x02db  */
    /* JADX WARN: Code duplicated, block: B:217:0x02e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:228:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:232:0x030d  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ed  */
    public static final void b(in.swiggy.android.mvvm.home.viewmodel.w wVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean zK;
        boolean z8;
        String strT;
        String strSubstring;
        String strT2;
        String host;
        String strQueryParameter;
        List<String> listPathSegments;
        List<String> listPathSegments2;
        in.swiggy.android.overlay.handler.b bVarG5 = wVar.g5();
        ObservableBoolean observableBoolean = wVar.s;
        boolean z9 = false;
        if (bVarG5.e()) {
            wVar.v5().b0(wVar.C4 && wVar.N5() && observableBoolean.b, false);
            return;
        }
        if (wVar.N5()) {
            z = true;
        } else {
            String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) wVar.d5().get())).b;
            String strH4 = wVar.h4();
            if (str == null) {
                zK = false;
            } else {
                Lazy lazy = in.swiggy.android.bottombar.l.f30816a;
                if (in.swiggy.android.bottombar.l.f(str)) {
                    zK = false;
                } else if (StringsKt.K(str, "swiggy://collectionV2", false)) {
                    zK = true;
                } else if (!com.facebook.appevents.cloudbridge.c.C(str) || in.swiggy.android.bottombar.l.f(strH4)) {
                    zK = false;
                } else {
                    zK = StringsKt.K(strH4, "swiggy://collectionV2", false);
                }
            }
            if (zK) {
                z8 = true;
            } else {
                String strH5 = wVar.h4();
                if (str != null) {
                    Lazy lazy2 = in.swiggy.android.bottombar.l.f30816a;
                    if (!in.swiggy.android.bottombar.l.f(str)) {
                        if (kotlin.text.x.x(str, "swiggy://", false)) {
                            strT = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                        } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                            strT = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                        } else if (kotlin.text.x.x(str, "toing://", false)) {
                            strT = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
                        } else {
                            strT = kotlin.text.x.x(str, "instamart://", false) ? kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
                        }
                        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                        String strSubstring2 = "";
                        if (kotlin.text.x.x(str, "swiggy://", false) || kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str, "instamart://", false) || kotlin.text.x.x(str, "swiggydiners://", false) || kotlin.text.x.x(str, "toing://", false)) {
                            try {
                                int length = str.length();
                                int iQ = StringsKt.Q(str, ':', 0, 6);
                                int i2 = iQ + 2;
                                if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                                    int i3 = iQ + 3;
                                    int i4 = i3;
                                    while (i4 < length) {
                                        char cCharAt = str.charAt(i4);
                                        int i5 = length;
                                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                            break;
                                        }
                                        i4++;
                                        length = i5;
                                    }
                                    strSubstring = str.substring(i3, i4);
                                } else {
                                    strSubstring = "";
                                }
                            } catch (Exception unused) {
                            }
                        } else if (httpUrlV == null || (strSubstring = httpUrlV.getHost()) == null) {
                            strSubstring = "";
                        }
                        if (httpUrlV != null) {
                            httpUrlV.query();
                        }
                        if (httpUrlV == null || (listPathSegments2 = httpUrlV.pathSegments()) == null) {
                            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                        } else {
                            new ArrayList(listPathSegments2);
                        }
                        if (httpUrlV != null) {
                            httpUrlV.encodedPath();
                        }
                        if (kotlin.text.x.x(strH5, "swiggy://", false)) {
                            strT2 = kotlin.text.x.t(strH5, "swiggy://", "https://www.swiggy.com/", false);
                        } else if (kotlin.text.x.x(strH5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                            strT2 = kotlin.text.x.t(strH5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                        } else if (kotlin.text.x.x(strH5, "toing://", false)) {
                            strT2 = kotlin.text.x.t(strH5, "toing://", "https://www.swiggy.com/", false);
                        } else {
                            strT2 = kotlin.text.x.x(strH5, "instamart://", false) ? kotlin.text.x.t(strH5, "instamart://", "https://www.swiggy.com/", false) : strH5;
                        }
                        HttpUrl httpUrlV2 = com.airbnb.lottie.compose.a.v(strT2, HttpUrl.INSTANCE);
                        if (kotlin.text.x.x(strH5, "swiggy://", false) || kotlin.text.x.x(strH5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(strH5, "instamart://", false) || kotlin.text.x.x(strH5, "swiggydiners://", false) || kotlin.text.x.x(strH5, "toing://", false)) {
                            try {
                                int length2 = strH5.length();
                                int iQ2 = StringsKt.Q(strH5, ':', 0, 6);
                                int i6 = iQ2 + 2;
                                if (length2 > i6 && strH5.charAt(iQ2 + 1) == '/' && strH5.charAt(i6) == '/') {
                                    int i7 = iQ2 + 3;
                                    int i8 = i7;
                                    while (i8 < length2) {
                                        char cCharAt2 = strH5.charAt(i8);
                                        if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '\\') {
                                            break;
                                        } else {
                                            i8++;
                                        }
                                    }
                                    strSubstring2 = strH5.substring(i7, i8);
                                }
                            } catch (Exception unused2) {
                            }
                        } else {
                            if (httpUrlV2 == null || (host = httpUrlV2.getHost()) == null) {
                            }
                            if (httpUrlV2 != null) {
                                httpUrlV2.query();
                            }
                            if (httpUrlV2 != null || (listPathSegments = httpUrlV2.pathSegments()) == null) {
                                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                            } else {
                                new ArrayList(listPathSegments);
                            }
                            if (httpUrlV2 != null) {
                                httpUrlV2.encodedPath();
                            }
                            if (strSubstring.equals("discovery")) {
                                strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("tags") : null;
                                if (!Intrinsics.e(strQueryParameter, CollectionType.QUICKS.getValue()) || Intrinsics.e(strQueryParameter, CollectionType.QUICKS_OFFERZONE.getValue())) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                            } else {
                                if (strSubstring.equals("restaurantList") && host.equals("discovery") && !in.swiggy.android.bottombar.l.f(strH5) && host.equals("discovery")) {
                                    strQueryParameter = httpUrlV2 != null ? httpUrlV2.queryParameter("tags") : null;
                                    if (!Intrinsics.e(strQueryParameter, CollectionType.QUICKS.getValue()) || Intrinsics.e(strQueryParameter, CollectionType.QUICKS_OFFERZONE.getValue())) {
                                        z9 = true;
                                    }
                                }
                                z9 = false;
                            }
                        }
                        host = strSubstring2;
                        if (httpUrlV2 != null) {
                            httpUrlV2.query();
                        }
                        if (httpUrlV2 != null) {
                            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                        } else {
                            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                        }
                        if (httpUrlV2 != null) {
                            httpUrlV2.encodedPath();
                        }
                        if (strSubstring.equals("discovery")) {
                            if (httpUrlV != null) {
                            }
                            if (Intrinsics.e(strQueryParameter, CollectionType.QUICKS.getValue())) {
                            }
                            z9 = true;
                        } else {
                            if (strSubstring.equals("restaurantList")) {
                                if (httpUrlV2 != null) {
                                }
                                if (!Intrinsics.e(strQueryParameter, CollectionType.QUICKS.getValue())) {
                                }
                                z9 = true;
                            }
                            z9 = false;
                        }
                    }
                }
                if (z9) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            }
            if (z8) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!wVar.K5() && wVar.u5().g()) {
            wVar.G4();
            z2 = true;
        } else {
            z2 = false;
        }
        in.swiggy.android.feature.groupcart.c cVarP4 = wVar.P4();
        boolean z10 = cVarP4 != null && cVarP4.c();
        if (!wVar.O5() && !wVar.C3.b && wVar.B3.b && !z2 && !z10) {
            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = wVar.b4;
            if (fVar != null) {
                z3 = true;
                z7 = fVar.a().b;
                if (z7) {
                    z4 = false;
                }
                if (z || z4 || !wVar.C4 || wVar.D4 || !observableBoolean.b) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                in.swiggy.android.feature.landing.viewmodel.k0 k0VarV5 = wVar.v5();
                if (z5 || ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) wVar.h5().get())).q()) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                k0VarV5.b0(z6, false);
                in.swiggy.android.mvvm.viewmodels.a0 a0VarI5 = wVar.i5();
                a0VarI5.f(a0VarI5.k());
                in.swiggy.android.mvvm.viewmodels.a0 a0VarI6 = wVar.i5();
                a0VarI6.e(a0VarI6.j());
                wVar.x5();
            }
            z3 = true;
            if (z7) {
                z4 = false;
            }
            if (z) {
                z5 = false;
            } else {
                z5 = false;
            }
            in.swiggy.android.feature.landing.viewmodel.k0 k0VarV6 = wVar.v5();
            if (z5) {
                z6 = false;
            } else {
                z6 = false;
            }
            k0VarV6.b0(z6, false);
            in.swiggy.android.mvvm.viewmodels.a0 a0VarI7 = wVar.i5();
            a0VarI7.f(a0VarI7.k());
            in.swiggy.android.mvvm.viewmodels.a0 a0VarI8 = wVar.i5();
            a0VarI8.e(a0VarI8.j());
            wVar.x5();
        }
        z3 = true;
        z4 = z3;
        if (z) {
            z5 = false;
        } else {
            z5 = false;
        }
        in.swiggy.android.feature.landing.viewmodel.k0 k0VarV7 = wVar.v5();
        if (z5) {
            z6 = false;
        } else {
            z6 = false;
        }
        k0VarV7.b0(z6, false);
        in.swiggy.android.mvvm.viewmodels.a0 a0VarI9 = wVar.i5();
        a0VarI9.f(a0VarI9.k());
        in.swiggy.android.mvvm.viewmodels.a0 a0VarI10 = wVar.i5();
        a0VarI10.e(a0VarI10.j());
        wVar.x5();
    }
}
