package k;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.compose.animation.core.i1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.foundation.shape.g;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.b0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.SecureFlagPolicy;
import androidx.navigationevent.s;
import com.facebook.AccessToken;
import com.facebook.HttpMethod;
import com.facebook.Profile;
import com.facebook.appevents.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.juspay.hypersdk.core.Constants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.compose.screen.host.j7;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.dls.compose.filterchip.c;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.f0;
import in.swiggy.android.dls.compose.superbutton.t;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.PostOrderRequestPayload;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModeUserPrefOption;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.deal.and.offer.compose.o;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.grid.open.item.v4.compose.OpenItemV4ComplianceChip;
import in.swiggy.android.widget.grid.open.item.v4.compose.y;
import in.swiggy.dls.componentkit.checkbox.DlsCheckBoxSize;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.e;
import java.net.URI;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.m;
import okhttp3.HttpUrl;
import org.jose4j.jwk.EllipticCurveJsonWebKey;
import org.jose4j.jwk.JsonWebKey;
import org.jose4j.jwk.OctetKeyPairJsonWebKey;
import org.jose4j.jwk.OctetSequenceJsonWebKey;
import org.jose4j.jwk.PublicJsonWebKey;
import org.jose4j.jwk.RsaJsonWebKey;
import org.jose4j.keys.d;
import org.jose4j.lang.JoseException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SQLiteDatabase f87255a;
    public static SQLiteDatabase b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f87256c;

    public static String A(String str) {
        Object failure;
        Object failure2;
        if (str == null) {
            return "invalid";
        }
        try {
            k kVar = Result.b;
            failure = URI.create(str).getHost();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            try {
                String strEncode = Uri.encode(str);
                strEncode.getClass();
                failure2 = URI.create(x.t(x.t(strEncode, "%2F", RemoteSettings.FORWARD_SLASH_STRING, false), "%3A", ":", false)).getHost();
            } catch (Throwable th2) {
                k kVar3 = Result.b;
                failure2 = new Result.Failure(th2);
            }
            if (Result.a(failure2) != null) {
                failure2 = "invalid";
            }
            failure = (String) failure2;
        }
        String str2 = (String) failure;
        return str2 == null ? "invalid" : str2;
    }

    public static final boolean B(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        return j.O(iFeatureFlags.getValue("track_confirm_order_v2_enabled"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public static final boolean C(in.swiggy.android.tejas.feature.launch.model.consumable.a aVar) {
        String strC;
        String strB;
        aVar.getClass();
        return (aVar.getImRatingItems().isEmpty() || (strC = aVar.getTitle()) == null || StringsKt.T(strC) || (strB = aVar.getOrderId()) == null || StringsKt.T(strB)) ? false : true;
    }

    public static final in.swiggy.android.cappingsdk.periodic.a D(b bVar) {
        bVar.getClass();
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoJ = bVar.j();
        FrequencyCappingInfo frequencyCappingInfo = periodicFrequencyCappingInfoJ != null ? periodicFrequencyCappingInfoJ.getFrequencyCappingInfo() : null;
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoJ2 = bVar.j();
        PeriodicFrequencyCapping periodicFrequencyCapping = periodicFrequencyCappingInfoJ2 != null ? periodicFrequencyCappingInfoJ2.getPeriodicFrequencyCapping() : null;
        String widgetId = bVar.getWidgetId();
        String entityId = frequencyCappingInfo != null ? frequencyCappingInfo.getEntityId() : null;
        if (entityId == null) {
            entityId = "";
        }
        return new in.swiggy.android.cappingsdk.periodic.a(widgetId, entityId, frequencyCappingInfo != null ? frequencyCappingInfo.getCount() : 0, periodicFrequencyCapping != null ? periodicFrequencyCapping.getFrequency() : 0, periodicFrequencyCapping != null ? periodicFrequencyCapping.getDurationDays() : 0);
    }

    public static PublicJsonWebKey E(PublicKey publicKey) throws JoseException {
        Object octetKeyPairJsonWebKey;
        if (RSAPublicKey.class.isInstance(publicKey)) {
            octetKeyPairJsonWebKey = new RsaJsonWebKey((RSAPublicKey) publicKey);
        } else if (ECPublicKey.class.isInstance(publicKey)) {
            ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
            EllipticCurveJsonWebKey ellipticCurveJsonWebKey = new EllipticCurveJsonWebKey(eCPublicKey);
            ellipticCurveJsonWebKey.f90223l = (String) d.b.get(eCPublicKey.getParams().getCurve());
            octetKeyPairJsonWebKey = ellipticCurveJsonWebKey;
        } else if (PublicKey.class.isInstance(publicKey)) {
            if (!OctetKeyPairJsonWebKey.f90229m.contains(publicKey.getAlgorithm())) {
                throw new JoseException("Unsupported or unknown public key (alg=" + publicKey.getAlgorithm() + ") " + publicKey);
            }
            octetKeyPairJsonWebKey = new OctetKeyPairJsonWebKey(publicKey);
        } else {
            if (PrivateKey.class.isInstance(publicKey)) {
                throw new JoseException("A JsonWebKey instance needs to be created from a public or symmetric key.");
            }
            OctetSequenceJsonWebKey octetSequenceJsonWebKey = new OctetSequenceJsonWebKey(publicKey);
            octetSequenceJsonWebKey.f90231g = publicKey.getEncoded();
            octetKeyPairJsonWebKey = octetSequenceJsonWebKey;
        }
        return (PublicJsonWebKey) octetKeyPairJsonWebKey;
    }

    public static PublicJsonWebKey F(Map map) throws JoseException {
        byte b2 = 1;
        String strD = JsonWebKey.d("kty", map, true);
        strD.getClass();
        switch (strD.hashCode()) {
            case 2206:
                b2 = !strD.equals("EC") ? (byte) -1 : (byte) 0;
                break;
            case 78324:
                if (!strD.equals("OKP")) {
                    b2 = -1;
                }
                break;
            case 81440:
                b2 = !strD.equals(Constants.ALG_RSA) ? (byte) -1 : (byte) 2;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                return new EllipticCurveJsonWebKey(map);
            case 1:
                return new OctetKeyPairJsonWebKey(map);
            case 2:
                return new RsaJsonWebKey(map);
            default:
                throw new JoseException(w.D("Unknown key type (for public keys): '", strD, "'"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    public static GiftCardOrdersRoute G(String str) {
        String strQueryParameter;
        g0 g0Var = str != null ? new g0(str) : null;
        if (g0Var == null) {
            strQueryParameter = "";
        } else {
            HttpUrl httpUrl = g0Var.b;
            strQueryParameter = httpUrl != null ? httpUrl.queryParameter("orderId") : null;
            if (strQueryParameter == null) {
                strQueryParameter = "";
            }
        }
        return new GiftCardOrdersRoute(strQueryParameter, null, androidx.compose.ui.unit.a.g());
    }

    public static String H(Bundle bundle, String str) {
        String string;
        Object failure;
        Object failure2;
        Object next = null;
        if (str == null || StringsKt.T(str) || str.equals("null")) {
            str = null;
        }
        if (bundle == null || (string = bundle.getString("deeplink")) == null || StringsKt.T(string) || string.equals("null")) {
            string = null;
        }
        Iterator it = CollectionsKt.E0(CollectionsKt.H0(kotlin.collections.x.v(new String[]{str, string}))).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                String str2 = (String) next;
                int i2 = PayBillDineoutActivity.f45372m;
                try {
                    k kVar = Result.b;
                    failure = Integer.valueOf(Uri.parse(str2).getQueryParameterNames().size());
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = 0;
                }
                int iIntValue = ((Number) failure).intValue();
                do {
                    Object next2 = it.next();
                    String str3 = (String) next2;
                    int i3 = PayBillDineoutActivity.f45372m;
                    try {
                        k kVar3 = Result.b;
                        failure2 = Integer.valueOf(Uri.parse(str3).getQueryParameterNames().size());
                    } catch (Throwable th2) {
                        k kVar4 = Result.b;
                        failure2 = new Result.Failure(th2);
                    }
                    if (failure2 instanceof Result.Failure) {
                        failure2 = 0;
                    }
                    int iIntValue2 = ((Number) failure2).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        }
        String str4 = (String) next;
        return str4 == null ? "" : str4;
    }

    public static final void I(View view, androidx.navigationevent.d dVar) {
        view.getClass();
        view.setTag(s.view_tree_navigation_event_dispatcher_owner, dVar);
    }

    public static boolean J(PostOrderRequestPayload postOrderRequestPayload) {
        Object failure;
        boolean z;
        postOrderRequestPayload.getClass();
        try {
            k kVar = Result.b;
            l lVar = (l) postOrderRequestPayload.f65579a.get("offer_tags");
            if (lVar == null) {
                z = false;
                break;
            }
            List list = m.i(lVar).f88608a;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.e(m.k((l) it.next()).a(), "SNACC_REFERRAL")) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            z = false;
            break;
            failure = Boolean.valueOf(z);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        k kVar3 = Result.b;
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Boolean bool = (Boolean) failure;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final String K(char c2) {
        String strValueOf = String.valueOf(c2);
        strValueOf.getClass();
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        upperCase.getClass();
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c2));
        }
        if (c2 == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        String lowerCase = upperCase.substring(1).toLowerCase(locale);
        lowerCase.getClass();
        return cCharAt + lowerCase;
    }

    public static final long L(long j2, long j3) {
        int iD;
        int iF = a1.f(j2);
        int iE = a1.e(j2);
        if ((a1.f(j3) < a1.e(j2)) && (a1.f(j2) < a1.e(j3))) {
            if ((a1.f(j3) <= a1.f(j2)) && (a1.e(j2) <= a1.e(j3))) {
                iF = a1.f(j3);
                iE = iF;
            } else {
                if ((a1.f(j2) <= a1.f(j3)) && (a1.e(j3) <= a1.e(j2))) {
                    iD = a1.d(j3);
                } else {
                    int iF2 = a1.f(j3);
                    if (iF >= a1.e(j3) || iF2 > iF) {
                        iE = a1.f(j3);
                    } else {
                        iF = a1.f(j3);
                        iD = a1.d(j3);
                    }
                }
                iE -= iD;
            }
        } else if (iE > a1.f(j3)) {
            iF -= a1.d(j3);
            iD = a1.d(j3);
            iE -= iD;
        }
        return j.e(iF, iE);
    }

    public static final void a(long j2, f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-277977597);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarM = androidx.compose.foundation.layout.k.m(5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.d(n.a(n2.g(androidx.compose.ui.n.b, y.f72822c), g.b(3.0f)), j2, androidx.compose.ui.graphics.i0.b));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            w.B(6, fVar, i0Var, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o(fVar, j2, i2, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x0100  */
    /* JADX WARN: Code duplicated, block: B:40:0x010b  */
    /* JADX WARN: Code duplicated, block: B:42:0x014a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0154  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    public static final void b(in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar, q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        q qVar2;
        boolean z;
        i0 i0Var;
        y1 y1VarW;
        q qVar3;
        e eVar;
        e eVar2;
        Function0 function0;
        boolean z2;
        boolean z3;
        i0 i0Var2;
        List list = dVar.f81047a;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(1165691307);
        if ((i2 & 6) == 0) {
            i4 = i2 | (i0Var3.i(dVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 == 0) {
            if ((i2 & 48) == 0) {
                qVar2 = qVar;
                i4 |= i0Var3.g(qVar2) ? 32 : 16;
            }
            if ((i4 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var3.Z(i4 & 1, z)) {
                if (i5 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                eVar = (e) CollectionsKt.W(0, list);
                eVar2 = (e) CollectionsKt.W(1, list);
                q qVarE = n2.e(qVar3, 1.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
                int iHashCode = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                q qVarD = androidx.compose.ui.j.d(i0Var3, qVarE);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                if (eVar == null) {
                    i0Var3.j0(1447324186);
                    i0Var3.s(false);
                    i0Var2 = i0Var3;
                    z2 = true;
                    z3 = false;
                } else {
                    i0Var3.j0(1447324187);
                    String str = eVar.f81048a;
                    TextStyleV2 textStyleV2 = eVar.f81049c;
                    TextColor textColor = eVar.b;
                    z2 = true;
                    z3 = false;
                    com.facebook.internal.x.g(str, textStyleV2, textColor, null, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597440, 0, 8104);
                    i0Var2 = i0Var3;
                    i0Var2.s(false);
                }
                if (eVar2 == null) {
                    i0Var2.j0(1447533374);
                    i0Var2.s(z3);
                    i0Var = i0Var2;
                } else {
                    i0Var2.j0(1447533375);
                    i0 i0Var4 = i0Var2;
                    com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.dls_ck_text_with_dot, new Object[]{eVar2.f81048a}, i0Var2), eVar2.f81049c, eVar2.b, new r1(1.0f, z2), 1, null, 2, false, null, false, null, null, null, i0Var4, 1597440, 0, 8096);
                    i0Var = i0Var4;
                    i0Var.s(z3);
                }
                i0Var.s(z2);
                qVar2 = qVar3;
            } else {
                i0Var = i0Var3;
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new f0(i2, i3, 5, dVar, qVar2);
            }
        }
        i4 |= 48;
        qVar2 = qVar;
        if ((i4 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var3.Z(i4 & 1, z)) {
            if (i5 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            eVar = (e) CollectionsKt.W(0, list);
            eVar2 = (e) CollectionsKt.W(1, list);
            q qVarE2 = n2.e(qVar3, 1.0f);
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarE2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (eVar == null) {
                i0Var3.j0(1447324186);
                i0Var3.s(false);
                i0Var2 = i0Var3;
                z2 = true;
                z3 = false;
            } else {
                i0Var3.j0(1447324187);
                String str2 = eVar.f81048a;
                TextStyleV2 textStyleV3 = eVar.f81049c;
                TextColor textColor2 = eVar.b;
                z2 = true;
                z3 = false;
                com.facebook.internal.x.g(str2, textStyleV3, textColor2, null, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597440, 0, 8104);
                i0Var2 = i0Var3;
                i0Var2.s(false);
            }
            if (eVar2 == null) {
                i0Var2.j0(1447533374);
                i0Var2.s(z3);
                i0Var = i0Var2;
            } else {
                i0Var2.j0(1447533375);
                i0 i0Var5 = i0Var2;
                com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.dls_ck_text_with_dot, new Object[]{eVar2.f81048a}, i0Var2), eVar2.f81049c, eVar2.b, new r1(1.0f, z2), 1, null, 2, false, null, false, null, null, null, i0Var5, 1597440, 0, 8096);
                i0Var = i0Var5;
                i0Var.s(z3);
            }
            i0Var.s(z2);
            qVar2 = qVar3;
        } else {
            i0Var = i0Var3;
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f0(i2, i3, 5, dVar, qVar2);
        }
    }

    public static final void c(in.swiggy.android.feature.vegmode.l lVar, androidx.compose.runtime.m mVar, int i2) {
        q qVarC;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-721443090);
        int i3 = (i0Var.i(lVar) ? 4 : 2) | i2;
        boolean z = true;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            boolean zBooleanValue = ((Boolean) i0Var.k(in.swiggy.android.feature.vegmode.w.f50632a)).booleanValue();
            String strC = lVar.f50597d.getText();
            if (strC != null && strC.length() != 0) {
                z = false;
            }
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            q qVarE = n2.e(n2.g(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 1.0f);
            if (z) {
                qVarC = p.d(qVarE, zBooleanValue ? a0.c(0.4f, a0.f7009e, 14) : androidx.compose.ui.graphics.i0.b(436340236), new in.swiggy.android.feature.vegmode.g());
            } else {
                qVarC = p.c(qVarE, com.moengage.pushbase.a.z(kotlin.collections.a0.j(new a0(zBooleanValue ? a0.c(0.4f, a0.f7009e, 14) : androidx.compose.ui.graphics.i0.b(436340236)), new a0(zBooleanValue ? a0.f7014j : androidx.compose.ui.graphics.i0.b(132620))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
            }
            r.a(qVarC, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(lVar, i2, 15);
        }
    }

    public static final void d(in.swiggy.android.feature.vegmode.l lVar, View view, AppType appType, androidx.compose.runtime.m mVar, int i2) {
        View view2;
        int i3;
        androidx.compose.ui.n nVar;
        boolean z;
        long jB;
        long jB2;
        long jK;
        List<in.swiggy.android.feature.vegmode.j> list = lVar.f50596c;
        VegModeUserPrefOption vegModeUserPrefOption = lVar.f50597d;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2043005143);
        int i4 = (i0Var.i(lVar) ? 4 : 2) | i2 | (i0Var.i(view) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i4 |= i0Var.e(appType.ordinal()) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            i0Var.j0(527892810);
            for (in.swiggy.android.feature.vegmode.j jVar : list) {
                if (jVar.f50588d.length() > 0) {
                    i0Var.j0(-1065531764);
                    String str = jVar.f50588d;
                    str.getClass();
                    com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
                } else {
                    i0Var.j0(-1069411662);
                }
                i0Var.s(false);
            }
            i0Var.s(false);
            boolean zBooleanValue = ((Boolean) i0Var.k(in.swiggy.android.feature.vegmode.w.f50632a)).booleanValue();
            q qVarD = p.d(n2.f3607c, androidx.compose.ui.graphics.i0.c(2567046668L), androidx.compose.ui.graphics.i0.b);
            boolean zI = i0Var.i(lVar);
            Object objU = i0Var.U();
            int i5 = 14;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new in.swiggy.android.feature.landing.service.a(lVar, i5);
                i0Var.t0(objU);
            }
            q qVarK = androidx.compose.foundation.layout.k.k(p.k(qVarD, false, null, null, null, (Function0) objU, 15), 20.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            int i6 = i4;
            q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            androidx.compose.ui.f fVar2 = fVar;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            context.getClass();
            q qVarE = n2.e(nVar2, com.facebook.appevents.c.E(context) ? 0.6f : 1.0f);
            androidx.compose.foundation.shape.f fVarB = g.b(20.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD4 = p.d(qVarE, wVar.Q1(), fVarB);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.feature.rating.sampling.ui.c(18);
                i0Var.t0(objU2);
            }
            q qVarN = androidx.compose.foundation.layout.k.n(in.swiggy.android.widgetlist.menufooter.di.a.F(qVarD4, (Function0) objU2), 20.0f, 28.0f, 20.0f, 20.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function5);
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar4 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar4, fVar3, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD6 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function5);
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.n nVar3 = nVar2;
            int i7 = 1;
            boolean z2 = false;
            com.facebook.internal.x.g(lVar.f50595a, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.appcompat.widget.a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), true), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            p.a(coil.compose.b.h(lVar.b, i0Var, 0), null, n2.s(n2.g(nVar3, 43.0f), 60.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 432, 120);
            i0Var.s(true);
            c(lVar, i0Var, i6 & 14);
            n1.a(i0Var, n2.g(nVar3, 8.0f));
            i0Var.j0(694090443);
            for (in.swiggy.android.feature.vegmode.j jVar2 : list) {
                q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar3, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 5);
                boolean zI2 = i0Var.i(view) | i0Var.i(lVar) | i0Var.g(jVar2);
                Object objU3 = i0Var.U();
                if (zI2 || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.feature.collection.compose.b(10, view, lVar, jVar2);
                    i0Var.t0(objU3);
                }
                q qVarF = in.swiggy.android.widgetlist.menufooter.di.a.F(qVarO, (Function0) objU3);
                androidx.compose.ui.f fVar5 = fVar2;
                i2 i2VarA2 = g2.a(fVar4, fVar5, i0Var, 48);
                int iHashCode5 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarF);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function6 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function6);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM5, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD7, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(1043118094);
                z2 z2Var = e0.f44707a;
                d0 d0Var2 = (d0) i0Var.k(z2Var);
                i0Var.s(z2);
                d0Var2.getClass();
                androidx.compose.ui.n nVar4 = nVar3;
                i0 i0Var2 = i0Var;
                com.facebook.internal.x.g(jVar2.f50586a, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                i0Var = i0Var2;
                n1.a(i0Var, new r1(1.0f, true));
                q qVarO2 = androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                i0Var.j0(1043118094);
                d0 d0Var3 = (d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var3.getClass();
                q qVarG = n2.g(qVarO2, 24.0f);
                i0Var.j0(1043118094);
                d0 d0Var4 = (d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var4.getClass();
                q qVarS = n2.s(qVarG, 24.0f);
                Integer numValueOf2 = Integer.valueOf(jVar2.f50587c ? i.ic_dropdown_radio_selected : i.ic_dropdown_radio_unselected);
                i0Var.k0(604399723);
                coil.compose.j jVarH = coil.compose.b.h(numValueOf2, i0Var, 8);
                i0Var.s(false);
                appType.getClass();
                if (in.swiggy.android.feature.vegmode.q.f50612a[appType.ordinal()] == 1) {
                    i0Var.j0(-555088225);
                    i0Var.j0(468356887);
                    jK = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                } else {
                    i0Var.j0(-555086720);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jK = wVar2.k();
                    i0Var.s(false);
                }
                p.a(jVarH, null, qVarS, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jK, 5), i0Var, 48, 56);
                i0Var.s(true);
                nVar3 = nVar4;
                fVar2 = fVar5;
                z2 = false;
            }
            androidx.compose.ui.n nVar5 = nVar3;
            androidx.compose.ui.f fVar6 = fVar2;
            view2 = view;
            i0Var.s(z2);
            String strC = vegModeUserPrefOption.getText();
            if (strC == null || strC.length() == 0) {
                i3 = 48;
                nVar = nVar5;
                z = false;
                i0Var.j0(36199209);
            } else {
                i0Var.j0(44004978);
                q qVarE2 = n2.e(n2.g(androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 1.0f);
                if (zBooleanValue) {
                    int i8 = a0.f7016l;
                    jB = a0.c(0.4f, a0.f7009e, 14);
                } else {
                    jB = androidx.compose.ui.graphics.i0.b(436340236);
                }
                r.a(p.d(qVarE2, jB, new in.swiggy.android.feature.vegmode.g()), i0Var, 0);
                q qVarO3 = androidx.compose.foundation.layout.k.o(n2.e(nVar5, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean zI3 = i0Var.i(view2) | i0Var.i(lVar);
                Object objU4 = i0Var.U();
                if (zI3 || objU4 == w0Var) {
                    objU4 = new in.swiggy.android.feature.vegmode.r(view2, lVar, i7);
                    i0Var.t0(objU4);
                }
                q qVarF2 = in.swiggy.android.widgetlist.menufooter.di.a.F(qVarO3, (Function0) objU4);
                i2 i2VarA3 = g2.a(fVar4, fVar6, i0Var, 48);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarF2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function7 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM6, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode6), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD8, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(1043118094);
                d0 d0Var5 = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var5.getClass();
                q qVarO4 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                String strC2 = vegModeUserPrefOption.getText();
                if (strC2 == null) {
                    strC2 = "";
                }
                i0 i0Var3 = i0Var;
                String str2 = strC2;
                i3 = 48;
                com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_LOW_EMPHASIS, qVarO4, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                i0Var = i0Var3;
                n1.a(i0Var, new r1(1.0f, true));
                appType.getClass();
                long j2 = in.swiggy.android.feature.vegmode.q.f50612a[appType.ordinal()] == 1 ? 4278288425L : 4280002162L;
                boolean zE = Intrinsics.e(vegModeUserPrefOption.getIsChecked(), Boolean.TRUE);
                DlsCheckBoxSize dlsCheckBoxSize = DlsCheckBoxSize.SIZE16;
                boolean zI4 = i0Var.i(view2) | i0Var.i(lVar);
                Object objU5 = i0Var.U();
                if (zI4 || objU5 == w0Var) {
                    objU5 = new in.swiggy.android.dls.span.d(11, view2, lVar);
                    i0Var.t0(objU5);
                }
                in.swiggy.dls.componentkit.checkbox.a aVar = new in.swiggy.dls.componentkit.checkbox.a(zE, dlsCheckBoxSize, (Function1) objU5);
                if (zBooleanValue) {
                    int i9 = a0.f7016l;
                    jB2 = a0.c(0.4f, a0.f7009e, 14);
                } else {
                    jB2 = androidx.compose.ui.graphics.i0.b(637930534);
                }
                nVar = nVar5;
                in.swiggy.android.widget.griddishfirst.view.di.a.b(aVar, androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), new in.swiggy.dls.componentkit.checkbox.c(androidx.compose.ui.graphics.i0.c(j2), jB2, androidx.compose.ui.graphics.i0.c(j2)), i0Var, 48);
                i0Var.s(true);
                z = false;
            }
            i0Var.s(z);
            n1.a(i0Var, n2.g(nVar, 12.0f));
            appType.getClass();
            com.facebook.appevents.internal.e.e(in.swiggy.android.feature.vegmode.q.f50612a[appType.ordinal()] == 1 ? ThemeColorMode.TOING : ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(202249230, new in.swiggy.android.feature.landing.service.b(i7, lVar, appType, view2), i0Var), i0Var, i3);
            i0Var.s(true);
            i0Var.j0(1043118094);
            z2 z2Var2 = e0.f44707a;
            d0 d0Var6 = (d0) i0Var.k(z2Var2);
            i0Var.s(false);
            d0Var6.getClass();
            q qVarK2 = androidx.compose.foundation.layout.k.k(nVar, 16.0f);
            i0Var.j0(1043118094);
            d0 d0Var7 = (d0) i0Var.k(z2Var2);
            i0Var.s(false);
            d0Var7.getClass();
            q qVarG2 = n2.g(qVarK2, 24.0f);
            i0Var.j0(1043118094);
            d0 d0Var8 = (d0) i0Var.k(z2Var2);
            i0Var.s(false);
            d0Var8.getClass();
            q qVarA = androidx.compose.foundation.layout.w.f3660a.a(n2.s(qVarG2, 24.0f), androidx.compose.ui.b.f6880c);
            boolean zI5 = i0Var.i(view2) | i0Var.i(lVar);
            Object objU6 = i0Var.U();
            if (zI5 || objU6 == w0Var) {
                objU6 = new in.swiggy.android.feature.vegmode.r(view2, lVar, 2);
                i0Var.t0(objU6);
            }
            q qVarK3 = androidx.compose.foundation.layout.k.k(in.swiggy.android.widgetlist.menufooter.di.a.F(qVarA, (Function0) objU6), 6.0f);
            coil.compose.j jVarH2 = coil.compose.b.h(Integer.valueOf(in.swiggy.android.composer.c.ic_sheet_cross), i0Var, 0);
            int i10 = a0.f7016l;
            p.a(jVarH2, "Close", qVarK3, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(a0.f7007c, 5), i0Var, 1572912, 56);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            view2 = view;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(lVar, view2, appType, i2, 10);
        }
    }

    public static final void e(in.swiggy.android.viewmodelfactoryutils.f fVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        fVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2001841644);
        int i3 = (i0Var.i(fVar) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3 & 126;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            h(fVar, nVar, i0Var, i4);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.s(fVar, qVar, i2, 25);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    public static final void f(int i2, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i3) {
        q qVar2;
        i0 i0Var;
        ?? r14;
        int i4;
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1660749898);
        int i5 = i3 | (i0Var2.e(i2) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | 384;
        if (i0Var2.Z(i5 & 1, (i5 & 147) != 146)) {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = ((i5 & 14) == 4) | i0Var2.g(context);
            Object objU = i0Var2.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj) {
                int identifier = context.getResources().getIdentifier("gourmet_failed_image", "drawable", context.getPackageName());
                Integer numValueOf = Integer.valueOf(identifier);
                if (identifier == 0) {
                    numValueOf = null;
                }
                objU = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : i2);
                i0Var2.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.compose.landing.collection.c.gourmet_try_again);
            boolean zG2 = ((i5 & 112) == 32) | i0Var2.g(strA);
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == obj) {
                r14 = 0;
                i4 = iIntValue;
                in.swiggy.android.dls.compose.superbutton.y yVar = new in.swiggy.android.dls.compose.superbutton.y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, new in.swiggy.android.dls.compose.superbutton.s(new t(new in.swiggy.android.dls.icon.compose.b(i.dls_generic_refresh_16dp), IconColor.TEXT_COLOR_BUTTON_PRIMARY, null)), ButtonElevationConfig.ON, strA, strA, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1536);
                i0Var2.t0(yVar);
                objU2 = yVar;
            } else {
                i4 = iIntValue;
                r14 = 0;
            }
            in.swiggy.android.dls.compose.superbutton.y yVar2 = (in.swiggy.android.dls.compose.superbutton.y) objU2;
            k0 k0Var = n2.f3607c;
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(r14);
            q qVarM = androidx.compose.foundation.layout.k.m(48.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.d(k0Var, wVar.Q1(), androidx.compose.ui.graphics.i0.b));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i4, i0Var2, r14);
            qVar2 = androidx.compose.ui.n.b;
            p.a(cVarA0, null, n2.g(n2.s(qVar2, 172.0f), 193.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            i0 i0Var3 = i0Var2;
            n1.a(i0Var3, n2.g(qVar2, 22.0f));
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, in.swiggy.android.compose.landing.collection.c.gourmet_failed_state_title), TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.e(qVar2, 1.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var3, 3504, 0, 8144);
            n1.a(i0Var3, n2.g(qVar2, 24.0f));
            in.swiggy.android.instamart_widgets.di.b.i(yVar2, null, null, null, null, null, i0Var3, 0, 62);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            i0 i0Var4 = i0Var2;
            i0Var4.c0();
            qVar2 = qVar;
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.screen.host.composable.a(qVar2, function0, i2, i3);
        }
    }

    public static final void g(androidx.compose.foundation.text.selection.l lVar, androidx.compose.ui.c cVar, f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1090171650);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(lVar) : i0Var.i(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(fVar) ? 256 : 128;
        }
        boolean z = false;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = (i3 & 112) == 32;
            if ((i3 & 14) == 4 || ((i3 & 8) != 0 && i0Var.g(lVar))) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objU = i0Var.U();
            if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.text.selection.k(cVar, lVar);
                i0Var.t0(objU);
            }
            androidx.compose.ui.window.f.a((androidx.compose.foundation.text.selection.k) objU, null, new androidx.compose.ui.window.v(false, true, true, SecureFlagPolicy.Inherit, false, false), fVar, i0Var, ((i3 << 3) & 7168) | 384, 2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(lVar, cVar, fVar, i2, 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(in.swiggy.android.viewmodelfactoryutils.f fVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        in.swiggy.android.viewmodelfactoryutils.f fVar2 = fVar;
        fVar2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1867210018);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.i(fVar2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            k0 k0Var = n2.f3607c;
            q qVarThen = qVar.then(k0Var);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            q qVarD = p.d(qVarThen, jQ1, u0Var);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarC = n2.c(n2.e(nVar, 1.0f), 0.47f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6885h;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            r.a(p.d(wVar2.a(qVarC, gVar), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.v3_error_color), u0Var), i0Var, 0);
            p.a(com.google.android.play.core.appupdate.b.A0(fVar2.f68431f, i0Var, 0), null, wVar2.a(androidx.compose.foundation.layout.c.a(1.0f, n2.e(nVar, 1.0f), false), androidx.compose.ui.b.f6882e), null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, k0Var);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            n1.a(i0Var, n2.c(nVar, 0.64f));
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 0.8f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            fVar2 = fVar;
            String str = fVar2.f68432g;
            String str2 = str == null ? "" : str;
            TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            com.facebook.internal.x.g(str2, textStyleV2, textColor, n2.e(nVar, 1.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 3504, 0, 8144);
            String str3 = fVar2.f68433h;
            if (str3 == null) {
                str3 = "";
            }
            com.facebook.internal.x.g(str3, TextStyleV2.BODY2_NEUTRAL_REGULAR, textColor, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 3504, 0, 8144);
            i0Var = i0Var;
            if (fVar2.V3() == 0) {
                i0Var.j0(1793391120);
                androidx.compose.foundation.shape.f fVarB = g.b(4.0f);
                long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.error_button_color);
                q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean zI = i0Var.i(fVar2);
                Object objU = i0Var.U();
                if (zI || objU == androidx.compose.runtime.l.f6605a) {
                    z = false;
                    objU = new in.swiggy.android.compose.screen.host.composable.b(fVar2, 0 == true ? 1 : 0);
                    i0Var.t0(objU);
                } else {
                    z = false;
                }
                androidx.compose.material.f0.c(j7.n(qVarO2, (Function0) objU), fVarB, jN, null, 2.0f, androidx.compose.runtime.internal.g.d(-443166002, new in.swiggy.android.commonsui.ui.view.quickfilter.d(fVar2, 8), i0Var), i0Var, 1769472, 24);
            } else {
                z = false;
                i0Var.j0(1785439186);
            }
            i0Var.s(z);
            androidx.appcompat.widget.a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(fVar2, qVar, i2, 22);
        }
    }

    public static final void i(in.swiggy.android.dls.onelabel.f fVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        fVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1802142452);
        int i3 = 4;
        if ((((i0Var.g(fVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16)) & 19) == 18 && i0Var.I()) {
            i0Var.c0();
        } else {
            String str = fVar.b;
            int i4 = 0;
            int i5 = 1;
            boolean z = str == null || StringsKt.T(str);
            boolean z2 = fVar.f45182a.length() > 15 && fVar.f45186f;
            float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).n0(fVar.f45184d);
            q qVarG = n2.g(n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, h.one_label_component_max_width), 1, qVar), kotlin.jvm.internal.m.j(i0Var, h.one_label_component_height));
            int i6 = fVar.f45185e;
            i0Var.j0(-539883234);
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            i0Var.j0(-1633490746);
            boolean zE = i0Var.e(i6) | i0Var.g(context);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zE || objU == w0Var) {
                Drawable drawableQ = com.bumptech.glide.e.q(context, i6);
                objU = drawableQ != null ? drawableQ.mutate() : null;
                i0Var.t0(objU);
            }
            Drawable drawable = (Drawable) objU;
            i0Var.s(false);
            i0Var.j0(5004770);
            boolean zI = i0Var.i(drawable);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.text.contextmenu.internal.v(drawable, 3);
                i0Var.t0(objU2);
            }
            i0Var.s(false);
            q qVarA = androidx.compose.ui.draw.h.a(qVarG, (Function1) objU2);
            i0Var.s(false);
            i0Var.j0(1849434622);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new u(5);
                i0Var.t0(objU3);
            }
            i0Var.s(false);
            q qVarA2 = androidx.compose.ui.semantics.r.a(qVarA, (Function1) objU3);
            i0Var.j0(-987045183);
            f fVarD = !z ? androidx.compose.runtime.internal.g.d(-1136093502, new in.swiggy.android.dls.compose.onelabel.a(fVar, i4), i0Var) : null;
            i0Var.s(false);
            j(androidx.compose.runtime.internal.g.d(780864017, new in.swiggy.android.dls.compose.onelabel.b(fVar, fN0), i0Var), androidx.compose.runtime.internal.g.d(-1122596078, new in.swiggy.android.dls.compose.onelabel.a(fVar, i5), i0Var), fVarD, z2, qVarA2, i0Var, 54);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.customisationsheets.sheets.viewmodels.h(fVar, qVar, i2, i3);
        }
    }

    public static final void j(f fVar, f fVar2, Function2 function2, boolean z, q qVar, androidx.compose.runtime.m mVar, int i2) {
        float fJ;
        boolean z2;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        Function2 function6;
        Function2 function7 = function2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1822092569);
        int i3 = i2 | (i0Var.i(function7) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(qVar) ? 16384 : 8192);
        if ((i3 & 9363) == 9362 && i0Var.I()) {
            i0Var.c0();
            function6 = fVar;
            function5 = fVar2;
            function4 = function7;
        } else {
            float fJ2 = kotlin.jvm.internal.m.j(i0Var, h.one_label_component_height);
            float fJ3 = kotlin.jvm.internal.m.j(i0Var, h.one_label_component_max_width);
            float fJ4 = kotlin.jvm.internal.m.j(i0Var, h.spacing_xx_small);
            float fJ5 = kotlin.jvm.internal.m.j(i0Var, h.spacing_xx_small);
            float fJ6 = kotlin.jvm.internal.m.j(i0Var, h.spacing_6);
            float fJ7 = kotlin.jvm.internal.m.j(i0Var, h.spacing_xxx_small);
            i0Var.j0(1315720277);
            float fJ8 = (function7 == null || z) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : kotlin.jvm.internal.m.j(i0Var, h.one_label_title_translation_y);
            i0Var.s(false);
            if (z) {
                i0Var.j0(2132816768);
                fJ = kotlin.jvm.internal.m.j(i0Var, h.one_label_description_translation_y_with_s2_title);
                i0Var.s(false);
            } else {
                i0Var.j0(2132912992);
                fJ = kotlin.jvm.internal.m.j(i0Var, h.one_label_description_translation_y_with_s1_title);
                i0Var.s(false);
            }
            i0Var.j0(-1224400529);
            boolean zD = ((i3 & 896) == 256) | i0Var.d(fJ2) | i0Var.d(fJ3) | i0Var.d(fJ4) | i0Var.d(fJ5) | i0Var.d(fJ6) | i0Var.d(fJ7) | i0Var.d(fJ8) | i0Var.d(fJ);
            Object objU = i0Var.U();
            if (zD || objU == androidx.compose.runtime.l.f6605a) {
                float f2 = fJ;
                z2 = false;
                in.swiggy.android.dls.compose.onelabel.d dVar = new in.swiggy.android.dls.compose.onelabel.d(fJ2, fJ3, fJ4, fJ5, fJ6, function7, fJ7, fJ8, f2);
                function3 = function7;
                i0Var.t0(dVar);
                objU = dVar;
            } else {
                z2 = false;
                function3 = function7;
            }
            z0 z0Var = (z0) objU;
            i0Var.s(z2);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                w.A(iHashCode, i0Var, iHashCode, function8);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            Function2 function9 = fVar;
            function9.invoke(i0Var, 6);
            Function2 function10 = fVar2;
            function10.invoke(i0Var, 6);
            i0Var.j0(-390665704);
            if (function3 != null) {
                function3.invoke(i0Var, Integer.valueOf((i3 >> 6) & 14));
            }
            i0Var.s(z2);
            i0Var.s(true);
            function6 = function9;
            function5 = function10;
            function4 = function3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(function6, function5, function4, z, qVar, i2, 5);
        }
    }

    public static final void k(int i2, androidx.compose.runtime.m mVar, q qVar, String str) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(150347316);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | 48;
        if ((i3 & 19) == 18 && i0Var.I()) {
            i0Var.c0();
            qVar2 = qVar;
        } else {
            qVar2 = androidx.compose.ui.n.b;
            com.facebook.internal.x.g(str, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVar2, 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1600944, 0, 8096);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar2, i2, 4);
        }
    }

    public static final void l(OpenItemV4ComplianceChip openItemV4ComplianceChip, androidx.compose.runtime.m mVar, int i2) {
        openItemV4ComplianceChip.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1317253955);
        int i3 = (i0Var.e(openItemV4ComplianceChip.ordinal()) ? 4 : 2) | i2;
        int i4 = 3;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            int i5 = in.swiggy.android.widget.grid.open.item.v4.compose.z.f72833a[openItemV4ComplianceChip.ordinal()];
            if (i5 == 1) {
                i0Var.j0(-1134297497);
                i0Var.s(false);
            } else if (i5 == 2) {
                i0Var.j0(-1134295766);
                a(androidx.compose.ui.graphics.i0.c(1095655731103L), in.swiggy.android.widget.grid.open.item.v4.compose.b.f72445a, i0Var, 54);
                i0Var.s(false);
            } else {
                if (i5 != 3) {
                    throw w.y(-1134298316, i0Var, false);
                }
                i0Var.j0(-1134283845);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                a(wVar.O0(), in.swiggy.android.widget.grid.open.item.v4.compose.b.b, i0Var, 48);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(openItemV4ComplianceChip, i2, i4);
        }
    }

    public static final void m(in.swiggy.android.accounts.components.data.pastOrder.b bVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2029124248);
        int i3 = (i0Var.g(bVar) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.transition.h.i((i3 << 3) & 896, i0Var, null, bVar.f29422a, z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.activeOrder.a(i2, z, bVar, i4);
        }
    }

    public static final void n(final androidx.compose.foundation.text.selection.l lVar, final boolean z, final ResolvedTextDirection resolvedTextDirection, final boolean z2, long j2, final float f2, final q qVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        long j3;
        int i4;
        long j4;
        final boolean z3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-466280168);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(lVar) : i0Var.i(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.e(resolvedTextDirection.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= 8192;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.g(qVar) ? 1048576 : 524288;
        }
        if (i0Var.Z(i3 & 1, (533651 & i3) != 533650)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                i4 = i3 & (-57345);
                j4 = 9205357640488583168L;
            } else {
                i0Var.c0();
                i4 = i3 & (-57345);
                j4 = j2;
            }
            i0Var.t();
            if (z) {
                androidx.compose.ui.semantics.a0 a0Var = b0.f5127a;
                z3 = (resolvedTextDirection == ResolvedTextDirection.Ltr && !z2) || (resolvedTextDirection == ResolvedTextDirection.Rtl && z2);
            } else {
                androidx.compose.ui.semantics.a0 a0Var2 = b0.f5127a;
                z3 = !((resolvedTextDirection == ResolvedTextDirection.Ltr && !z2) || (resolvedTextDirection == ResolvedTextDirection.Rtl && z2));
            }
            androidx.compose.ui.d dVar = z3 ? androidx.compose.ui.a.b : androidx.compose.ui.a.f6854a;
            int i5 = i4 & 14;
            boolean zH = ((i4 & 112) == 32) | (i5 == 4 || ((i4 & 8) != 0 && i0Var.i(lVar))) | i0Var.h(z3);
            Object objU = i0Var.U();
            if (zH || objU == androidx.compose.runtime.l.f6605a) {
                objU = new Function1() { // from class: androidx.compose.foundation.text.selection.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                        long jA = lVar.a();
                        b0Var.a(b0.f5127a, new a0(z ? Handle.SelectionStart : Handle.SelectionEnd, jA, z3 ? SelectionHandleAnchor.Left : SelectionHandleAnchor.Right, (9223372034707292159L & jA) != 9205357640488583168L));
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU);
            }
            long j5 = j4;
            androidx.compose.ui.d dVar2 = dVar;
            j3 = j5;
            g(lVar, dVar2, androidx.compose.runtime.internal.g.d(1365123137, new androidx.compose.foundation.text.selection.c((r2) i0Var.k(androidx.compose.ui.platform.i1.t), j3, z3, androidx.compose.ui.semantics.r.b(qVar, false, (Function1) objU), lVar), i0Var), i0Var, i5 | 384);
        } else {
            i0Var.c0();
            j3 = j2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final long j6 = j3;
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.selection.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    k.a.n(lVar, z, resolvedTextDirection, z2, j6, f2, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void o(int i2, androidx.compose.runtime.m mVar, q qVar, Function0 function0, boolean z) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2111672474);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (i0Var.i(function0) ? 32 : 16) | (i0Var.h(z) ? 256 : 128);
        int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.semantics.a0 a0Var = b0.f5127a;
            n1.a(i0Var, androidx.compose.ui.j.a(n2.p(qVar, 25.0f, 25.0f), t1.a(), new androidx.compose.foundation.text.selection.h(function0, z, i5)));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.selection.g(i2, qVar, function0, z);
        }
    }

    public static final void p(in.swiggy.android.feature.vegmode.n nVar, AppType appType, androidx.compose.runtime.m mVar, int i2) {
        appType.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-91565005);
        int i3 = (i0Var.g(nVar) ? 4 : 2) | i2 | (i0Var.e(appType.ordinal()) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            if (nVar instanceof in.swiggy.android.feature.vegmode.l) {
                i0Var.j0(-2094618378);
                d((in.swiggy.android.feature.vegmode.l) nVar, view, appType, i0Var, ((i3 << 3) & 896) | (i3 & 14));
                i0Var.s(false);
            } else if (nVar instanceof in.swiggy.android.feature.vegmode.m) {
                i0Var.j0(-2094612826);
                k0 k0Var = n2.f3607c;
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                in.swiggy.android.feature.vegmode.f.a((in.swiggy.android.feature.vegmode.m) nVar, i0Var, i3 & 14);
                i0Var.s(true);
                i0Var.s(false);
            } else {
                if (!(nVar instanceof in.swiggy.android.feature.vegmode.k)) {
                    throw w.y(-2094619797, i0Var, false);
                }
                i0Var.j0(-2094607031);
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.a((in.swiggy.android.feature.vegmode.k) nVar, view, i0Var, i3 & 14);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.vegmode.s(nVar, appType, i2);
        }
    }

    public static String q(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strQ;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            length = objArr.length;
            if (i3 >= length) {
                break;
            }
            Object obj = objArr[i3];
            if (obj == null) {
                strQ = "null";
            } else {
                try {
                    strQ = obj.toString();
                } catch (Exception e2) {
                    String strM = w.m(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM), (Throwable) e2);
                    strQ = androidx.camera.camera2.internal.l.q("<", strM, " threw ", e2.getClass().getName(), ">");
                }
            }
            objArr[i3] = strQ;
            i3++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i4 = 0;
        while (true) {
            length2 = objArr.length;
            if (i2 >= length2 || (iIndexOf = str.indexOf("%s", i4)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i4, iIndexOf);
            sb.append(objArr[i2]);
            i2++;
            i4 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i4, str.length());
        if (i2 < length2) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i5 = i2 + 1; i5 < objArr.length; i5++) {
                sb.append(", ");
                sb.append(objArr[i5]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final void r(final View view, final androidx.appcompat.app.c cVar, final boolean z) {
        view.getClass();
        view.findViewById(in.swiggy.android.commonapp.h.back_to_top_layout).setOnClickListener(cVar != null ? new View.OnClickListener() { // from class: in.swiggy.android.commonapp.bindingadapters.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                if (z) {
                    view.setVisibility(8);
                }
                cVar.onClick(view2);
            }
        } : null);
    }

    public static Bundle s(Bundle bundle, String str) {
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        String strH = H(bundle2, str);
        if (StringsKt.T(strH)) {
            strH = null;
        }
        if (strH != null) {
            bundle2.putString("deeplink", strH);
        }
        return bundle2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final androidx.compose.ui.graphics.i t(androidx.compose.ui.draw.d dVar, float f2) {
        int iCeil = ((int) Math.ceil(f2)) * 2;
        androidx.compose.ui.graphics.i iVarF = com.google.common.util.concurrent.c.f23137a;
        androidx.compose.ui.graphics.c cVarA = com.google.common.util.concurrent.c.b;
        androidx.compose.ui.graphics.drawscope.b bVar = com.google.common.util.concurrent.c.f23138c;
        if (iVarF == null || cVarA == null) {
            iVarF = com.google.android.play.core.appupdate.b.F(iCeil, iCeil, 1, 24);
            com.google.common.util.concurrent.c.f23137a = iVarF;
            cVarA = com.facebook.appevents.internal.e.a(iVarF);
            com.google.common.util.concurrent.c.b = cVarA;
        } else {
            Bitmap bitmap = iVarF.f7116a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                iVarF = com.google.android.play.core.appupdate.b.F(iCeil, iCeil, 1, 24);
                com.google.common.util.concurrent.c.f23137a = iVarF;
                cVarA = com.facebook.appevents.internal.e.a(iVarF);
                com.google.common.util.concurrent.c.b = cVarA;
            }
        }
        androidx.compose.ui.graphics.i iVar = iVarF;
        androidx.compose.ui.graphics.c cVar = cVarA;
        if (bVar == null) {
            bVar = new androidx.compose.ui.graphics.drawscope.b();
            com.google.common.util.concurrent.c.f23138c = bVar;
        }
        androidx.compose.ui.graphics.drawscope.b bVar2 = bVar;
        androidx.compose.ui.graphics.drawscope.a aVar = bVar2.f7083a;
        LayoutDirection layoutDirection = dVar.f6924a.getLayoutDirection();
        Bitmap bitmap2 = iVar.f7116a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap2.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap2.getHeight())) & 4294967295L);
        androidx.compose.ui.unit.d dVar2 = aVar.f7080a;
        LayoutDirection layoutDirection2 = aVar.b;
        androidx.compose.ui.graphics.y yVar = aVar.f7081c;
        long j2 = aVar.f7082d;
        aVar.f7080a = dVar;
        aVar.b = layoutDirection;
        aVar.f7081c = cVar;
        aVar.f7082d = jFloatToRawIntBits;
        cVar.save();
        androidx.compose.ui.graphics.drawscope.d.j(bVar2, a0.b, 0L, bVar2.h(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 58);
        androidx.compose.ui.graphics.drawscope.d.j(bVar2, androidx.compose.ui.graphics.i0.c(4278190080L), 0L, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 120);
        androidx.compose.ui.graphics.drawscope.d.I(bVar2, androidx.compose.ui.graphics.i0.c(4278190080L), f2, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), null, 120);
        cVar.a();
        aVar.f7080a = dVar2;
        aVar.b = layoutDirection2;
        aVar.f7081c = yVar;
        aVar.f7082d = j2;
        return iVar;
    }

    public static final List u(in.swiggy.android.tejas.rating.a aVar, int i2) {
        List listA;
        in.swiggy.android.widget.delivery.rating.compose.kit.c cVar;
        in.swiggy.android.tejas.feature.edm.model.g gVarF = aVar.getEntity().getRatingDisposition();
        ArrayList arrayList = null;
        if (gVarF != null && (listA = gVarF.getDispositions()) != null) {
            ArrayList<in.swiggy.android.tejas.feature.edm.model.a> arrayList2 = new ArrayList();
            for (Object obj : listA) {
                List listB = ((in.swiggy.android.tejas.feature.edm.model.a) obj).getPossibleRatings();
                if (listB == null) {
                    listB = EmptyList.f87280a;
                }
                if (listB.contains(Integer.valueOf(i2))) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (in.swiggy.android.tejas.feature.edm.model.a aVar2 : arrayList2) {
                String strA = aVar2.getId();
                if (strA == null) {
                    cVar = null;
                } else {
                    String strC = aVar2.getText();
                    if (strC == null) {
                        strC = "";
                    }
                    cVar = new in.swiggy.android.widget.delivery.rating.compose.kit.c(strA, strC, false);
                }
                if (cVar != null) {
                    arrayList3.add(cVar);
                }
            }
            arrayList = arrayList3;
        }
        return arrayList == null ? EmptyList.f87280a : arrayList;
    }

    public static void v() {
        String str;
        Date date = AccessToken.f15879l;
        AccessToken accessTokenV = com.facebook.appevents.f.v();
        if (accessTokenV == null) {
            return;
        }
        if (!com.facebook.appevents.f.H()) {
            com.facebook.t.f16400d.r().a(null, true);
            return;
        }
        String str2 = accessTokenV.f15884e;
        in.swiggy.android.commonsui.ui.fragment.e eVar = new in.swiggy.android.commonsui.ui.fragment.e(22);
        str2.getClass();
        JSONObject jSONObject = (JSONObject) com.facebook.internal.u.f16335a.get(str2);
        if (jSONObject != null) {
            in.swiggy.android.commonsui.ui.fragment.e.O(jSONObject);
            return;
        }
        com.facebook.d dVar = new com.facebook.d(eVar, str2);
        Bundle bundle = new Bundle();
        AccessToken accessTokenV2 = com.facebook.appevents.f.v();
        if (accessTokenV2 == null || (str = accessTokenV2.f15890k) == null) {
            str = "facebook";
        }
        bundle.putString("fields", str.equals("instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name");
        bundle.putString("access_token", str2);
        com.facebook.p pVar = new com.facebook.p(null, "me", null, null, new com.facebook.n(0));
        pVar.f16380d = bundle;
        pVar.f16384h = HttpMethod.GET;
        pVar.j(dVar);
        pVar.d();
    }

    public static Profile w() {
        return com.facebook.t.f16400d.r().f16403c;
    }

    public static synchronized SQLiteDatabase x(Context context) {
        synchronized (a.class) {
            try {
                if (f87256c == null) {
                    boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("com.amazon.software.fireos");
                    String.valueOf(zHasSystemFeature);
                    f87256c = Boolean.valueOf(zHasSystemFeature && Build.VERSION.SDK_INT >= 30);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!f87256c.booleanValue()) {
            return y(context);
        }
        if (b == null) {
            try {
                b = new f.f(context.createDeviceProtectedStorageContext(), 1).getWritableDatabase();
            } catch (SQLiteException unused) {
                throw null;
            }
        }
        return b;
    }

    public static synchronized SQLiteDatabase y(Context context) {
        try {
            if (f87255a == null) {
                try {
                    f87255a = new f.f(context, 0).getWritableDatabase();
                } catch (SQLiteException unused) {
                    throw null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f87255a;
    }

    public static final int z(String str, String str2) {
        str.getClass();
        str2.getClass();
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return Color.parseColor(str2);
        }
    }
}
